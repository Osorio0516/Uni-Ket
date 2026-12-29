package com.example.uniket_app

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class adapterClass (private val dataList: ArrayList<dataClass>): RecyclerView.Adapter<adapterClass.ViewHolderClass>() {
        class ViewHolderClass(itemView: View): RecyclerView.ViewHolder(itemView){
            val rvticketNum = itemView.findViewById<TextView>(R.id.ticketNumberQueue)
            val rvticketType = itemView.findViewById<TextView>(R.id.ticketTypeQueue)
            val rvName = itemView.findViewById<TextView>(R.id.ticketNameQueue)
            val rvId = itemView.findViewById<TextView>(R.id.idQueue)
            val rvTimeAndDate = itemView.findViewById<TextView>(R.id.ticketTimeAndDate)
        }

        override fun getItemCount(): Int {
        return dataList.size
        }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolderClass {
        val itemView= LayoutInflater.from(parent.context).inflate(R.layout.item_layouts,parent,false)
        return ViewHolderClass(itemView)
    }

    override fun onBindViewHolder(holder: ViewHolderClass, position: Int) {
        val currentItem=dataList[position]
        holder.rvticketNum.text = currentItem.ticketId
        holder.rvticketType.text = currentItem.ticketType
        holder.rvName.text = currentItem.userName
        holder.rvId.text = currentItem.userID
        holder.rvTimeAndDate.text = currentItem.timeAndDate
    }
}