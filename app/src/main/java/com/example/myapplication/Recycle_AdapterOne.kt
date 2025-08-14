package com.example.myapplication

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import com.google.android.gms.ads.mediation.Adapter

class Recycle_AdapterOne(private val context: Context,private val arrayList: ArrayList<AndroidData>) :
    RecyclerView.Adapter<Recycle_AdapterOne.MyHolder>() {
    class MyHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val versionName: TextView = itemView.findViewById(R.id.version_name)
        val versionNumber: TextView = itemView.findViewById(R.id.versionNumber)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyHolder {
        val view =
            LayoutInflater.from(context).inflate(R.layout.custom_recycler_frst, parent, false)
        return MyHolder(view)
    }

    override fun onBindViewHolder(holder: MyHolder, position: Int) {
        val item = arrayList[position]
        holder.versionName.text = item.versionName
        holder.versionNumber.text = item.versionNumber
    }

    override fun getItemCount(): Int {
        return arrayList.size
    }

}
