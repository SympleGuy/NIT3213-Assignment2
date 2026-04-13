package com.example.assignment2.ui.dashboard

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.assignment2.R
import com.example.assignment2.data.model.DashboardEntity

// Adapter for displaying a list of Dashboard entities in a RecycleView
class DashboardAdapter(private var dataList: List<DashboardEntity>,
                       private val onItemClick: (DashboardEntity) -> Unit) : RecyclerView.Adapter<DashboardAdapter.DashboardViewHolder>() {
    // Creates new views (invoked by the layout manager)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DashboardViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_dashboard, parent, false)
        return DashboardViewHolder(view)
    }

    // Replaces the contents of a view (invoked by the layout manager)
    override fun onBindViewHolder(holder: DashboardViewHolder, position: Int) {
        val entity = dataList[position]
        holder.bind(entity)
    }

    // Returns the size of your dataset (invoked by the layout manager)
    override fun getItemCount(): Int {
        return dataList.size
    }

    // Function to update the list data when API returns
    fun updateData(newList: List<DashboardEntity>) {
        dataList = newList
        notifyDataSetChanged() // Notify the adapter to refresh the UI
    }

    // Inner class providing a reference to the views for each data item
    inner class DashboardViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvEventName: TextView = itemView.findViewById(R.id.tvEventName)
        private val tvLocation: TextView = itemView.findViewById(R.id.tvLocation)
        private val tvYears: TextView = itemView.findViewById(R.id.tvYears)

        fun bind(entity: DashboardEntity) {
            // Bind data to UI elements
            tvEventName.text = entity.event ?: "Unknown Event"
            tvLocation.text = "Location: ${entity.location ?: "Unknown"}"
            tvYears.text = "Year: ${entity.startYear} - ${entity.endYear}"

            // Setup click listener for the entire item to navigate to details
            itemView.setOnClickListener {
                onItemClick(entity)
            }
        }
    }
}