package com.example.contacts_app

import androidx.databinding.Bindable
import androidx.databinding.Observable
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.contacts_app.room.Contact
import kotlinx.coroutines.launch

class ContactViewModel(private val repository: ContactRepository) : ViewModel() {

    val contacts: LiveData<List<Contact>> = repository.contacts
    private var isUpdateOrDelete: Boolean = false
    private lateinit var contactToUpdateOrDelete: Contact


    val inputName: MutableLiveData<String?> = MutableLiveData()
    val inputEmail: MutableLiveData<String?> = MutableLiveData()

    val saveOrUpdateButtonText: MutableLiveData<String> = MutableLiveData()
    val clearAllOrDeleteButtonText: MutableLiveData<String> = MutableLiveData()

    init {
        saveOrUpdateButtonText.value = "Save"
        clearAllOrDeleteButtonText.value = "Clear All"
    }

    fun insert(contact: Contact) {

        viewModelScope.launch {
            repository.insert(contact)
        }

    }

    fun update(contact: Contact) {

        viewModelScope.launch {
            repository.update(contact)

            // Resetting the buttons and fields
            inputName.value = null
            inputEmail.value = null

            isUpdateOrDelete = false

            saveOrUpdateButtonText.value = "Save"
            clearAllOrDeleteButtonText.value = "Clear All"
        }
    }

    fun delete(contact: Contact) {
        viewModelScope.launch {
            repository.delete(contact)

            // Resetting the buttons and the fields
            inputName.value = null
            inputEmail.value = null

            isUpdateOrDelete = false

            saveOrUpdateButtonText.value = "Save"
            clearAllOrDeleteButtonText.value = "Clear All"
        }
    }

    fun clearAll() {
        viewModelScope.launch {
            repository.deleteAll()
        }
    }



    fun saveOrUpdate() {

        if (isUpdateOrDelete) {

            contactToUpdateOrDelete.name = inputName.value!!
            contactToUpdateOrDelete.email = inputEmail.value!!

            update(contactToUpdateOrDelete)
        } else {

            val name = inputName.value!!
            val email = inputEmail.value!!

            insert(Contact(0, name, email))

            // Resetting the name and email

            inputName.value = null
            inputEmail.value = null

        }
    }

    fun clearAllOrDelete() {

        if (isUpdateOrDelete) {
            delete(contactToUpdateOrDelete)
        } else {
            clearAll()
        }
    }

    fun initUpdateAndDelete(contact: Contact) {

        inputName.value = contact.name
        inputEmail.value = contact.email

        isUpdateOrDelete = true
        contactToUpdateOrDelete = contact

        saveOrUpdateButtonText.value = "Update"
        clearAllOrDeleteButtonText.value = "Delete"

    }

}