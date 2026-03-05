package com.goraqt.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.RecyclerView
import com.goraqt.R
import com.goraqt.models.EquipmentModel

class SelectRacketAdapter(private val items: ArrayList<EquipmentModel>,private val onItemClick: (EquipmentModel) -> Unit ) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {
    override fun getItemViewType(position: Int): Int {
        return if (position == 0) TYPE_FIRST else TYPE_OTHER
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        if (viewType == TYPE_FIRST) {
            val view: View = inflater.inflate(com.goraqt.R.layout.item_brand_racket_firstitem, parent, false)
            return FirstViewHolder(view)
        } else {
            val view: View = inflater.inflate(com.goraqt.R.layout.item_brand_racket, parent, false)
            return OtherViewHolder(view)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = items[position]
        if (holder is FirstViewHolder) {
            holder.imageView.setImageDrawable(item.icon)
            holder.containerMain.setOnClickListener {
                onItemClick(item)
            }
        } else if (holder is OtherViewHolder) {
            holder.imageView.setImageDrawable(item.icon)
            holder.containerMain.setOnClickListener {
                onItemClick(item)
            }

            holder.containerMain.setBackgroundResource(
                if (item.isSelect!!) R.drawable.rounded_background_theme
                else R.drawable.rounded_background_theme_unselect
            )
        }
    }

    override fun getItemCount(): Int {
        return items.size
    }

    internal class FirstViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var imageView: ImageView = itemView.findViewById<ImageView>(R.id.ivIcon)
        var containerMain: ConstraintLayout = itemView.findViewById<ConstraintLayout>(R.id.containerMain)

    }

    internal class OtherViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var imageView: ImageView = itemView.findViewById<ImageView>(R.id.ivIcon)
        var containerMain: ConstraintLayout = itemView.findViewById<ConstraintLayout>(R.id.containerMain)
    }

    companion object {
        private const val TYPE_FIRST = 0
        private const val TYPE_OTHER = 1
    }
}