package com.sampleproject.app.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.sampleproject.app.R
import com.sampleproject.app.models.OrderData

class TableAdapter(private val orderList: List<OrderData>) :
    RecyclerView.Adapter<TableAdapter.TableViewHolder>() {

    inner class TableViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val name = itemView.findViewById<TextView>(R.id.tvName)
        val address = itemView.findViewById<TextView>(R.id.tvAddress)
        val paymentMode = itemView.findViewById<TextView>(R.id.tvPaymentMode)
        val paymentStatus = itemView.findViewById<TextView>(R.id.tvPaymentStatus)
        val orderId = itemView.findViewById<TextView>(R.id.tvOrderId)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TableViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_table_row, parent, false)
        return TableViewHolder(view)
    }

    override fun onBindViewHolder(holder: TableViewHolder, position: Int) {
        val order = orderList[position]
        holder.name.text = order.name
        holder.address.text = order.address
        holder.paymentMode.text = order.paymentMode
        holder.paymentStatus.text = order.paymentStatus
        holder.orderId.text = order.orderId
    }

    override fun getItemCount(): Int = orderList.size
}
