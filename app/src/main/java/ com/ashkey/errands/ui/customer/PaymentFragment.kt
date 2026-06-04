package com.ashkey.errands.ui.customer

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.ashkey.errands.R
import com.ashkey.errands.databinding.FragmentPaymentBinding
import com.ashkey.errands.utils.showToast

class PaymentFragment : Fragment() {

    private var _b: FragmentPaymentBinding? = null
    private val b get() = _b!!

    private val vm: CustomerViewModel by viewModels({ requireParentFragment() })

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _b = FragmentPaymentBinding.inflate(inflater, container, false)
        return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // BACK BUTTON
        b.btnBack.setOnClickListener {
            (parentFragment as CustomerFragment)
                .showScreen(CustomerFragment.CustScreen.ORDER)
        }

        // PAYMENT OPTION CLICK LISTENERS
        b.payOptMpesa.setOnClickListener { selectPay("mpesa") }
        b.payOptCard.setOnClickListener { selectPay("card") }

        // DEFAULT SELECTION (important fix)
        val initial = vm.paymentMethod.value ?: "mpesa"
        selectPay(initial)

        // PREFILL NUMBER
        b.etMpesaNumber.setText("0797191152")

        // CONFIRM PAYMENT
        b.btnConfirmPay.setOnClickListener {
            showToast("✅ Order placed! M-Pesa STK push sent.")

            b.root.postDelayed({
                (parentFragment as CustomerFragment).navigateToTrack()
            }, 1500)
        }
    }

    private fun selectPay(method: String) {
        vm.selectPaymentMethod(method)

        val selectedColor = requireContext().getColor(R.color.tealLight)
        val defaultColor = requireContext().getColor(R.color.surface)

        // RESET BACKGROUNDS
        b.payOptMpesa.setBackgroundColor(defaultColor)
        b.payOptCard.setBackgroundColor(defaultColor)

        // HIDE CHECK ICONS
        b.checkMpesa.visibility = View.GONE
        b.checkCard.visibility = View.GONE

        when (method) {
            "mpesa" -> {
                b.payOptMpesa.setBackgroundColor(selectedColor)
                b.checkMpesa.visibility = View.VISIBLE
                b.mpesaForm.visibility = View.VISIBLE
            }

            "card" -> {
                b.payOptCard.setBackgroundColor(selectedColor)
                b.checkCard.visibility = View.VISIBLE
                b.mpesaForm.visibility = View.GONE
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _b = null
    }
}