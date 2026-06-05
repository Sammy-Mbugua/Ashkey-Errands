package com.ashkey.errands.ui.customer

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.ashkey.errands.R
import com.ashkey.errands.data.model.ServiceType
import com.ashkey.errands.databinding.FragmentCustomerBinding

class CustomerFragment : Fragment() {

    private var _binding: FragmentCustomerBinding? = null
    private val binding get() = _binding!!

    private val viewModel: CustomerViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCustomerBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        if (savedInstanceState == null) {
            showScreen(CustScreen.HOME)
        }

        setupBottomNav()
    }

    // =========================================================
    // NAVIGATION HELPERS
    // =========================================================

    fun navigateToOrder(type: ServiceType) {
        viewModel.selectService(type)
        showScreen(CustScreen.ORDER)
    }

    fun navigateToPayment() {
        showScreen(CustScreen.PAYMENT)
    }

    fun navigateToTrack() {
        showScreen(CustScreen.TRACK)
    }

    fun navigateToHome() {
        showScreen(CustScreen.HOME)
    }

    // =========================================================
    // SCREEN CONTROLLER
    // =========================================================

    fun showScreen(screen: CustScreen): Boolean {
        if (_binding == null) return false

        val fragment: Fragment = when (screen) {
            CustScreen.HOME    -> CustomerHomeFragment()
            CustScreen.ORDER   -> OrderFragment()
            CustScreen.PAYMENT -> PaymentFragment()
            CustScreen.TRACK   -> TrackFragment()
            CustScreen.PROFILE -> ProfileFragment()
        }

        childFragmentManager.beginTransaction()
            .replace(binding.customerScreenContainer.id, fragment)
            .commitAllowingStateLoss()

        updateBottomNav(screen)

        return true
    }

    // =========================================================
    // BOTTOM NAV HANDLER
    // =========================================================

    private fun setupBottomNav() {
        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home    -> showScreen(CustScreen.HOME)
                R.id.nav_order   -> showScreen(CustScreen.ORDER)
                R.id.nav_track   -> showScreen(CustScreen.TRACK)
                R.id.nav_profile -> showScreen(CustScreen.PROFILE)
                else             -> false
            }
        }
    }

    private fun updateBottomNav(screen: CustScreen) {
        val tabId: Int? = when (screen) {
            CustScreen.HOME    -> R.id.nav_home
            CustScreen.ORDER   -> R.id.nav_order
            CustScreen.TRACK   -> R.id.nav_track
            CustScreen.PROFILE -> R.id.nav_profile
            CustScreen.PAYMENT -> null
        }

        tabId?.let { id ->
            binding.bottomNav.post {
                if (_binding != null) {
                    binding.bottomNav.selectedItemId = id
                }
            }
        }
    }

    // =========================================================
    // LIFECYCLE
    // =========================================================

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    // =========================================================
    // SCREENS ENUM
    // =========================================================

    enum class CustScreen {
        HOME,
        ORDER,
        PAYMENT,
        TRACK,
        PROFILE
    }
}