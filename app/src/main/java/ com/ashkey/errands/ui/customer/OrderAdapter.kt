package com.ashkey.errands.ui.customer

// ============================================================
// FILE: ui/customer/OrderAdapter.kt
// PURPOSE: RecyclerView Adapter that binds Order data to
//          each order card view (item_order_card.xml).
//
// KEY CONCEPT — RecyclerView.Adapter:
//   Three methods to implement:
//   - onCreateViewHolder(): inflate the item layout
//   - onBindViewHolder(): fill views with data for position N
//   - getItemCount(): total number of items
// ============================================================


import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ashkey.errands.data.model.Order
import com.ashkey.errands.data.model.OrderStatus
import com.ashkey.errands.databinding.ItemOrderCardBinding
import com.ashkey.errands.R

class OrderAdapter(
    private val orders: List<Order>,
    private val onOrderClick: (Order) -> Unit,
    private val onAcceptClick: (Order) -> Unit
) : RecyclerView.Adapter<OrderAdapter.OrderViewHolder>() {

    /**
     * ViewHolder caches view references for each list item.
     * Avoids expensive findViewById() calls during fast scrolling.
     */
    inner class OrderViewHolder(
        private val binding: ItemOrderCardBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        /**
         * Bind an Order object to this ViewHolder's views.
         * Called each time this ViewHolder is recycled for a new item.
         */
        fun bind(order: Order) {
            // Order ID — e.g. "#AE-2048"
            binding.tvOrderId.text = "#${order.id}"

            // Service type with emoji — e.g. "🛒 Grocery"
            binding.tvServiceType.text =
                "${order.serviceType.emoji} ${order.serviceType.displayName}"

            // Route — e.g. "CBD → Karen"
            binding.tvRoute.text = order.routeLabel

            // Price — e.g. "Ksh 400"
            binding.tvPrice.text = order.formattedPrice

            // Distance — e.g. "12.5 km"
            binding.tvDistance.text = "${order.distanceKm} km"

            // Status badge — color changes per status
            binding.tvStatusBadge.text = order.status.name
                .replace("_", " ")
                .lowercase()
                .replaceFirstChar { it.uppercase() }

            // Set badge background color based on status
            // Equivalent to CSS classes: badge-success, badge-warning, etc.
            val (bgColor, textColor) = when (order.status) {
                OrderStatus.DELIVERED  -> Pair(
                    R.color.badgeSuccessBg, R.color.badgeSuccessText)
                OrderStatus.IN_TRANSIT -> Pair(
                    R.color.badgeWarningBg, R.color.badgeWarningText)
                OrderStatus.PENDING    -> Pair(
                    R.color.orangeLight, R.color.orangeDark)
                OrderStatus.CANCELLED  -> Pair(
                    android.R.color.holo_red_light, android.R.color.holo_red_dark)
            }
            binding.tvStatusBadge.setBackgroundColor(
                binding.root.context.getColor(bgColor))
            binding.tvStatusBadge.setTextColor(
                binding.root.context.getColor(textColor))

            // Rider info
            binding.tvRider.text = order.riderName ?: "Unassigned"

            // Whole card click passes the order back via the lambda
            binding.root.setOnClickListener { onOrderClick(order) }
            binding.btnAccept.setOnClickListener {
                onAcceptClick(order)
            }
        }
    }

    // Called when RecyclerView needs a new ViewHolder (no recycled ones available)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val binding = ItemOrderCardBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return OrderViewHolder(binding)
    }

    // Called to fill data into a ViewHolder at a given position
    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        holder.bind(orders[position])
    }

    // Total number of items — RecyclerView uses this to know when to stop
    override fun getItemCount(): Int = orders.size
}
