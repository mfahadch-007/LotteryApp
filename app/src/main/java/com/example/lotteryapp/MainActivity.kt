package com.example.lotteryapp

import android.content.Context
import android.content.Intent
import android.content.res.ColorStateList
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    lateinit var welcomeText: TextView
    lateinit var errorText: TextView
    lateinit var editText: EditText
    lateinit var guessButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        welcomeText = findViewById(R.id.welComeText)
        errorText = findViewById(R.id.error_Text)
        editText = findViewById(R.id.editText)
        guessButton = findViewById(R.id.guessButton)


        guessButton.setOnClickListener { view: View ->

            changeEdtTextState()
            hideMobileKeyboard(view)

            val userName: String = editText.text.toString().trim()

            if (userName == "") {

                editText.backgroundTintList = ColorStateList.valueOf(
                    ContextCompat.getColor(
                        this@MainActivity,
                        R.color.edt_Error
                    )
                )

                errorText.visibility = View.VISIBLE

            } else {

                val intent = Intent(
                    this@MainActivity,
                    SecondActivity::class.java
                )  // Creating an Intent here
                intent.putExtra("userName", userName)

                startActivity(intent)

            }


        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun hideMobileKeyboard(view: View) {
        if (editText.hasFocus()) {
            val imm: InputMethodManager = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.hideSoftInputFromWindow(view.windowToken, 0)
            editText.clearFocus()
        }
    }

    fun changeEdtTextState() {

        editText.setOnFocusChangeListener { v, hasFocus ->

            if (hasFocus) {
                editText.backgroundTintList =
                    ColorStateList.valueOf(ContextCompat.getColor(this@MainActivity, R.color.white))
                errorText.visibility = View.INVISIBLE
            }

        }

    }
}