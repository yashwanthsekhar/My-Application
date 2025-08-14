package com.example.myapplication

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recycle_list_view_demo1) // Make sure you have this layout

        // Find RecyclerView in activity_main.xml
        val recyclerView: RecyclerView = findViewById(R.id.recyclerView)

        // Create sample data
        val dataList = ArrayList<AndroidData>()
        dataList.add(AndroidData("Cupcake", "1.5"))
        dataList.add(AndroidData("Donut", "1.6"))
        dataList.add(AndroidData("Eclair", "2.0 – 2.1"))
        dataList.add(AndroidData("Froyo", "2.2 – 2.2.3"))
        dataList.add(AndroidData("Gingerbread", "2.3 – 2.3.7"))

        // Set LayoutManager (vertical list)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Set Adapter
        val adapter = Recycle_AdapterOne(this, dataList)
        recyclerView.adapter = adapter
    }
}
