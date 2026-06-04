package com.ashkey.errands.ui.driver

// ============================================================
// FILE: ui/driver/DriverFragment.kt
// PURPOSE: Hosts the Driver role panel.
//          Contains two screens: Home (available orders)
//          and Earnings (weekly bar chart).
//          Bottom nav switches between them.
//
// Mirrors HTML: <div id="panel-drv" class="role-panel">
// ============================================================


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.ashkey.errands.R
import com.ashkey.errands.databinding.FragmentDriverBinding

class DriverFragment : Fragment() {

    private var _binding: FragmentDriverBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDriverBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Start on the Home screen
        showScreen(DriverScreen.HOME)

        // Bottom navigation — equivalent to HTML:
        // onclick="showDrv('drv-home', 0)"
        // onclick="showDrv('drv-earnings', 1)"
        binding.bottomNavDriver.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.drv_nav_home     -> { showScreen(DriverScreen.HOME);     true }
                R.id.drv_nav_earnings -> { showScreen(DriverScreen.EARNINGS); true }
                else -> false
            }
        }
    }

    private fun showScreen(screen: DriverScreen) {
        val fragment: Fragment = when (screen) {
            DriverScreen.HOME     -> DrvHomeFragment()
            DriverScreen.EARNINGS -> EarningsFragment()
        }
        childFragmentManager.beginTransaction()
            .replace(R.id.driver_screen_container, fragment)
            .commit()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    enum class DriverScreen { HOME, EARNINGS }
}

