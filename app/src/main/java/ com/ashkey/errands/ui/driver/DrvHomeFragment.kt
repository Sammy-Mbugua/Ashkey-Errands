package com.ashkey.errands.ui.driver

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.ashkey.errands.databinding.FragmentDrvHomeBinding
import com.ashkey.errands.utils.showToast

class DrvHomeFragment : Fragment() {

    private var _binding: FragmentDrvHomeBinding? = null
    private val binding get() = _binding!!

    private var isOnline = true

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDrvHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecycler()
        setupSwitch()
        updateUI()
    }

    private fun setupRecycler() {
        binding.rvAvailableOrders.layoutManager =
            LinearLayoutManager(requireContext())

        // FIXED CLASS NAME
        binding.rvAvailableOrders.adapter =
            AvailableOrderAdapter(
                orders = emptyList(),
                onAccept = {
                    showToast("Order accepted ✅")
                },
                onDecline = {
                    showToast("Order declined ❌")
                }
            )
    }

    private fun setupSwitch() {
        binding.switchOnline.setOnCheckedChangeListener { _, isChecked ->
            isOnline = isChecked
            updateUI()
        }
    }

    private fun updateUI() {
        if (!isAdded || _binding == null) return

        if (isOnline) {
            binding.tvOnlineStatus.text = "Online"
            binding.tvOfflineMessage.visibility = View.GONE
            binding.rvAvailableOrders.visibility = View.VISIBLE
        } else {
            binding.tvOnlineStatus.text = "Offline"
            binding.tvOfflineMessage.visibility = View.VISIBLE
            binding.rvAvailableOrders.visibility = View.GONE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}