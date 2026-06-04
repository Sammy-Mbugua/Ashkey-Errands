package com.ashkey.errands.ui.admin

// ============================================================
// FILE: ui/admin/RidersFragment.kt
// PURPOSE: Rider management screen — table of all riders with
//          status dot, orders today, rating, and earnings.
//
// KEY CONCEPT — Status Dot:
//   The HTML used <span class="dot dot-green"> styled circles.
//   In Android we set a colored circular drawable as the
//   TextView's left compound drawable, or use a custom view.
// ============================================================


import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.ashkey.errands.data.repository.OrderRepository
import com.ashkey.errands.databinding.FragmentRidersBinding

class RidersFragment : Fragment() {

    private var _b: FragmentRidersBinding? = null
    private val b get() = _b!!

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _b = FragmentRidersBinding.inflate(i, c, false); return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        b.rvRiders.layoutManager = LinearLayoutManager(requireContext())
        b.rvRiders.adapter = RidersAdapter(OrderRepository.getRiders())
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}


