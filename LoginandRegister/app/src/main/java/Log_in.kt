package com.example.localvolunteer
import android.content.Intent
import android.os.Bundle
import android.text.Spannable
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.text.Spanned
import android.text.TextPaint
import android.text.method.LinkMovementMethod
import android.text.style.ClickableSpan
import android.text.SpannableString
import android.view.View
import android.widget.TextView
import android.widget.Toast
import com.example.localvolunteer.databinding.LogInBinding
import com.google.firebase.auth.FirebaseAuth
import android.content.Context
import android.net.NetworkCapabilities
import android.net.ConnectivityManager

class Log_in : AppCompatActivity() {
    private lateinit var binding: LogInBinding
    private lateinit var firebaseAuth: FirebaseAuth
    override fun onCreate(savedInstance: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstance)
        binding = LogInBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val dbHelper = Loginoffline(this)

        firebaseAuth = FirebaseAuth.getInstance()
        binding.btnlogIn.setOnClickListener {
            val email = binding.txtLogEmail.text.toString()
            val pass = binding.txtLogPass.text.toString()

            if (email.isNotEmpty() && pass.isNotEmpty()){

                if (isOnline(this)){
                    firebaseAuth.signInWithEmailAndPassword(email,pass).addOnCompleteListener { task ->

                        if(task.isSuccessful){
                            dbHelper.insertUser(email, pass)
                            Toast.makeText(this, "Successful Log in", Toast.LENGTH_SHORT).show()
                            startActivity(Intent(this, WelcomeAct::class.java))
                        } else{
                            Toast.makeText(this,"Incorrect Password or Email", Toast.LENGTH_SHORT).show()
                        }
                    }

                }else{

                    if (dbHelper.checkUser(email,pass)){
                        Toast.makeText(this,"Offline login Successful :>", Toast.LENGTH_SHORT).show()
                        startActivity(Intent(this, WelcomeAct::class.java))
                    }
                }
            }else{
                Toast.makeText(this,"Empty fields are not allowed",Toast.LENGTH_SHORT).show()
            }

        }


        val txtSignup = findViewById<TextView>(R.id.txt_signup)
        val text = getString(R.string.sign_up)
        val spannableString = SpannableString(text)
        spannableString.setSpan(
            object : ClickableSpan() {
                override fun onClick(widget: View) {
                    val intent = Intent(this@Log_in, Create_acc::class.java)
                    startActivity(intent)
                }

                override fun updateDrawState(ds: TextPaint) {
                    super.updateDrawState(ds)
                    ds.isUnderlineText = true
                }
            }, 0,
            text.length,
            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        )
        txtSignup.text = spannableString
        txtSignup.movementMethod = LinkMovementMethod.getInstance()

        val txtForgotPassword = findViewById<TextView>(R.id.txt_L_forget_password)
        val forgotPassText = getString(R.string.Forget_Password)
        val spannableForgot = SpannableString(forgotPassText)
        spannableForgot.setSpan(
            object : ClickableSpan() {
                override fun onClick(widget: View) {
                    val intent = Intent(this@Log_in, Forgotpass::class.java)
                    startActivity(intent)
                }

                override fun updateDrawState(ds: TextPaint) {
                    super.updateDrawState(ds)
                    ds.isUnderlineText = true
                }
            }, 0,
            forgotPassText.length,
            Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
        )
        txtForgotPassword.text = spannableForgot
        txtForgotPassword.movementMethod = LinkMovementMethod.getInstance()

    }
    private fun isOnline(context: Context): Boolean{
        val connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val network = connectivityManager.activeNetwork ?: return false
        val networkCapabilities = connectivityManager.getNetworkCapabilities(network) ?: return false

        return  networkCapabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) ||
                networkCapabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) ||
                networkCapabilities.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET)

    }


}

