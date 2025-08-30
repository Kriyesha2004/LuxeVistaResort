package com.example.myhotelappfinal

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.myhotelappfinal.data.entities.ServiceEntity

class ServicesAdapter(private val onReserveClick: (ServiceEntity) -> Unit) :
    RecyclerView.Adapter<ServicesAdapter.ServiceViewHolder>() {

    private var services: List<ServiceEntity> = emptyList()

    fun setServices(services: List<ServiceEntity>) {
        this.services = services
        notifyDataSetChanged()
    }

    class ServiceViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvName: TextView = itemView.findViewById(R.id.tvServiceName)
        val tvPrice: TextView = itemView.findViewById(R.id.tvServicePrice)
        val btnReserve: Button = itemView.findViewById(R.id.btnReserveService)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ServiceViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_service, parent, false)
        return ServiceViewHolder(view)
    }

    override fun onBindViewHolder(holder: ServiceViewHolder, position: Int) {
        val service = services[position]
        holder.tvName.text = service.name
        holder.tvPrice.text = "Price: $${service.price}"
        holder.btnReserve.setOnClickListener { onReserveClick(service) }
    }

    override fun getItemCount(): Int = services.size
}
