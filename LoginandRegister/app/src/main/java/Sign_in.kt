package com.example.localvolunteer
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.widget.Button


class   Sign_in : AppCompatActivity(){
    override fun onCreate(savedIntanceStage: Bundle?){
        enableEdgeToEdge()
        super.onCreate(savedIntanceStage)
        setContentView(R.layout.sign_in)

      val btnsign_in = findViewById<Button>(R.id.btn_sign_in)
        btnsign_in.setOnClickListener {
            val intent = Intent(this, R.layout.sign_in::class.java)
            startActivity(intent)
            finish()
        }
    }
}