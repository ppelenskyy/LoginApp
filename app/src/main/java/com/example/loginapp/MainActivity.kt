package com.example.loginapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.loginapp.databinding.ActivityMainBinding
import com.example.loginapp.model.UserAPP
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity(), View.OnClickListener {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.buttonLogin.setOnClickListener(this)
        binding.buttonRegister?.setOnClickListener(this)
        binding.buttonForgotPassword.setOnClickListener(this)
        binding.editTextEmail.setOnClickListener(this)
        binding.editTextPassword.setOnClickListener(this)
        binding.imageButtonGoogle.setOnClickListener(this)
        binding.imageButtonFacebook.setOnClickListener(this)
    }

    override fun onRestart() {
        super.onRestart()
        binding.editTextEmail.text.clear()
        binding.editTextPassword.text.clear()
    }

    override fun onClick(v: View?) {
        var email = binding.editTextEmail.text.toString()
        var password = binding.editTextPassword.text.toString()

        when (v?.id) {
            binding.buttonLogin.id -> {
                if (email.isEmpty() || password.isEmpty()) {
                    Snackbar.make(
                        binding.root,
                        resources.getString(R.string.snack_empty_data),
                        Snackbar.LENGTH_LONG
                    ).show()
                } else if (email == "admin" && password == "admin") {
                    Snackbar.make(
                        binding.root,
                        resources.getString(R.string.snack_login_ok),
                        Snackbar.LENGTH_LONG
                    ).show()
                    var intent: Intent = Intent(this, SecondActivity::class.java)
                    var user: UserAPP = UserAPP(
                        mail = email,
                        pass = password
                    )
                    intent.putExtra("userAPP", user)
                    startActivity(intent)
                } else if (email == "admin") {
                    Snackbar.make(
                        binding.root,
                        resources.getString(R.string.snack_password_incorrect),
                        Snackbar.LENGTH_LONG
                    ).show()
                } else {
                    Snackbar.make(
                        binding.root,
                        resources.getString(R.string.snack_email_incorrect),
                        Snackbar.LENGTH_LONG
                    ).show()
                }
            }
            binding.buttonRegister?.id -> {
                Snackbar.make(
                    binding.root,
                    "Register ok",
                    Snackbar.LENGTH_LONG
                ).show()
            }
            binding.buttonForgotPassword.id -> {
                Snackbar.make(
                    binding.root,
                    "Forgot password ok",
                    Snackbar.LENGTH_LONG
                ).show()
            }
            binding.imageButtonGoogle.id -> {
                Snackbar.make(
                    binding.root,
                    "Google button ok",
                    Snackbar.LENGTH_LONG
                ).show()
            }
            binding.imageButtonFacebook.id -> {
                Snackbar.make(
                    binding.root,
                    "Facebook button ok",
                    Snackbar.LENGTH_LONG
                ).show()
            }
        }
    }
}