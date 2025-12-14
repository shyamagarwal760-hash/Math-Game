package com.example.mathgame

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class MainActivity : AppCompatActivity() {
    lateinit var addButton : Button
    lateinit var subButton : Button
    lateinit var mulButton : Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        addButton = findViewById(R.id.buttonAdd)
        subButton = findViewById(R.id.buttonSub)
        mulButton = findViewById(R.id.buttonMul)

        addButton.setOnClickListener {
            var intent = Intent(this@MainActivity,GameActivity::class.java)
            intent.putExtra("id",0)
            startActivity(intent)
        }
        subButton.setOnClickListener {
            var intent = Intent(this@MainActivity,GameActivity::class.java)
            intent.putExtra("id",1)
            startActivity(intent)
        }
        mulButton.setOnClickListener {
            var intent = Intent(this@MainActivity,GameActivity::class.java)
            intent.putExtra("id",2)
            startActivity(intent)
        }
    }
}