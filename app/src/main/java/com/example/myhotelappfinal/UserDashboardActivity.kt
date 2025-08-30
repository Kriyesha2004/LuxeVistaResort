package com.example.myhotelappfinal

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class UserDashboardActivity : AppCompatActivity() {

    private lateinit var tvWelcome: TextView
    private lateinit var btnRooms: Button
    private lateinit var btnBookedRooms: Button
    private lateinit var btnServices: Button
    private lateinit var btnBookedServices: Button
    private lateinit var btnLocalAttractions: Button
    private lateinit var btnLogout: Button
    private var userId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_user_dashboard)

        tvWelcome = findViewById(R.id.tvWelcome)
        btnRooms = findViewById(R.id.btnRooms)
        btnBookedRooms = findViewById(R.id.btnBookedRooms)
        btnServices = findViewById(R.id.btnServices)
        btnBookedServices = findViewById(R.id.btnBookedServices)
        btnLocalAttractions = findViewById(R.id.btnLocalAttractions)
        btnLogout = findViewById(R.id.btnLogout)

        // Get userId from intent
        userId = intent.getIntExtra("USER_ID", -1)

        tvWelcome.text = "Welcome Guest 👋"

        // Navigate to Rooms
        btnRooms.setOnClickListener {
            val intent = Intent(this, RoomsActivity::class.java)
            intent.putExtra("USER_ID", userId)
            startActivity(intent)
        }

        // Navigate to Booked Rooms
        btnBookedRooms.setOnClickListener {
            val intent = Intent(this, BookedRoomsActivity::class.java)
            intent.putExtra("USER_ID", userId)
            startActivity(intent)
        }

        // Navigate to Services
        btnServices.setOnClickListener {
            val intent = Intent(this, ServicesActivity::class.java)
            intent.putExtra("USER_ID", userId)
            startActivity(intent)
        }

        // Navigate to Booked Services
        btnBookedServices.setOnClickListener {
            val intent = Intent(this, BookedServicesActivity::class.java)
            intent.putExtra("USER_ID", userId)
            startActivity(intent)
        }

        // Navigate to Local Attractions
        btnLocalAttractions.setOnClickListener {
            startActivity(Intent(this, LocalAttractionsActivity::class.java))
        }

        // Logout
        btnLogout.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}
