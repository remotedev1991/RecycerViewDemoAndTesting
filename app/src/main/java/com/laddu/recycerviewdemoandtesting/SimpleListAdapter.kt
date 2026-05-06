package com.laddu.recycerviewdemoandtesting

import android.view.View
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class SimpleListAdapter(private val list: List<String>) :

    RecyclerView.Adapter<SimpleListAdapter.SimpleViewHolder>() {

    class SimpleViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

    }

    override fun onCreateViewHolder(
        parent: android.view.ViewGroup,
        viewType: Int
    ): SimpleViewHolder {
        return SimpleViewHolder(
            android.view.LayoutInflater.from(parent.context).inflate(
                android.R.layout.simple_list_item_1,
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: SimpleViewHolder, position: Int) {
        val textView = holder.itemView.findViewById<android.widget.TextView>(android.R.id.text1)

        holder.itemView.setOnClickListener {
            holder.itemView.background = ContextCompat.getDrawable(holder.itemView.context, android.R.color.holo_blue_light)
            notifyDataSetChanged()
        }

        if (position == 50) {
            holder.itemView.background = ContextCompat.getDrawable(holder.itemView.context, android.R.color.holo_blue_light)
        } else {
            holder.itemView.background = ContextCompat.getDrawable(holder.itemView.context, android.R.color.transparent)
        }

        textView.text = list[position]
    }

    override fun getItemCount(): Int {
        return list.size
    }
}