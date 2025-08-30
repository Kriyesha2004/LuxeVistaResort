package com.example.myhotelappfinal

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.myhotelappfinal.data.entities.RoomEntity

class RoomsAdapter(private val onBookClick: (RoomEntity) -> Unit) :
    RecyclerView.Adapter<RoomsAdapter.RoomViewHolder>() {

    private var rooms: List<RoomEntity> = emptyList()

    fun setRooms(rooms: List<RoomEntity>) {
        this.rooms = rooms
        notifyDataSetChanged()
    }

    class RoomViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvType: TextView = itemView.findViewById(R.id.tvRoomType)
        val tvPrice: TextView = itemView.findViewById(R.id.tvRoomPrice)
        val tvAvailable: TextView = itemView.findViewById(R.id.tvRoomAvailable)
        val btnBook: Button = itemView.findViewById(R.id.btnBookRoom)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RoomViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_room, parent, false)
        return RoomViewHolder(view)
    }

    override fun onBindViewHolder(holder: RoomViewHolder, position: Int) {
        val room = rooms[position]
        holder.tvType.text = "Type: ${room.type}"
        holder.tvPrice.text = "Price: $${room.price}"
        holder.tvAvailable.text = if (room.available) "Available ✅" else "Not Available ❌"

        // Show Book button only if available
        holder.btnBook.visibility = if (room.available) View.VISIBLE else View.GONE

        holder.btnBook.setOnClickListener {
            onBookClick(room)
        }
    }

    override fun getItemCount(): Int = rooms.size
}
