package com.goraqt.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.goraqt.R
import com.goraqt.models.EquipmentModel

class EquipmentAdapter(private var fullList: ArrayList<EquipmentModel>) : RecyclerView.Adapter<EquipmentAdapter.ViewHolder>() {

    private var filteredList: MutableList<EquipmentModel> = fullList.toMutableList()

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val textView: TextView = itemView.findViewById(R.id.tvQuestion)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_questions, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.textView.text = filteredList[position].name
    }

    override fun getItemCount(): Int = filteredList.size

    // Function to filter list based on search query
    fun filter(query: String) {
        filteredList = if (query.isEmpty()) {
            fullList.toMutableList()
        } else {
            fullList.filter { it.name!!.contains(query, ignoreCase = true) }.toMutableList()
        }
        notifyDataSetChanged()
    }
}