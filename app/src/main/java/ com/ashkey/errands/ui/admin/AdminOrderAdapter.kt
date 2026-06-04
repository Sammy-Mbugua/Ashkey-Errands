package com.ashkey.errands.ui.admin

// ============================================================
// FILE: ui/admin/AdminOrderAdapter.kt
// PURPOSE: RecyclerView adapter for the Admin live orders table.
//          Each row displays 6 columns with a colored status badge.
// ============================================================


import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ashkey.errands.data.model.Order
import com.ashkey.errands.data.model.OrderStatus
import com.ashkey.errands.databinding.ItemAdminOrderRowBinding
import com.ashkey.errands.R

class AdminOrderAdapter(
    private val orders: List<Order>
) : RecyclerView.Adapter<AdminOrderAdapter.VH>() {

    inner class VH(private val b: ItemAdminOrderRowBinding) :
        RecyclerView.ViewHolder(b.root) {

        fun bind(order: Order) {
            b.tvAdminOrderId.text = "#${order.id}"
            b.tvAdminCustomer.text = order.customerName
            b.tvAdminType.text = "${order.serviceType.emoji} ${order.serviceType.displayName}"
            b.tvAdminRider.text = order.riderName ?: "Unassigned"
            b.tvAdminStatus.text = order.status.name.replace("_", " ")
            b.tvAdminValue.text = order.formattedPrice

            val context = b.root.context

            val (bg, fg) = when (order.status) {
                OrderStatus.DELIVERED -> Pair(
                    R.color.badgeSuccessBg,
                    R.color.badgeSuccessText
                )

                OrderStatus.IN_TRANSIT -> Pair(
                    R.color.badgeWarningBg,
                    R.color.badgeWarningText
                )

                OrderStatus.PENDING -> Pair(
                    R.color.orangeLight,
                    R.color.orangeDark
                )

                OrderStatus.CANCELLED -> Pair(
                    R.color.badgeErrorBg,
                    R.color.badgeErrorText
                )
            }

            // SAFE COLOR APPLY
            b.tvAdminStatus.setBackgroundColor(
                androidx.core.content.ContextCompat.getColor(context, bg)
            )

            b.tvAdminStatus.setTextColor(
                androidx.core.content.ContextCompat.getColor(context, fg)
            )
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = VH(
        ItemAdminOrderRowBinding.inflate(LayoutInflater.from(parent.context), parent, false)
    )
    override fun onBindViewHolder(holder: VH, position: Int) = holder.bind(orders[position])
    override fun getItemCount() = orders.size
}



