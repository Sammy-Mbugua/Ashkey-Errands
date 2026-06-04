package com.ashkey.errands.ui.driver

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ashkey.errands.data.model.Order
import com.ashkey.errands.databinding.ItemAvailableOrderBinding

class AvailableOrderAdapter(
    private val orders: List<Order>,
    private val onAccept: (Order) -> Unit,
    private val onDecline: (Order) -> Unit
) : RecyclerView.Adapter<AvailableOrderAdapter.VH>() {

    inner class VH(private val b: ItemAvailableOrderBinding) :
        RecyclerView.ViewHolder(b.root) {

        fun bind(order: Order) {
            b.tvOrderId.text = "#${order.id}"
            b.tvServiceType.text = "${order.serviceType.emoji} ${order.serviceType.displayName}"
            b.tvRoute.text = order.routeLabel
            b.tvDistance.text = "${order.distanceKm} km"
            b.tvEarning.text = order.formattedPrice

            b.btnAccept.setOnClickListener { onAccept(order) }
            b.btnDecline.setOnClickListener { onDecline(order) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = VH(
        ItemAvailableOrderBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
    )

    override fun onBindViewHolder(holder: VH, position: Int) =
        holder.bind(orders[position])

    override fun getItemCount() = orders.size
}