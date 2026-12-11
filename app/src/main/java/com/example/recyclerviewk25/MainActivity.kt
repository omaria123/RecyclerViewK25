package com.example.recyclerviewk25 // ОСТАВЬТЕ ВАШ package

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val colorsList = generatePalette(count = 24)

        val rv = findViewById<RecyclerView>(R.id.rview)
        val colorAdapter = ColorAdapter(LayoutInflater.from(this))
        colorAdapter.submitList(colorsList)

        rv.layoutManager = LinearLayoutManager(this)
        rv.addItemDecoration(DividerItemDecoration(this, DividerItemDecoration.VERTICAL))
        rv.adapter = colorAdapter
    }

    private fun generatePalette(count: Int): List<Int> {
        val colors = mutableListOf<Int>()
        for (i in 0 until count) {
            val hue = (360f / count) * i
            val color = Color.HSVToColor(floatArrayOf(hue, 0.7f, 0.95f))
            colors.add(color)
        }
        return colors
    }
}