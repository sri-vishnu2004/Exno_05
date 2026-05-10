package com.example.exno_05

import android.graphics.Color
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import android.widget.Button
import kotlin.random.Random

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val pieChartView = findViewById<PieChartView>(R.id.pieChartView)
        val barChartView = findViewById<BarChartView>(R.id.barChartView)
        val btnRandomize = findViewById<Button>(R.id.btnRandomize)

        fun updateChart() {
            // Update Pie Chart
            val pieData = listOf(
                Random.nextFloat() * 100 to Color.RED,
                Random.nextFloat() * 100 to Color.GREEN,
                Random.nextFloat() * 100 to Color.BLUE,
                Random.nextFloat() * 100 to Color.YELLOW
            )
            pieChartView.setData(pieData)

            // Update Bar Chart
            val barData = List(6) { Random.nextFloat() * 100 }
            barChartView.setData(barData)
        }

        updateChart()

        btnRandomize.setOnClickListener {
            updateChart()
        }
    }
}