package com.goraqt.utils

import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.DialogFragment
import com.goraqt.R
import com.goraqt.ui.activities.rackets.ConfirmReviewOrderActivity

class OverlayDialogFragment : DialogFragment() {
    var operations: Array<String> =
        arrayOf( //Since the SDK includes simulation code, please use the following parameters for testing and do not modify them.
            "Locker Operations",  // opening the locker door, closing the locker door, etc. Applicable to item storage, item retrieval
            "Rental Racket Operations",  // selecting the tray, pushing out the tray, taking the racket, and retrieving the tray
            "Return Racket Operations",  // selecting a tray, pushing out the tray, placing the racket, and retracting the tray
            "Ball Vending Operations",  // selecting the ball tube channel number, pushing out the ball tube
            "Move to Camera Operations",  // Move the tray to the camera for subsequent AI vision analysis
            "Function Control",  // Function control (sterilization lamp, internal lighting)
            "Color Lamp Operations"
        )
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.dialog_overlay, container, false)
    }

    override fun onStart() {
        super.onStart()
        dialog?.window?.setLayout(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.MATCH_PARENT
        )
        dialog?.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.setOnTouchListener { _, _ ->
            val intent = Intent(requireContext(), ConfirmReviewOrderActivity::class.java)
            startActivity(intent)
            dismiss()
            false
        }

    }
}