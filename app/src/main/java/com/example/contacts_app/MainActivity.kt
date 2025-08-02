package com.example.contacts_app

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.contacts_app.databinding.ActivityMainBinding
import com.example.contacts_app.room.Contact
import com.example.contacts_app.room.ContactDAO
import com.example.contacts_app.room.ContactDatabase

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var contactViewModel: ContactViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Initializing the Binding
        binding = DataBindingUtil.setContentView(this@MainActivity, R.layout.activity_main)

        // Initializing the Room Database
        val dao: ContactDAO = ContactDatabase.getInstance(this@MainActivity).contactDAO
        val repository: ContactRepository = ContactRepository(dao)
        val factory: ViewModelFactory = ViewModelFactory(repository)

        // Initializing the ViewModel
        contactViewModel = ViewModelProvider(this@MainActivity, factory).get(ContactViewModel::class.java)

        binding.contactViewModel = contactViewModel
        binding.lifecycleOwner = this@MainActivity


        initRecyclerView()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun initRecyclerView() {
        binding.recyclerView.layoutManager = LinearLayoutManager(this@MainActivity)
        displayUsersList()
    }

    private fun displayUsersList() {

        contactViewModel.contacts.observe(this@MainActivity, Observer {
            binding.recyclerView.adapter = MyRecyclerViewAdapter(it, {selectedItem: Contact -> listItemClicked(selectedItem)})
        })
    }

    private fun listItemClicked(selectedItem: Contact){
        Toast.makeText(this@MainActivity, "Selected name is " + selectedItem.name, Toast.LENGTH_LONG).show()

        contactViewModel.initUpdateAndDelete(selectedItem)
    }
}