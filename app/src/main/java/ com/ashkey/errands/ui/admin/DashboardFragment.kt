package com.ashkey.errands.ui.admin

// ============================================================
// FILE: ui/admin/DashboardFragment.kt
// PURPOSE: Admin Dashboard with 4 stat cards and a live
//          orders table (RecyclerView with multiple columns).
//
// KEY CONCEPT — GridLayout for stat cards:
//   The HTML used CSS Grid (grid-template-columns: 1fr 1fr).
//   In Android XML we use GridLayout or a 2-column FlexboxLayout.
// ============================================================


import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.ashkey.errands.data.repository.OrderRepository
import com.ashkey.errands.databinding.FragmentDashboardBinding
import com.ashkey.errands.utils.showToast

class DashboardFragment : Fragment() {

    private var _b: FragmentDashboardBinding? = null
    private val b get() = _b!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _b = FragmentDashboardBinding.inflate(inflater, container, false)
        return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupStats()
        setupRecycler()
        setupActions()
    }

    private fun setupStats() {
        b.statOrdersToday.text = "142"
        b.statRevenue.text = "Ksh 56,400"
        b.statActiveRiders.text = "23"
        b.statCompletionRate.text = "97.2%"
    }

    private fun setupRecycler() {
        val orders = try {
            OrderRepository.getAllOrders()
        } catch (e: Exception) {
            emptyList()
        }

        b.rvLiveOrders.layoutManager =
            LinearLayoutManager(requireContext())

        b.rvLiveOrders.adapter =
            AdminOrderAdapter(orders)
    }

    private fun setupActions() {
        b.btnAutoAssign.setOnClickListener {
            showToast("Rider AE-2049 auto-assigned to Ali H. ✅")
        }

        b.btnAlertRiders.setOnClickListener {
            showToast("SMS alerts sent to all active riders. 📲")
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _b = null
    }
}


