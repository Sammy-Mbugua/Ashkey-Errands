package com.ashkey.errands.ui.auth

import android.os.Bundle
import android.view.*
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.ashkey.errands.MainActivity
import com.ashkey.errands.databinding.FragmentLoginBinding

class LoginFragment : Fragment() {

    private var _b: FragmentLoginBinding? = null
    private val b get() = _b!!
    private val vm: AuthViewModel by viewModels()

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _b = FragmentLoginBinding.inflate(i, c, false); return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        vm.authState.observe(viewLifecycleOwner) { state ->
            when (state) {
                is AuthState.Loading -> { b.btnLogin.isEnabled = false; b.btnLogin.text = "Signing in…" }
                is AuthState.Success -> {
                    b.btnLogin.isEnabled = true; b.btnLogin.text = "Sign In"
                    (requireActivity() as? MainActivity)?.onLoginSuccess()
                }
                is AuthState.Error -> {
                    b.btnLogin.isEnabled = true; b.btnLogin.text = "Sign In"
                    Toast.makeText(requireContext(), state.message, Toast.LENGTH_LONG).show()
                }
                else -> { b.btnLogin.isEnabled = true; b.btnLogin.text = "Sign In" }
            }
        }

        b.btnLogin.setOnClickListener {
            val email    = b.etEmail.text.toString().trim()
            val password = b.etPassword.text.toString()
            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(requireContext(), "Enter email and password", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            vm.login(email, password)
        }

        b.btnGoRegister.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(android.R.id.content, RegisterFragment())
                .addToBackStack(null).commit()
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}
