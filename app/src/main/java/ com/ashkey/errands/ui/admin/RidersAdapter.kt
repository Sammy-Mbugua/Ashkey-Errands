package com.ashkey.errands.ui.admin

// ============================================================
// FILE: ui/admin/RidersAdapter.kt
// PURPOSE: RecyclerView adapter for the Riders table.
//          Displays avatar initials, name, status dot,
//          orders, rating, and earnings.
// ============================================================


import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ashkey.errands.R
import com.ashkey.errands.data.model.Rider
import com.ashkey.errands.data.model.RiderStatus
import com.ashkey.errands.databinding.ItemRiderRowBinding

class RidersAdapter(
    private val riders: List<Rider>
) : RecyclerView.Adapter<RidersAdapter.VH>() {

    inner class VH(private val b: ItemRiderRowBinding) :
        RecyclerView.ViewHolder(b.root) {

        fun bind(rider: Rider) {
            // Avatar circle with initials
            b.tvRiderInitials.text = rider.initials

            // Full name
            b.tvRiderName.text = rider.name

            // Status text
            b.tvRiderStatus.text = rider.status.label

            // Status dot color — equivalent to .dot-green / .dot-orange / .dot-gray
            val dotColor = when (rider.status) {
                RiderStatus.ONLINE     -> b.root.context.getColor(R.color.teal)
                RiderStatus.ON_ERRAND  -> b.root.context.getColor(R.color.orange)
                RiderStatus.OFFLINE    -> b.root.context.getColor(R.color.textMuted)
            }
            b.viewStatusDot.setBackgroundTintList(
                android.content.res.ColorStateList.valueOf(dotColor)
            )

            b.tvRiderOrders.text    = rider.ordersToday.toString()
            b.tvRiderRating.text    = rider.ratingDisplay
            b.tvRiderEarnings.text  = rider.formattedEarnings
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = VH(
        ItemRiderRowBinding.inflate(LayoutInflater.from(parent.context), parent, false)
    )
    override fun onBindViewHolder(holder: VH, position: Int) = holder.bind(riders[position])
    override fun getItemCount() = riders.size
}


