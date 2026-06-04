package com.ashkey.errands.ui.customer

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import com.ashkey.errands.databinding.FragmentProfileBinding
import com.ashkey.errands.utils.showToast

class ProfileFragment : Fragment() {

    private var _b: FragmentProfileBinding? = null
    private val b get() = _b!!

    override fun onCreateView(
        i: LayoutInflater,
        c: ViewGroup?,
        s: Bundle?
    ): View {
        _b = FragmentProfileBinding.inflate(i, c, false)
        return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Profile info
        b.tvInitials.text = "JM"
        b.tvFullName.text = "Jane Mwangi"
        b.tvPhone.text = "0797 191 152"

        // Stats
        b.statTotalErrands.text = "23"
        b.statTotalSpent.text = "Ksh 8,450"
        b.statRating.text = "⭐ 4.8"
        b.statActive.text = "2"

        // Saved locations
        b.savedLocHome.setOnClickListener {
            showToast("🏠 Home selected")
        }

        b.savedLocOffice.setOnClickListener {
            showToast("💼 Office selected")
        }

        b.savedLocAdd.setOnClickListener {
            showToast("Add new location coming soon!")
        }

        // Actions
        b.btnEditProfile.setOnClickListener {
            showToast("Edit profile clicked")
        }

        b.btnLogout.setOnClickListener {
            showToast("Logging out...")
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _b = null
    }
}