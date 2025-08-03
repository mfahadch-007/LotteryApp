package com.example.lotteryapp

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SecondActivity : AppCompatActivity() {

    private lateinit var guessIntroTxt: TextView
    private lateinit var guessNumberTxt: TextView
    private lateinit var shareButton: TextView
    private lateinit var nameTxt: TextView

    private var guessNumber: Int = 0
    private var userName: String? = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_second)

        guessIntroTxt = findViewById(R.id.guess_Intro)
        guessNumberTxt = findViewById(R.id.guess_number_Txt)
        nameTxt = findViewById(R.id.nameTxt)
        shareButton = findViewById(R.id.share_Button)


        generateRandomNumber()
        retrieveUsername()

        shareButton.setOnClickListener {

            shareResults(userName, guessNumber)

        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun generateRandomNumber(){

        guessNumber = (1..30).random()
        guessNumberTxt.text = guessNumber.toString()

    }

    fun retrieveUsername(){

        userName = intent.getStringExtra("userName")
        nameTxt.text = userName

    }

    fun shareResults(userName: String?, guessNumber: Int){

        val intent: Intent = Intent(Intent.ACTION_SEND)
        intent.type = "text/plain"

        intent.putExtra(Intent.EXTRA_SUBJECT, userName + " generate this number!")
        intent.putExtra(Intent.EXTRA_TEXT,userName + " guess number is: " + guessNumber)

        startActivity(Intent.createChooser(intent,"Share your results"))
    }
}