package com.example.myhotelappfinal

import android.app.DatePickerDialog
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
import java.text.SimpleDateFormat
import java.util.*

class ServicesActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ServicesAdapter
    private var currentUserId: Int = -1 // will get from intent

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_services)

        recyclerView = findViewById(R.id.recyclerViewServices)
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = ServicesAdapter { service -> pickReservationDate(service) }
        recyclerView.adapter = adapter

        // Get userId from intent
        currentUserId = intent.getIntExtra("USER_ID", -1)
        if (currentUserId == -1) {
            Toast.makeText(this, "User not found", Toast.LENGTH_SHORT).show()
            finish()
        }

        loadServices()
    }

    private fun loadServices() {
        lifecycleScope.launch {
            val db = DatabaseBuilder.getInstance(this@ServicesActivity)
            val services: List<ServiceEntity> = db.serviceDao().getAllServices()
            if (services.isNotEmpty()) {
                adapter.setServices(services)
            } else {
                Toast.makeText(this@ServicesActivity, "No services available", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun pickReservationDate(service: ServiceEntity) {
        val calendar = Calendar.getInstance()
        val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

        DatePickerDialog(
            this,
            { _, year, month, day ->
                val selectedDate = Calendar.getInstance()
                selectedDate.set(year, month, day)
                saveReservation(service, dateFormat.format(selectedDate.time))
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    private fun saveReservation(service: ServiceEntity, date: String) {
        lifecycleScope.launch {
            val db = DatabaseBuilder.getInstance(this@ServicesActivity)
            val reservation = ServiceReservation(
                userId = currentUserId, // now uses actual logged-in user
                serviceId = service.serviceId,
                date = date
            )
            db.serviceReservationDao().insert(reservation)
            runOnUiThread {
                Toast.makeText(this@ServicesActivity, "Service reserved for $date", Toast.LENGTH_SHORT).show()
            }
        }
    }
}

