package com.ashkey.errands

// ============================================================
// FILE: MainActivity.kt  (UPDATED)
// PURPOSE: Initialises TokenManager on startup.
//          Shows LoginFragment if user is not authenticated,
//          otherwise loads the role switcher as before.
// ============================================================

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.ashkey.errands.databinding.ActivityMainBinding
import com.ashkey.errands.network.TokenManager
import com.ashkey.errands.ui.admin.AdminFragment
import com.ashkey.errands.ui.auth.LoginFragment
import com.ashkey.errands.ui.customer.CustomerFragment
import com.ashkey.errands.ui.driver.DriverFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ── Initialise token storage (MUST be first) ──────────
        TokenManager.init(this)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (savedInstanceState == null) {
            if (TokenManager.isLoggedIn()) {
                // Returning user — show the role selector
                switchRole(Role.CUSTOMER)
            } else {
                // First run / logged out — show login screen
                showLoginScreen()
                return
            }
        }

        binding.btnRoleCustomer.setOnClickListener { switchRole(Role.CUSTOMER) }
        binding.btnRoleDriver.setOnClickListener   { switchRole(Role.DRIVER)   }
        binding.btnRoleAdmin.setOnClickListener    { switchRole(Role.ADMIN)    }
    }

    /** Called after successful login to restore the role selector */
    fun onLoginSuccess() {
        binding.header.visibility = android.view.View.VISIBLE
        switchRole(Role.CUSTOMER)
        binding.btnRoleCustomer.setOnClickListener { switchRole(Role.CUSTOMER) }
        binding.btnRoleDriver.setOnClickListener   { switchRole(Role.DRIVER)   }
        binding.btnRoleAdmin.setOnClickListener    { switchRole(Role.ADMIN)    }
    }

    private fun showLoginScreen() {
        binding.header.visibility = android.view.View.GONE
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, LoginFragment())
            .commit()
    }

    private fun switchRole(role: Role) {
        val fragment: Fragment = when (role) {
            Role.CUSTOMER -> CustomerFragment()
            Role.DRIVER   -> DriverFragment()
            Role.ADMIN    -> AdminFragment()
        }
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()

        binding.btnRoleCustomer.isSelected = role == Role.CUSTOMER
        binding.btnRoleDriver.isSelected   = role == Role.DRIVER
        binding.btnRoleAdmin.isSelected    = role == Role.ADMIN
    }

    enum class Role { CUSTOMER, DRIVER, ADMIN }
}