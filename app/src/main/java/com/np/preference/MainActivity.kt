package com.np.preference

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.np.preference.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() , View.OnClickListener {

    lateinit var btnAdd : Button
    lateinit var btnRemove : Button
    lateinit var inputName : EditText
    lateinit var inputDate : EditText
    lateinit var productName : TextView
    lateinit var productDate : TextView

    private lateinit var binding : ActivityMainBinding
    private lateinit var recyclerViewAdapter: RecyclerViewAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        btnAdd = findViewById<Button>(R.id.btn_add)
        btnRemove = findViewById<Button>(R.id.btn_remove)
        inputName = findViewById<EditText>(R.id.add_name)
        inputDate = findViewById<EditText>(R.id.add_date)
        productName = findViewById<TextView>(R.id.product_name)
        productDate = findViewById<TextView>(R.id.product_date)

        btnAdd.setOnClickListener (this)

        supportActionBar?.hide() // cache la barre tout en haut

        val data = mutableListOf("Nom beaucoup trop long","Item2","Item3","Item4","Item5","Item6","Item7","Item8")

        recyclerViewAdapter=RecyclerViewAdapter(data)
        binding.recyclerView.layoutManager= LinearLayoutManager(this)
        binding.recyclerView.adapter=recyclerViewAdapter
    }

    override fun onClick(v: View?) {
        var name = inputName.text.toString()
        var date = inputDate.text.toString()
        productName.text = name
        productDate.text = date
    }
}