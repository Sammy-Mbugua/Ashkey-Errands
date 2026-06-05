package com.ashkey.errands.ui.driver

// ============================================================
// FILE: ui/driver/AssignmentAdapter.kt
// PURPOSE: RecyclerView adapter for AssignmentDto objects from the API.
//          Replaces the old AvailableOrderAdapter for the driver home screen.
// ============================================================

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.ashkey.errands.data.remote.dto.AssignmentDto
import com.ashkey.errands.databinding.ItemAvailableOrderBinding

class AssignmentAdapter(
    private val onAccept:  (AssignmentDto) -> Unit,
    private val onDecline: (AssignmentDto) -> Unit
) : ListAdapter<AssignmentDto, AssignmentAdapter.VH>(DIFF) {

    inner class VH(private val b: ItemAvailableOrderBinding) :
        RecyclerView.ViewHolder(b.root) {

        fun bind(item: AssignmentDto) {
            b.tvOrderId.text      = "#${item.requestId.take(8).uppercase()}"
            b.tvServiceType.text  = "📦 Assignment"
            b.tvRoute.text        = "Request ID: ${item.requestId.take(8)}"
            b.tvDistance.text     = "Attempt #${item.attemptNumber}"
            b.tvEarning.text      = item.assignmentStatus.replaceFirstChar { it.uppercase() }

            b.btnAccept.setOnClickListener  { onAccept(item)  }
            b.btnDecline.setOnClickListener { onDecline(item) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = VH(
        ItemAvailableOrderBinding.inflate(LayoutInflater.from(parent.context), parent, false)
    )

    override fun onBindViewHolder(holder: VH, position: Int) = holder.bind(getItem(position))

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<AssignmentDto>() {
            override fun areItemsTheSame(a: AssignmentDto, b: AssignmentDto) = a.id == b.id
            override fun areContentsTheSame(a: AssignmentDto, b: AssignmentDto) = a == b
        }
    }
}
