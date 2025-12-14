package com.example.mathgame

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.CountDownTimer
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import java.util.Locale
import kotlin.random.Random

class GameActivity : AppCompatActivity() {
    lateinit var question : TextView
    lateinit var answer : EditText
    lateinit var Ok : Button
    lateinit var Next : Button

    lateinit var score : TextView
    lateinit var life : TextView
    lateinit var timer : TextView

    lateinit var countTimer : CountDownTimer
    private val startTimeinMillis : Long = 60000
    var timeLeft : Long = startTimeinMillis

    var operator : ArrayList<String> = arrayListOf("+","-","*")

    var resul :Int = 0
    var id :Int = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_game)

        id = intent.getIntExtra("id",0)
        question = findViewById(R.id.textViewQuestion)
        answer = findViewById(R.id.editTextAnswer)
        Ok = findViewById(R.id.buttonOK)
        Next = findViewById(R.id.buttonNext)
        score = findViewById(R.id.textViewScore)
        life = findViewById(R.id.textViewLife)
        timer = findViewById(R.id.textViewtimer)

        var title :String = when(id){
            0 -> "Addition"
            1 -> "Subtraction"
            2 -> "Multiplication"
            else -> ""
        }

        supportActionBar!!.title = title

        GameContinue()

        Ok.setOnClickListener {
         onClkOK()
        }


        Next.setOnClickListener {
            onClkNext()
        }
    }
    fun GameContinue(){
        var number1 = Random.nextInt(0,100)
        var number2 = Random.nextInt(0,200)

        val op = operator[id]
        question.setText("${number1} ${op} ${number2}")
        answer.setText("")
        resul =  when (op) {
            "+"-> number1 + number2
            "-" -> number1 - number2
            "*" -> number1 * number2
            else -> 0
        }
        setTimer()
    }

    fun onClkOK(){
        if(answer.text.toString() == ""){
            Toast.makeText(this,"Please answer the question or select Next",Toast.LENGTH_LONG).show()
        }else{
            pauseTimer()
            if(answer.text.toString().toInt() == resul){
                score.text = (score.text.toString().toInt() + 10).toString()
                question.text = "Correct...."

            }else{
                question.text = "Sorry Wrong answer ..."
                life.text = (life.text.toString().toInt() - 1).toString()
            }
            answer.setText("")
        }
    }

    fun onClkNext(){
        if(life.text.toString().toInt() <= 0){
            val intent = Intent(this@GameActivity,ResultActivity::class.java)
            intent.putExtra("score",score.text.toString().toInt())
            startActivity(intent)
            finish()
        }else{
            pauseTimer()
            resetTimer()
            GameContinue()

        }
    }

    fun setTimer(){
        countTimer = object : CountDownTimer(timeLeft,1000){
            override fun onTick(millisUntilFinished: Long) {
                timeLeft = millisUntilFinished
                updateText()
                Log.d("timer","${timeLeft}")
            }

            override fun onFinish() {
                pauseTimer()
                resetTimer()

                Log.d("timer","${timeLeft} on finish function")
                question.setText("Sorry !! Your time is up")
                life.text = (life.text.toString().toInt() - 1).toString()
            }

        }.start()
    }

    fun updateText(){
        Log.d("Timer","inside updateText")
        val remainingTime :Int = (timeLeft/1000).toInt()
        timer.text = String.format(Locale.getDefault(),"%02d",remainingTime)
    }

    fun resetTimer(){
        timeLeft = startTimeinMillis
        updateText()
    }

    fun pauseTimer(){
        countTimer.cancel()
    }

}