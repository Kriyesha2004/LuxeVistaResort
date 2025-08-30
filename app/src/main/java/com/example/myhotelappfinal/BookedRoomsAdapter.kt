package com.example.myhotelappfinal

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.myhotelappfinal.data.entities.Booking
import com.example.myhotelappfinal.data.entities.RoomEntity

class BookedRoomsAdapter : RecyclerView.Adapter<BookedRoomsAdapter.BookingViewHolder>() {

    private var rooms: List<RoomEntity> = emptyList()
    private var bookings: List<Booking> = emptyList()

    fun setBookings(rooms: List<RoomEntity>, bookings: List<Booking>) {
        this.rooms = rooms
        this.bookings = bookings
        notifyDataSetChanged()
    }

    class BookingViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvRoomType: TextView = itemView.findViewById(R.id.tvRoomType)
        val tvRoomDates: TextView = itemView.findViewById(R.id.tvRoomDates)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookingViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_booked_room, parent, false)
        return BookingViewHolder(view)
    }

    override fun onBindViewHolder(holder: BookingViewHolder, position: Int) {
        val room = rooms[position]
        val booking = bookings[position]

        holder.tvRoomType.text = "Room: ${room.type}"
        holder.tvRoomDates.text = "From ${booking.startDate} to ${booking.endDate}"
    }

    override fun getItemCount(): Int = rooms.size
}
