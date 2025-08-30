package com.example.myhotelappfinal

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.myhotelappfinal.data.entities.ServiceEntity
import com.example.myhotelappfinal.data.entities.ServiceReservation

class BookedServicesAdapter :
    RecyclerView.Adapter<BookedServicesAdapter.ServiceViewHolder>() {

    private var services: List<ServiceEntity> = emptyList()
    private var reservations: List<ServiceReservation> = emptyList()

    fun setReservations(services: List<ServiceEntity>, reservations: List<ServiceReservation>) {
        this.services = services
        this.reservations = reservations
        notifyDataSetChanged()
    }

    class ServiceViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvServiceName: TextView = itemView.findViewById(R.id.tvServiceName)
        val tvServiceDate: TextView = itemView.findViewById(R.id.tvServiceDate)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ServiceViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_booked_service, parent, false)
        return ServiceViewHolder(view)
    }

    override fun onBindViewHolder(holder: ServiceViewHolder, position: Int) {
        val service = services[position]
        val reservation = reservations[position]

        holder.tvServiceName.text = "Service: ${service.name}"
        holder.tvServiceDate.text = "On: ${reservation.date}"
    }

    override fun getItemCount(): Int = services.size
}
