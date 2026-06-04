package com.ashkey.errands.ui.customer

import android.animation.ObjectAnimator
import android.os.Bundle
import android.view.*
import android.view.animation.AccelerateDecelerateInterpolator
import androidx.fragment.app.Fragment
import com.ashkey.errands.databinding.FragmentTrackBinding

class TrackFragment : Fragment() {

    private var _binding: FragmentTrackBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTrackBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // SAFE VIEW REFERENCES (match XML)
        binding.tvOrderId.text = "ORD-001"
        binding.tvDistance.text = "3.2 km"
        binding.tvRider.text = "John Rider"
        binding.tvServiceType.text = "Delivery"
        binding.tvRoute.text = "Athi River → Nairobi"

        binding.btnAccept.setOnClickListener {
            // handle accept action
        }

        animateBounce()
        animatePulse()
    }

    private fun animateBounce() {
        val pin = binding.mapPin

        ObjectAnimator.ofFloat(pin, View.TRANSLATION_Y, 0f, -16f, 0f).apply {
            duration = 2000
            repeatCount = ObjectAnimator.INFINITE
            interpolator = AccelerateDecelerateInterpolator()
        }.start()
    }

    private fun animatePulse() {
        val dot = binding.trackDotCurrent

        val scaleX = ObjectAnimator.ofFloat(dot, View.SCALE_X, 1f, 1.18f, 1f)
        val scaleY = ObjectAnimator.ofFloat(dot, View.SCALE_Y, 1f, 1.18f, 1f)

        listOf(scaleX, scaleY).forEach {
            it.duration = 1500
            it.repeatCount = ObjectAnimator.INFINITE
            it.interpolator = AccelerateDecelerateInterpolator()
            it.start()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}