package com.ashkey.errands.ui.customer

// ============================================================
// FILE: ui/customer/OrderFragment.kt  (UPDATED)
// PURPOSE: Submits a real CreateRideRequest to the backend.
//          Uses hardcoded Nairobi CBD coords as pickup default —
//          replace with a LocationProvider when GPS is ready.
// ============================================================

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.view.*
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.ashkey.errands.R
import com.ashkey.errands.databinding.FragmentOrderBinding
import com.ashkey.errands.utils.showToast
import java.util.*

class OrderFragment : Fragment() {

    private var _b: FragmentOrderBinding? = null
    private val b get() = _b!!
    private val vm: CustomerViewModel by viewModels({ requireParentFragment() })

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _b = FragmentOrderBinding.inflate(i, c, false); return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        b.btnBack.setOnClickListener {
            (parentFragment as CustomerFragment).showScreen(CustomerFragment.CustScreen.HOME)
        }

        // Service type spinner
        val services = listOf("🛒 Groceries", "🛍️ Shopping", "📦 Parcels", "👥 Queue / Waiting", "⚙️ Other Services")
        b.spinnerServiceType.adapter = ArrayAdapter(
            requireContext(), android.R.layout.simple_spinner_dropdown_item, services
        )
        val selectedIdx = when (vm.selectedService.value) {
            com.ashkey.errands.data.model.ServiceType.GROCERY  -> 0
            com.ashkey.errands.data.model.ServiceType.SHOPPING -> 1
            com.ashkey.errands.data.model.ServiceType.PARCEL   -> 2
            com.ashkey.errands.data.model.ServiceType.QUEUE    -> 3
            else -> 4
        }
        b.spinnerServiceType.setSelection(selectedIdx)

        // Pickup pre-fill
        b.etPickupAddress.setText(vm.pickup.value?.ifEmpty { "Sarit Centre, Westlands" })

        // Date / time
        val cal = Calendar.getInstance()
        b.etOrderDate.setText("%04d-%02d-%02d".format(
            cal.get(Calendar.YEAR), cal.get(Calendar.MONTH) + 1, cal.get(Calendar.DAY_OF_MONTH)))
        b.etOrderTime.setText("14:00")

        b.etOrderDate.setOnClickListener {
            val c2 = Calendar.getInstance()
            DatePickerDialog(requireContext(), { _, y, m, d ->
                b.etOrderDate.setText("%04d-%02d-%02d".format(y, m + 1, d))
            }, c2.get(Calendar.YEAR), c2.get(Calendar.MONTH), c2.get(Calendar.DAY_OF_MONTH)).show()
        }
        b.etOrderTime.setOnClickListener {
            TimePickerDialog(requireContext(), { _, h, min ->
                b.etOrderTime.setText("%02d:%02d".format(h, min))
            }, 14, 0, true).show()
        }

        if (vm.dropoff.value?.isNotEmpty() == true) b.etDropoffAddress.setText(vm.dropoff.value)

        // Observe loading / error / success
        vm.loading.observe(viewLifecycleOwner) { loading ->
            b.btnProceedToPayment.isEnabled = !loading
            b.btnProceedToPayment.text = if (loading) "Please wait…" else "Proceed to Payment →"
        }

        vm.error.observe(viewLifecycleOwner) { msg ->
            msg?.let { showToast(it); vm.clearError() }
        }

        vm.activeRequest.observe(viewLifecycleOwner) { request ->
            request ?: return@observe
            // Request created successfully → navigate to payment
            (parentFragment as CustomerFragment).navigateToPayment()
        }

        // Submit
        b.btnProceedToPayment.setOnClickListener {
            val dropoff = b.etDropoffAddress.text.toString().trim()
            val pickup  = b.etPickupAddress.text.toString().trim()
            val notes   = b.etNotes?.text?.toString()?.trim()

            if (dropoff.isEmpty()) {
                showToast("Please enter a delivery address! 📍")
                b.etDropoffAddress.error = "Required"
                return@setOnClickListener
            }

            vm.setPickup(pickup)
            vm.setDropoff(dropoff)

            // Determine request type from spinner
            val requestType = when (b.spinnerServiceType.selectedItemPosition) {
                2 -> "delivery"   // Parcels = delivery
                else -> "ride"
            }

            // Nairobi CBD coordinates as default pickup
            // TODO: integrate GPS / map picker to get real coords
            vm.createRequest(
                type           = requestType,
                pickupLat      = -1.286389,
                pickupLon      = 36.817223,
                pickupAddress  = pickup.ifEmpty { "Nairobi CBD" },
                dropoffLat     = -1.300000,   // placeholder — use geocoder / map pick
                dropoffLon     = 36.820000,
                dropoffAddress = dropoff,
                notes          = notes
            )
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}
