package com.example.myhotelappfinal

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.myhotelappfinal.data.DatabaseBuilder
import com.example.myhotelappfinal.data.entities.ServiceEntity
import com.example.myhotelappfinal.data.entities.ServiceReservation
import kotlinx.coroutines.launch

class BookedServicesActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: BookedServicesAdapter
    private var userId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_booked_services)

        recyclerView = findViewById(R.id.recyclerViewBookedServices)
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = BookedServicesAdapter()
        recyclerView.adapter = adapter

        userId = intent.getIntExtra("USER_ID", -1)

        if (userId != -1) {
            loadBookedServices()
        } else {
            Toast.makeText(this, "User not found", Toast.LENGTH_SHORT).show()
        }
    }

    private fun loadBookedServices() {
        lifecycleScope.launch {
            val db = DatabaseBuilder.getInstance(this@BookedServicesActivity)

            // Fetch all services once
            val allServices: List<ServiceEntity> = db.serviceDao().getAllServices()

            // Fetch user reservations
            val reservations: List<ServiceReservation> =
                db.serviceReservationDao().getReservationsForUser(userId)

            if (reservations.isNotEmpty()) {
                // Map reservations to service objects
                val services = reservations.mapNotNull { reservation ->
                    allServices.find { it.serviceId == reservation.serviceId }
                }

                adapter.setReservations(services, reservations)
            } else {
                Toast.makeText(this@BookedServicesActivity, "No booked services", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
