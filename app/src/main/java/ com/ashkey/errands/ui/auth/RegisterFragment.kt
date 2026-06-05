package com.ashkey.errands.ui.auth

import android.os.Bundle
import android.view.*
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.ashkey.errands.databinding.FragmentRegisterBinding

class RegisterFragment : Fragment() {

    private var _b: FragmentRegisterBinding? = null
    private val b get() = _b!!
    private val vm: AuthViewModel by viewModels()

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _b = FragmentRegisterBinding.inflate(i, c, false); return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        vm.authState.observe(viewLifecycleOwner) { state ->
            when (state) {
                is AuthState.Loading -> b.btnRegister.isEnabled = false
                is AuthState.Success -> {
                    b.btnRegister.isEnabled = true
                    Toast.makeText(requireContext(), "Registered! Please log in.", Toast.LENGTH_SHORT).show()
                    requireActivity().onBackPressedDispatcher.onBackPressed()
                }
                is AuthState.Error -> {
                    b.btnRegister.isEnabled = true
                    Toast.makeText(requireContext(), state.message, Toast.LENGTH_LONG).show()
                }
                else -> b.btnRegister.isEnabled = true
            }
        }

        b.btnRegister.setOnClickListener {
            val firstName = b.etFirstName.text.toString().trim()
            val lastName  = b.etLastName.text.toString().trim()
            val email     = b.etEmail.text.toString().trim()
            val phone     = b.etPhone.text.toString().trim()
            val password  = b.etPassword.text.toString()
            val role      = if (b.radioRider.isChecked) "rider" else "customer"

            if (firstName.isEmpty() || lastName.isEmpty() || email.isEmpty() ||
                phone.isEmpty() || password.isEmpty()) {
                Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            vm.register(email, phone, password, firstName, lastName, role)
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}
