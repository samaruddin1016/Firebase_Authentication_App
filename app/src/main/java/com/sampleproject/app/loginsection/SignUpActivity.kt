package com.sampleproject.app.loginsection

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.sampleproject.app.R
import com.sampleproject.app.databinding.ActivitySignUpBinding

class SignUpActivity : AppCompatActivity() {

    private lateinit var firebaseAuth: FirebaseAuth
    private lateinit var binding: ActivitySignUpBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding=ActivitySignUpBinding.inflate(layoutInflater)
        setContentView(binding.root)

        firebaseAuth=FirebaseAuth.getInstance()

        binding.signUp.setOnClickListener {
            val email =binding.userEmail.text.toString()
            val password =binding.userPassword.text.toString()

            if(email.isNotEmpty() && password.isNotEmpty()){
                if(password.length<6){
                    Toast.makeText(this,"Password length must be greater than 5",Toast.LENGTH_SHORT).show()
                }else {
                    firebaseAuth.createUserWithEmailAndPassword(email, password)
                        .addOnCompleteListener(this) { task ->

                            if (task.isSuccessful) {
                                Toast.makeText(this, "Signup Successful", Toast.LENGTH_SHORT).show()
                                val intent = Intent(this, LoginActivity::class.java)
                                startActivity(intent)
                                finish()
                            } else {
                                Toast.makeText(this, "Signup Unsuccessful", Toast.LENGTH_SHORT)
                                    .show()
                            }
                        }
                }
            }else{
                Toast.makeText(this,"Enter Email and Password",Toast.LENGTH_SHORT).show()
            }
        }

    }
}