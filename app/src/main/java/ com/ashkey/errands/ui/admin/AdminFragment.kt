package com.ashkey.errands.ui.admin

// ============================================================
// FILE: ui/admin/AdminFragment.kt
// PURPOSE: Admin panel host fragment.
//          Bottom nav: Dashboard (stats + live orders table)
//          and Riders (rider management table).
//
// Mirrors HTML: <div id="panel-adm" class="role-panel">
// ============================================================


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.ashkey.errands.R
import com.ashkey.errands.databinding.FragmentAdminBinding

class AdminFragment : Fragment() {

    private var _binding: FragmentAdminBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAdminBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        showScreen(AdminScreen.DASHBOARD)

        binding.bottomNavAdmin.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.adm_nav_dashboard -> { showScreen(AdminScreen.DASHBOARD); true }
                R.id.adm_nav_riders    -> { showScreen(AdminScreen.RIDERS);    true }
                else -> false
            }
        }
    }

    private fun showScreen(screen: AdminScreen) {
        val fragment: Fragment = when (screen) {
            AdminScreen.DASHBOARD -> DashboardFragment()
            AdminScreen.RIDERS    -> RidersFragment()
        }
        childFragmentManager.beginTransaction()
            .replace(R.id.admin_screen_container, fragment)
            .commit()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    enum class AdminScreen { DASHBOARD, RIDERS }
}


