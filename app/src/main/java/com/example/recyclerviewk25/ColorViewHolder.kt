package com.example.recyclerviewk25

import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class ColorViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    private val tv: TextView = itemView.findViewById(R.id.color)

    init {
        itemView.setOnClickListener {
            Toast.makeText(itemView.context, tv.text, Toast.LENGTH_SHORT).show()
        }
    }

    fun bindTo(color: Int) {
        tv.setBackgroundColor(color)
        tv.text = itemView.context.getString(R.string.template, color)
    }
}