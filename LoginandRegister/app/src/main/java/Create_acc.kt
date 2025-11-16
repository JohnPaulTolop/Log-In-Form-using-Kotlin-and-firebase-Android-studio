package com.example.localvolunteer

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import android.text.SpannableString
import android.text.Spanned
import android.text.TextPaint
import android.text.method.LinkMovementMethod
import android.text.style.ClickableSpan
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.localvolunteer.databinding.CreateAccBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class Create_acc : AppCompatActivity() {
    private lateinit var binding: CreateAccBinding
    private lateinit var firebaseAuth: FirebaseAuth
    private lateinit var database: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = CreateAccBinding.inflate(layoutInflater)
        setContentView(binding.root)

        firebaseAuth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance().getReference("Users")

        binding.btnCreateAcc.setOnClickListener {
            val email = binding.txtCEmail.text.toString()
            val username = binding.txtCUsername.text.toString()
            val password = binding.txtCPass.text.toString()
            val confirmPass = binding.txtRetypepass.text.toString()

            if (username.isNotEmpty()&& email.isNotEmpty() && password.isNotEmpty() && confirmPass.isNotEmpty()) {
                if (password == confirmPass) {
                    firebaseAuth.createUserWithEmailAndPassword(email, password)
                        .addOnCompleteListener { task ->
                            if (task.isSuccessful) {
                                Toast.makeText(this, "Account created!", Toast.LENGTH_SHORT).show()
                                startActivity(Intent(this, Log::class.java))
                            } else {
                                val message = task.exception?.message
                                Toast.makeText(this, "Sign up failed: $message", Toast.LENGTH_LONG).show()
                                task.exception?.printStackTrace()
                            }
                        }
                } else {
                    Toast.makeText(this, "Passwords do not match.", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Empty fields are not allowed!", Toast.LENGTH_SHORT).show()
            }
        }


        val txtSignin = findViewById<TextView>(R.id.txt_signin)
        val text = "Sign in"
        val spannableString = SpannableString(text)
        spannableString.setSpan(object : ClickableSpan() {
            override fun onClick(widget: View) {
                val intent = Intent(this@Create_acc, Log_in::class.java)
                startActivity(intent)
            }
            override fun updateDrawState(ds: TextPaint) {
                super.updateDrawState(ds)
                ds.isUnderlineText = true
            }
        }, 0, text.length, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        txtSignin.text = spannableString
        txtSignin.movementMethod = LinkMovementMethod.getInstance()
    }
}
