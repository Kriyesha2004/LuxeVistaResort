package com.example.myhotelappfinal

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.myhotelappfinal.data.DatabaseBuilder
import com.example.myhotelappfinal.data.entities.Booking
import com.example.myhotelappfinal.data.entities.RoomEntity
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class RoomsActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: RoomsAdapter
    private var currentUserId: Int = -1 // will get from intent

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_rooms)

        recyclerView = findViewById(R.id.recyclerViewRooms)
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = RoomsAdapter { room -> pickBookingDates(room) }
        recyclerView.adapter = adapter

        // Get userId from intent
        currentUserId = intent.getIntExtra("USER_ID", -1)
        if (currentUserId == -1) {
            Toast.makeText(this, "User not found", Toast.LENGTH_SHORT).show()
            finish()
        }

        loadRooms()
    }

    private fun loadRooms() {
        lifecycleScope.launch {
            val db = DatabaseBuilder.getInstance(this@RoomsActivity)
            val rooms: List<RoomEntity> = db.roomDao().getAvailableRooms()
            if (rooms.isNotEmpty()) {
                adapter.setRooms(rooms)
            } else {
                Toast.makeText(this@RoomsActivity, "No available rooms", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun pickBookingDates(room: RoomEntity) {
        val calendar = Calendar.getInstance()
        val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

        DatePickerDialog(
            this,
            { _, startYear, startMonth, startDay ->
                val startDate = Calendar.getInstance()
                startDate.set(startYear, startMonth, startDay)

                DatePickerDialog(
                    this,
                    { _, endYear, endMonth, endDay ->
                        val endDate = Calendar.getInstance()
                        endDate.set(endYear, endMonth, endDay)

                        saveBooking(room, dateFormat.format(startDate.time), dateFormat.format(endDate.time))
                    },
                    calendar.get(Calendar.YEAR),
                    calendar.get(Calendar.MONTH),
                    calendar.get(Calendar.DAY_OF_MONTH)
                ).show()
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    private fun saveBooking(room: RoomEntity, startDate: String, endDate: String) {
        lifecycleScope.launch {
            val db = DatabaseBuilder.getInstance(this@RoomsActivity)

            val booking = Booking(
                userId = currentUserId, // now uses actual logged-in user
                roomId = room.roomId,
                startDate = startDate,
                endDate = endDate
            )
            db.bookingDao().insert(booking)

            // Mark room as unavailable
            val updatedRoom = room.copy(available = false)
            db.roomDao().insert(updatedRoom)

            runOnUiThread {
                Toast.makeText(this@RoomsActivity, "Room booked successfully!", Toast.LENGTH_SHORT).show()
                loadRooms()
            }
        }
    }
}

