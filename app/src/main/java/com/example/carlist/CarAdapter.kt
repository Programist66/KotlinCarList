package com.example.carlist

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CarAdapter(
    private val cars: List<Car>,
    private val onItemClick: (Car) -> Unit
) : RecyclerView.Adapter<CarAdapter.CarViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CarViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_car, parent, false)
        return CarViewHolder(view)
    }

    override fun onBindViewHolder(holder: CarViewHolder, position: Int) {
        val car = cars[position]
        holder.bind(car)
        holder.itemView.setOnClickListener { onItemClick(car) }
    }

    override fun getItemCount(): Int = cars.size

    inner class CarViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val brandModelText: TextView = itemView.findViewById(R.id.brandModelText)
        private val yearText: TextView = itemView.findViewById(R.id.yearText)
        private val costText: TextView = itemView.findViewById(R.id.costText)
        private val carImage: ImageView = itemView.findViewById(R.id.carImage)

        fun bind(car: Car) {
            brandModelText.text = "${car.brand} ${car.model}"
            yearText.text = car.year.toString()
            costText.text = "${car.cost} ₽"
            carImage.setImageResource(car.imageResId)
        }
    }
}