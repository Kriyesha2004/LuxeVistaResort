package com.example.myhotelappfinal

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.myhotelappfinal.data.DatabaseBuilder
import com.example.myhotelappfinal.data.entities.User
import kotlinx.coroutines.launch

class RegisterActivity : AppCompatActivity() {

    private lateinit var etRegEmail: EditText
    private lateinit var etRegPassword: EditText
    private lateinit var etRegConfirmPassword: EditText
    private lateinit var btnRegister: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        etRegEmail = findViewById(R.id.etRegEmail)
        etRegPassword = findViewById(R.id.etRegPassword)
        etRegConfirmPassword = findViewById(R.id.etRegConfirmPassword)
        btnRegister = findViewById(R.id.btnRegister)

        val userDao = DatabaseBuilder.getInstance(applicationContext).userDao() // Use DatabaseBuilder

        btnRegister.setOnClickListener {
            val email = etRegEmail.text.toString().trim()
            val password = etRegPassword.text.toString().trim()
            val confirmPassword = etRegConfirmPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show()
            } else if (password != confirmPassword) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
            } else {
                val user = User(name = "", email = email, password = password)

                // Insert user into the database asynchronously
                lifecycleScope.launch {
                    // Check if user already exists
                    val existingUser = userDao.findByEmail(email)
                    if (existingUser == null) {
                        val result = userDao.insert(user)
                        if (result > 0) {
                            Toast.makeText(this@RegisterActivity, "Registration Successful for $email", Toast.LENGTH_SHORT).show()
                            finish() // Go back to login
                        } else {
                            Toast.makeText(this@RegisterActivity, "Error during registration", Toast.LENGTH_SHORT).show()
                        }
                    } else {
                        Toast.makeText(this@RegisterActivity, "Email already registered", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }
}
