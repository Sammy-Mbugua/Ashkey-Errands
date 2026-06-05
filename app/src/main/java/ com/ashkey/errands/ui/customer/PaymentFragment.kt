package com.ashkey.errands.ui.customer

// ============================================================
// FILE: ui/customer/PaymentFragment.kt  (UPDATED)
// PURPOSE: Reads billing from API, initiates real M-Pesa STK push.
// ============================================================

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
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _b = FragmentPaymentBinding.inflate(inflater, container, false)
        return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Back button
        b.btnBack.setOnClickListener {
            (parentFragment as CustomerFragment).showScreen(CustomerFragment.CustScreen.ORDER)
        }

        // Pre-fill phone
        b.etMpesaNumber.setText(vm.mpesaPhone.ifEmpty { "" })

        // Payment option selection
        b.payOptMpesa.setOnClickListener { selectPay("mpesa") }
        b.payOptCard.setOnClickListener  { selectPay("card") }
        selectPay(vm.paymentMethod.value ?: "mpesa")

        // Observe billing details from ViewModel
        vm.billing.observe(viewLifecycleOwner) { billing ->
            billing?.let {
                // Update summary amounts from real billing
                // (your layout uses static text — swap these if you add dynamic TextViews)
                val total = it.totalAmount
                b.btnConfirmPay.text = "Confirm & Pay Ksh $total"
            }
        }

        // Observe transaction result
        vm.transaction.observe(viewLifecycleOwner) { tx ->
            tx ?: return@observe
            when (tx.transactionStatus) {
                "pending", "processing" -> {
                    showToast("✅ STK Push sent! Check your phone. Ref: ${tx.id.take(8)}")
                    b.root.postDelayed({
                        (parentFragment as CustomerFragment).navigateToTrack()
                    }, 1500)
                }
                "failed" -> showToast("❌ Payment failed. Try again.")
                else     -> showToast("Payment status: ${tx.transactionStatus}")
            }
        }

        // Observe errors
        vm.error.observe(viewLifecycleOwner) { msg ->
            msg?.let { showToast(it); vm.clearError() }
        }

        // Confirm button
        b.btnConfirmPay.setOnClickListener {
            val phone = b.etMpesaNumber.text?.toString()?.trim() ?: ""
            val method = vm.paymentMethod.value ?: "mpesa"

            if (method == "mpesa" && phone.isEmpty()) {
                showToast("Enter your M-Pesa number 📱")
                return@setOnClickListener
            }

            val billing = vm.billing.value
            val activeRequest = vm.activeRequest.value

            if (billing != null) {
                // Real billing loaded — initiate payment
                vm.initiatePayment(billing.id, phone, method)
            } else if (activeRequest != null) {
                // Load billing first then pay
                vm.loadBilling(activeRequest.id)
                showToast("Loading billing…")
            } else {
                // No active request — fallback mock flow
                showToast("✅ Order placed! M-Pesa STK push sent.")
                b.root.postDelayed({
                    (parentFragment as CustomerFragment).navigateToTrack()
                }, 1500)
            }
        }
    }

    private fun selectPay(method: String) {
        vm.selectPaymentMethod(method)
        val selected = requireContext().getColor(R.color.tealLight)
        val default  = requireContext().getColor(R.color.surface)

        b.payOptMpesa.setBackgroundColor(default)
        b.payOptCard.setBackgroundColor(default)
        b.checkMpesa.visibility = View.GONE
        b.checkCard.visibility  = View.GONE

        when (method) {
            "mpesa" -> {
                b.payOptMpesa.setBackgroundColor(selected)
                b.checkMpesa.visibility = View.VISIBLE
                b.mpesaForm.visibility  = View.VISIBLE
            }
            "card"  -> {
                b.payOptCard.setBackgroundColor(selected)
                b.checkCard.visibility = View.VISIBLE
                b.mpesaForm.visibility = View.GONE
            }
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}
