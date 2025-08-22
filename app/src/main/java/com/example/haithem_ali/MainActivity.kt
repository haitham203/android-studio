package com.example.haithem_ali

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.google.android.material.textfield.TextInputEditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var emailEditText: EditText
    private lateinit var passEditText: TextInputEditText
    private lateinit var loginBtn: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        emailEditText = findViewById(R.id.editTextTextEmailAddress)
        passEditText = findViewById(R.id.etPass)
        loginBtn = findViewById(R.id.login)

        val sharedPref = getSharedPreferences("myPref", Context.MODE_PRIVATE)

        val savedEmail = sharedPref.getString("email", "") ?: ""
        val savedPass = sharedPref.getString("pass", "") ?: ""
        emailEditText.setText(savedEmail)
        passEditText.setText(savedPass)

        loginBtn.setOnClickListener {
            val email = emailEditText.text?.toString()?.trim().orEmpty()
            val pass = passEditText.text?.toString().orEmpty()

            sharedPref.edit().apply {
                putString("email", email)
                putString("pass", pass)
                apply() // حفظ غير متزامن
            }

            Toast.makeText(this, "تم الحفظ", Toast.LENGTH_SHORT).show()
        }
    }
}
