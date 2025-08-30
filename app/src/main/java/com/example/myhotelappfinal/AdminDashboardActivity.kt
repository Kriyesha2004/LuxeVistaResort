package com.example.myhotelappfinal

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class AdminDashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_dashboard)

        val btnAddRoom: Button = findViewById(R.id.btnAddRoom)
        val btnAddService: Button = findViewById(R.id.btnAddService)
        val btnLogout: Button = findViewById(R.id.btnLogout)

        btnAddRoom.setOnClickListener {
            val intent = Intent(this, AddRoomActivity::class.java)
            startActivity(intent)
        }

        btnAddService.setOnClickListener {
            val intent = Intent(this, AddServiceActivity::class.java)
            startActivity(intent)
        }
        btnLogout.setOnClickListener {
            // Go back to main activity
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish() // optional: prevent going back to admin with back button
        }
    }
}

