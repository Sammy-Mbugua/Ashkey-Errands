package com.ashkey.errands.ui.driver

// ============================================================
// FILE: ui/driver/DrvHomeFragment.kt  (UPDATED)
// PURPOSE: Observes DriverViewModel for real pending assignments
//          and wires Accept/Decline to the API.
// ============================================================

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.ashkey.errands.data.remote.dto.AssignmentDto
import com.ashkey.errands.databinding.FragmentDrvHomeBinding
import com.ashkey.errands.utils.showToast

class DrvHomeFragment : Fragment() {

    private var _binding: FragmentDrvHomeBinding? = null
    private val binding get() = _binding!!

    // Share ViewModel with parent DriverFragment
    private val vm: DriverViewModel by viewModels({ requireParentFragment() })

    // Adapter that now receives AssignmentDto list
    private lateinit var assignmentAdapter: AssignmentAdapter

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
        observeViewModel()
    }

    private fun setupRecycler() {
        assignmentAdapter = AssignmentAdapter(
            onAccept  = { assignment -> vm.acceptAssignment(assignment.id) },
            onDecline = { assignment -> vm.declineAssignment(assignment.id) }
        )
        binding.rvAvailableOrders.layoutManager = LinearLayoutManager(requireContext())
        binding.rvAvailableOrders.adapter = assignmentAdapter
    }

    private fun setupSwitch() {
        binding.switchOnline.setOnCheckedChangeListener { _, isChecked ->
            vm.setOnlineStatus(isChecked)
            updateStatusUI(isChecked)
        }
    }

    private fun observeViewModel() {
        vm.pendingAssignments.observe(viewLifecycleOwner) { assignments ->
            assignmentAdapter.submitList(assignments)
            updateStatusUI(vm.isOnline.value ?: false)
        }

        vm.error.observe(viewLifecycleOwner) { msg ->
            msg?.let {
                showToast(it)
                vm.clearError()
            }
        }
    }

    private fun updateStatusUI(online: Boolean) {
        if (_binding == null) return
        binding.tvOnlineStatus.text = if (online) "Online" else "Offline"
        binding.tvOfflineMessage.visibility = if (online) View.GONE else View.VISIBLE
        binding.rvAvailableOrders.visibility = if (online) View.VISIBLE else View.GONE
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
