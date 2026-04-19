package com.example.carlist

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.carlist.databinding.ActivityMainBinding  // замените при необходимости

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: CarAdapter
    private val cars = generateMockCars()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Настройка ToolBar (без кнопки назад)
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(false)
        supportActionBar?.title = "Список автомобилей"

        // Настройка RecyclerView
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = CarAdapter(cars) { car ->
            val intent = Intent(this, DetailActivity::class.java).apply {
                putExtra("brand", car.brand)
                putExtra("model", car.model)
                putExtra("year", car.year)
                putExtra("description", car.description)
                putExtra("cost", car.cost)
                putExtra("imageResId", car.imageResId)
            }
            startActivity(intent)
        }
        binding.recyclerView.adapter = adapter
    }

    private fun generateMockCars(): List<Car> {
        return listOf(
            Car("Toyota", "Camry", 2022, "Надёжный седан", 2_500_000, R.drawable.ic_car_placeholder),
            Car("BMW", "X5", 2023, "Премиум внедорожник", 6_800_000, R.drawable.ic_car_placeholder),
            Car("Tesla", "Model 3", 2023, "Электромобиль", 4_500_000, R.drawable.ic_car_placeholder),
            Car("Ford", "Focus", 2021, "Компактный хэтчбек", 1_800_000, R.drawable.ic_car_placeholder),
            Car("Mercedes", "E-Class", 2022, "Бизнес-класс", 5_200_000, R.drawable.ic_car_placeholder)
        )
    }
}