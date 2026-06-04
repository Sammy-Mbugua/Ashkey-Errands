package com.ashkey.errands.ui.customer

// ============================================================
// FILE: ui/customer/OrderFragment.kt
// PURPOSE: The "Place an Order" form screen.
//          Contains: service selector, pickup/dropoff inputs,
//          date/time picker, notes field, price preview.
//          "Proceed to Payment" validates input then goes to
//          PaymentFragment.
//
// KEY CONCEPT — Fragment Arguments:
//   Data is passed to Fragments via Bundle arguments, NOT via
//   constructor parameters (Android may recreate Fragments and
//   would lose constructor params). Use companion object newInstance().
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

        // Back button — onclick="showCust('cust-home',0)"
        b.btnBack.setOnClickListener {
            (parentFragment as CustomerFragment).showScreen(CustomerFragment.CustScreen.HOME)
        }

        // Service type spinner — 5 options matching the HTML <select>
        val services = listOf("🛒 Groceries", "🛍️ Shopping", "📦 Parcels",
            "👥 Queue / Waiting", "⚙️ Other Services")
        b.spinnerServiceType.adapter = ArrayAdapter(
            requireContext(), android.R.layout.simple_spinner_dropdown_item, services)

        // Pre-select from ViewModel (set when user tapped a service icon)
        val selectedIdx = when (vm.selectedService.value) {
            com.ashkey.errands.data.model.ServiceType.GROCERY  -> 0
            com.ashkey.errands.data.model.ServiceType.SHOPPING -> 1
            com.ashkey.errands.data.model.ServiceType.PARCEL   -> 2
            com.ashkey.errands.data.model.ServiceType.QUEUE    -> 3
            else -> 4
        }
        b.spinnerServiceType.setSelection(selectedIdx)

        // Pre-fill pickup — HTML: value="Sarit Centre, Westlands"
        b.etPickupAddress.setText(vm.pickup.value?.ifEmpty { "Sarit Centre, Westlands" })

        // Pre-fill today's date — document.getElementById('order-date').value = new Date()...
        val cal = Calendar.getInstance()
        val today = "%04d-%02d-%02d".format(
            cal.get(Calendar.YEAR), cal.get(Calendar.MONTH) + 1, cal.get(Calendar.DAY_OF_MONTH))
        b.etOrderDate.setText(today)
        b.etOrderTime.setText("14:00")

        // Date picker dialog on tap
        b.etOrderDate.setOnClickListener {
            val c2 = Calendar.getInstance()
            DatePickerDialog(requireContext(), { _, y, m, d ->
                b.etOrderDate.setText("%04d-%02d-%02d".format(y, m + 1, d))
            }, c2.get(Calendar.YEAR), c2.get(Calendar.MONTH), c2.get(Calendar.DAY_OF_MONTH)).show()
        }

        // Time picker dialog on tap
        b.etOrderTime.setOnClickListener {
            TimePickerDialog(requireContext(), { _, h, min ->
                b.etOrderTime.setText("%02d:%02d".format(h, min))
            }, 14, 0, true).show()
        }

        // Restore dropoff if already typed
        if (vm.dropoff.value?.isNotEmpty() == true) {
            b.etDropoffAddress.setText(vm.dropoff.value)
        }

        // "Continue to Payment" — goToPayment() in HTML
        b.btnProceedToPayment.setOnClickListener {
            val dropoff = b.etDropoffAddress.text.toString().trim()
            if (dropoff.isEmpty()) {
                showToast("Please enter a delivery address! 📍")
                b.etDropoffAddress.error = "Required"
                return@setOnClickListener
            }
            // Save values to ViewModel so PaymentFragment can read them
            vm.setPickup(b.etPickupAddress.text.toString().trim())
            vm.setDropoff(dropoff)
            (parentFragment as CustomerFragment).navigateToPayment()
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}

