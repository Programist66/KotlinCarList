package com.example.carlist

import android.os.Bundle
import android.view.MenuItem
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.carlist.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Настройка ToolBar с кнопкой назад
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Детали автомобиля"

        // Получение данных из Intent
        val brand = intent.getStringExtra("brand") ?: ""
        val model = intent.getStringExtra("model") ?: ""
        val year = intent.getIntExtra("year", 0)
        val description = intent.getStringExtra("description") ?: ""
        val cost = intent.getIntExtra("cost", 0)
        val imageResId = intent.getIntExtra("imageResId", R.drawable.ic_car_placeholder)

        // Заполнение полей
        binding.brandModelText.text = "$brand $model"
        binding.yearText.text = "Год: $year"
        binding.descriptionText.text = description
        binding.costText.text = "Стоимость: $cost ₽"
        binding.carImage.setImageResource(imageResId)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                finish()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}