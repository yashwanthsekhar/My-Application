package com.example.myapplication

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ListView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

// Data class
data class MyData(var slno: Int, var name: String, var mlno: String)

// Custom Adapter
class MyBaseAdapter(
    private val context: Context,
    private val arrayList: ArrayList<MyData>
) : BaseAdapter() {

    private lateinit var serialNumber: TextView
    private lateinit var nameText: TextView
    private lateinit var mobileNumber: TextView

    override fun getCount(): Int {
        return arrayList.size
    }

    override fun getItem(position: Int): Any {
        return arrayList[position]
    }

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = LayoutInflater.from(context).inflate(R.layout.baselist, parent, false)

        serialNumber = view.findViewById(R.id.serialNumber)
        nameText = view.findViewById(R.id.Name)
        mobileNumber = view.findViewById(R.id.mobileNumber)

        serialNumber.text = arrayList[position].slno.toString()
        nameText.text = arrayList[position].name
        mobileNumber.text = arrayList[position].mlno

        return view
    }
}

// Activity
class BaseClassAdapter : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_custom_list_view_demo2) // your main layout with ListView

        val listView: ListView = findViewById(R.id.listView)
        val arrayList: ArrayList<MyData> = ArrayList()

        title = "List view using BaseAdapter"

        arrayList.add(MyData(1, "Sekhar", "91776507**"))
        arrayList.add(MyData(2, "Yash", "132523451**"))
        arrayList.add(MyData(3, "Kumar", "3452131**"))
        arrayList.add(MyData(4, "Reddy", "142345345**"))

        val adapter = MyBaseAdapter(this, arrayList)
        listView.adapter = adapter
    }
}
