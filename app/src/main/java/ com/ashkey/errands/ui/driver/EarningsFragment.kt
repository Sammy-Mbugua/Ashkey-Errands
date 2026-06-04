package com.ashkey.errands.ui.driver

// ============================================================
// FILE: ui/driver/EarningsFragment.kt
// PURPOSE: Driver earnings screen.
//          Shows weekly total, daily bar chart, and M-Pesa
//          withdrawal button.
//
// KEY CONCEPT — Custom Bar Chart with Canvas / ProgressBar:
//   The HTML used div widths (style="width:65%") as bars.
//   In Android we use a ProgressBar (horizontal style) or draw
//   on a Canvas. ProgressBar is the easiest approach and
//   respects theming automatically.
// ============================================================


import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.fragment.app.Fragment
import com.ashkey.errands.R
import com.ashkey.errands.data.repository.OrderRepository
import com.ashkey.errands.databinding.FragmentEarningsBinding
import com.ashkey.errands.utils.showToast

class EarningsFragment : Fragment() {

    private var _b: FragmentEarningsBinding? = null
    private val b get() = _b!!

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _b = FragmentEarningsBinding.inflate(i, c, false); return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Weekly total — exactly "Ksh 12,350" matching HTML
        b.tvWeeklyTotal.text = "Ksh 12,350"
        b.tvWeekPeriod.text  = "This week (Mon–Sat)"

        // Build bar rows dynamically from repository
        buildBars()

        // Withdraw button — onclick="toast('Withdrawal of Ksh 12,350 sent via M-Pesa! ✅')"
        b.btnWithdraw.setOnClickListener {
            showToast("Withdrawal of Ksh 12,350 sent via M-Pesa! ✅")
        }
    }

    /**
     * Programmatically inflates item_earning_bar.xml for each day.
     * Equivalent to the 6 hardcoded .earn-bar divs in the HTML.
     */
    private fun buildBars() {
        val earnings = OrderRepository.getDriverEarnings()
        val container = b.earningsBarsContainer

        earnings.forEachIndexed { index, earning ->
            val row = layoutInflater.inflate(R.layout.item_earning_bar, container, false)

            row.findViewById<TextView>(R.id.tv_day_label).text  = earning.dayLabel
            row.findViewById<TextView>(R.id.tv_day_amount).text = earning.formattedAmount

            val bar = row.findViewById<ProgressBar>(R.id.progress_bar_earning)
            bar.max      = 100
            bar.progress = 0  // start at 0 for animation

            container.addView(row)

            // Animate bar fill after layout — matches CSS transition:width .7s cubic-bezier
            row.post {
                bar.animate()    // ProgressBar doesn't animate natively; use ObjectAnimator
                animateBar(bar, earning.percentage)
            }
        }
    }

    /** Smoothly animates a ProgressBar from 0 to target value */
    private fun animateBar(bar: ProgressBar, targetPercent: Int) {
        val animator = android.animation.ObjectAnimator.ofInt(bar, "progress", 0, targetPercent)
        animator.duration = 700  // 0.7s matching CSS transition
        animator.interpolator =
            android.view.animation.DecelerateInterpolator()
        animator.start()
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}

