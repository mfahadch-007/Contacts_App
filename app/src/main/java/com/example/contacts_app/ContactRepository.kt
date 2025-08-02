package com.example.contacts_app

import androidx.lifecycle.LiveData
import com.example.contacts_app.room.Contact
import com.example.contacts_app.room.ContactDAO

class ContactRepository(private val contactDAO: ContactDAO) {

    val contacts: LiveData<List<Contact>> = contactDAO.getAllContacts()

    suspend fun insert(contact: Contact){
        contactDAO.insertContact(contact)
    }

    suspend fun update(contact: Contact){
        contactDAO.updateContact(contact)
    }

    suspend fun delete(contact: Contact){
        contactDAO.deleteContact(contact)
    }

    suspend fun deleteAll(){
        contactDAO.deleteAllContacts()
    }

}