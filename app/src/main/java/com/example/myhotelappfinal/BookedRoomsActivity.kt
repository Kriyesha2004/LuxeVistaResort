package com.example.myhotelappfinal

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.myhotelappfinal.data.DatabaseBuilder
import com.example.myhotelappfinal.data.entities.Booking
import com.example.myhotelappfinal.data.entities.RoomEntity
import com.example.myhotelappfinal.data.dao.BookingDao
import kotlinx.coroutines.launch

class BookedRoomsActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: BookedRoomsAdapter
    private var userId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_booked_rooms)

        recyclerView = findViewById(R.id.recyclerViewBookedRooms)
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = BookedRoomsAdapter()
        recyclerView.adapter = adapter

        userId = intent.getIntExtra("USER_ID", -1)

        if (userId != -1) {
            loadBookings()
        } else {
            Toast.makeText(this, "User not found", Toast.LENGTH_SHORT).show()
        }
    }

    private fun loadBookings() {
        lifecycleScope.launch {
            val db = DatabaseBuilder.getInstance(this@BookedRoomsActivity)
            val bookings: List<Booking> = db.bookingDao().getBookingsForUser(userId)

            if (bookings.isNotEmpty()) {
                // Get room info for each booking
                val rooms = bookings.map { booking ->
                    db.roomDao().getRoomById(booking.roomId)
                }.filterNotNull()

                adapter.setBookings(rooms, bookings)
            } else {
                Toast.makeText(this@BookedRoomsActivity, "No booked rooms", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
