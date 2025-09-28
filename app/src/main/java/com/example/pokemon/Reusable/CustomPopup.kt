package com.example.pokemon

import android.app.AlertDialog
import android.content.Context
import android.graphics.Color
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class CustomPopupDialog(
    context: Context,
    private val title: String,
    private val content: String,
    private val buttonText: String,
    private val onButtonClick: () -> Unit
) {

    private var dialog: AlertDialog? = null  // Declare dialog as nullable

    init {
        // Create a LinearLayout for the dialog content
        val layout = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 32, 32, 32)
            setBackgroundColor(Color.WHITE)
        }

        // Title TextView
        val titleTextView = TextView(context).apply {
            text = title
            textSize = 18f
            setTextColor(Color.BLACK)
            setPadding(0, 0, 0, 16)
        }

        // Content TextView
        val contentTextView = TextView(context).apply {
            text = content
            textSize = 16f
            setTextColor(Color.DKGRAY)
            setPadding(0, 0, 0, 16)
        }

        // Button
        val button = Button(context).apply {
            text = buttonText
            setOnClickListener {
                onButtonClick()
                dialog?.dismiss()  // Close the dialog on button click if dialog is initialized
            }
        }

        // Add the views to the layout
        layout.addView(titleTextView)
        layout.addView(contentTextView)
        layout.addView(button)

        // Create the dialog
        val builder = AlertDialog.Builder(context)
        builder.setView(layout)

        // Initialize the dialog
        dialog = builder.create()
    }

    fun show() {
        // Ensure the dialog is shown only after it has been initialized
        dialog?.show()
    }

    fun dismiss() {
        // Dismiss the dialog if it's currently being shown
        dialog?.let {
            if (it.isShowing) {
                it.dismiss()
            }
        }
    }
}
