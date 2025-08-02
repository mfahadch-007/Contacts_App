package com.example.contacts_app

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.contacts_app.databinding.CardItemBinding
import com.example.contacts_app.room.Contact

class MyRecyclerViewAdapter(private val contactsList: List<Contact>, private val clickListener: (Contact) -> Unit): RecyclerView.Adapter<MyRecyclerViewAdapter.MyViewHolder>() {

    class MyViewHolder(private val binding: CardItemBinding): RecyclerView.ViewHolder(binding.root){

        fun bind(contact: Contact, clickListener: (Contact) -> Unit){

            binding.nameTextView.text = contact.name
            binding.emailTextView.text = contact.email

            binding.listItemLayout.setOnClickListener{
                clickListener(contact)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {

        val layoutInflater = LayoutInflater.from(parent.context)
        val binding: CardItemBinding = DataBindingUtil.inflate(layoutInflater, R.layout.card_item, parent, false)
        return MyViewHolder(binding)

    }

    override fun getItemCount(): Int {

        return contactsList.size

    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.bind(contactsList[position], clickListener)
    }

}