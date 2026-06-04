// ============================================================
// FILE: MainActivity.kt
// PURPOSE: The single Activity that hosts every screen.
//          Manages the top role-switch tabs (Customer / Driver / Admin)
//          and swaps between the three role Fragments.
//
// KEY CONCEPT — Single Activity Architecture:
//   Modern Android apps use one Activity as a container and
//   navigate between Fragment-based screens. This mirrors the HTML's
//   <div id="panel-cust">, <div id="panel-drv">, <div id="panel-adm">
//   switching via switchRole().
//
// KEY CONCEPT — ViewBinding:
//   Generated binding classes replace findViewById() calls.
//   `binding.btnRoleCustomer` refers to the button with
//   id="btn_role_customer" in activity_main.xml safely.
// ============================================================

package com.ashkey.errands

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.ashkey.errands.databinding.ActivityMainBinding
import com.ashkey.errands.ui.admin.AdminFragment
import com.ashkey.errands.ui.customer.CustomerFragment
import com.ashkey.errands.ui.driver.DriverFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (savedInstanceState == null) {
            switchRole(Role.CUSTOMER)
        }

        binding.btnRoleCustomer.setOnClickListener {
            switchRole(Role.CUSTOMER)
        }

        binding.btnRoleDriver.setOnClickListener {
            switchRole(Role.DRIVER)
        }

        binding.btnRoleAdmin.setOnClickListener {
            switchRole(Role.ADMIN)
        }
    }

    private fun switchRole(role: Role) {

        val fragment: Fragment = when (role) {
            Role.CUSTOMER -> CustomerFragment()
            Role.DRIVER -> DriverFragment()
            Role.ADMIN -> AdminFragment()
        }

        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()

        binding.btnRoleCustomer.isSelected = role == Role.CUSTOMER
        binding.btnRoleDriver.isSelected = role == Role.DRIVER
        binding.btnRoleAdmin.isSelected = role == Role.ADMIN
    }

    enum class Role {
        CUSTOMER,
        DRIVER,
        ADMIN
    }
}

