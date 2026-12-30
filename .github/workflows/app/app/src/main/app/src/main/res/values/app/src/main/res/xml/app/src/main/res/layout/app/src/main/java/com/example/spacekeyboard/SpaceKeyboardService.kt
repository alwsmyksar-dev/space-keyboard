package com.example.spacekeyboard

import android.inputmethodservice.InputMethodService
import android.view.View
import android.widget.Button

class SpaceKeyboardService : InputMethodService() {
    override fun onCreateInputView(): View {
        val view = layoutInflater.inflate(R.layout.keyboard_view, null)

        view.findViewById<Button>(R.id.btn_space).setOnClickListener {
            currentInputConnection?.commitText("~~~~~~", 1)
        }

        view.findViewById<Button>(R.id.btn_backspace).setOnClickListener {
            currentInputConnection?.deleteSurroundingText(1, 0)
        }

        view.findViewById<Button>(R.id.btn_switch).setOnClickListener {
            switchToPreviousInputMethod()
        }

        return view
    }
}
