package com.ashkey.errands.ui.customer

// ============================================================
// FILE: ui/customer/CustomerHomeFragment.kt
// PURPOSE: The Customer Home screen.
//          Shows: greeting hero banner, 5-icon service grid,
//          active order status card, recent orders list.
//
// KEY CONCEPT — RecyclerView:
//   RecyclerView efficiently renders lists by recycling off-screen
//   views. It replaces the manually written order card HTML divs.
//
// KEY CONCEPT — ViewModel + LiveData (production pattern):
//   In a full app, data would come from a ViewModel. For clarity
//   this example loads from the Repository directly.
// ============================================================


import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.ashkey.errands.data.model.ServiceType
import com.ashkey.errands.databinding.FragmentCustomerHomeBinding
import com.ashkey.errands.data.model.Order

class CustomerHomeFragment : Fragment() {

    private var _b: FragmentCustomerHomeBinding? = null
    private val b get() = _b!!
    private val vm: CustomerViewModel by viewModels({ requireParentFragment() })

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _b = FragmentCustomerHomeBinding.inflate(i, c, false); return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Hero CTA — onclick="showCust('cust-order',1)"
        b.btnHeroCta.setOnClickListener {
            val host = parentFragment
            if (host is CustomerFragment) {
                host.showScreen(CustomerFragment.CustScreen.ORDER)
            }
        }

        // Service grid — onclick="selectSvc('🛒 Groceries')" etc.
        mapOf(
            b.btnSvcGrocery  to ServiceType.GROCERY,
            b.btnSvcDelivery to ServiceType.PARCEL,
            b.btnSvcShopping to ServiceType.SHOPPING,
            b.btnSvcQueue    to ServiceType.QUEUE,
            b.btnSvcMore     to ServiceType.OTHER
        ).forEach { (btn, type) ->
            btn.setOnClickListener {
                (parentFragment as CustomerFragment).navigateToOrder(type)
            }
        }

        // Recent orders RecyclerView
        // Recent orders RecyclerView
        vm.recentOrders.observe(viewLifecycleOwner) { orders ->
            b.rvRecentOrders.layoutManager = LinearLayoutManager(requireContext())

            b.rvRecentOrders.adapter = OrderAdapter(
                orders = orders,
                onOrderClick = { order ->
                    (parentFragment as CustomerFragment)
                        .showScreen(CustomerFragment.CustScreen.TRACK)
                },
                onAcceptClick = { order ->
                    // TODO: handle accept action
                    // Example:
                    // vm.acceptOrder(order)
                }
            )
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}


