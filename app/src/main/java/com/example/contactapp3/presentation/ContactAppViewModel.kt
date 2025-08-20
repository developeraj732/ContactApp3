package com.example.contactapp3.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.contactapp3.data.repo.Repo
import com.example.contactapp3.data.tables.Contact
import com.example.contactapp3.presentation.navigation.ObjectHolder
import com.example.contactapp3.presentation.state.ContactState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ContactAppViewModel @Inject constructor(private val repo: Repo): ViewModel() {

    private val contactList =
        repo.getAllContact()
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(), emptyList())

   private val _state = MutableStateFlow(ContactState())

    val state = combine(_state, contactList) {
        state, contactList ->
        state.copy(
            contactList = contactList
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), ContactState())

    fun setFields(contact: Contact) {
        _state.value.name.value = contact.name
        _state.value.phoneNumber.value = contact.phoneNumber
        _state.value.email.value = contact.email
        _state.value.dob.value = contact.dob
        _state.value.image.value = contact.image
    }

    fun resetContacts() {
        _state.value.name.value = ""
        _state.value.phoneNumber.value = ""
        _state.value.email.value = ""
        _state.value.dob.value = null
        _state.value.image.value = null
    }

    fun setName(value: String) {
        _state.value.name.value = value
    }

    fun setPhoneNumber(value: String) {
        _state.value.phoneNumber.value = value
    }

    fun setEmail(value: String) {
        _state.value.email.value = value
    }

    fun setDob(value: Long?) {
        _state.value.dob.value = value
    }

    fun setImage(value: ByteArray?) {
        _state.value.image.value = value
    }



    fun upsertContact() {
        viewModelScope.launch {
            repo.upsertContact(
                Contact(
                    id = state.value.id.value,
                    name = state.value.name.value,
                    phoneNumber = state.value.phoneNumber.value,
                    email = state.value.email.value,
                    dob = state.value.dob.value,
                    image = state.value.image.value

                )
            )
        }
    }

     fun updateContact(contact: Contact) {
        viewModelScope.launch {
            repo.upsertContact(
                contact.copy(
                    name = state.value.name.value,
                    phoneNumber = state.value.phoneNumber.value,
                    email = state.value.email.value,
                    dob = state.value.dob.value,
                    image = state.value.image.value
                )
            )
        }.invokeOnCompletion {
            ObjectHolder.clearState()
        }
    }

    fun deleteContact() {
        val contact = Contact(
            id = state.value.id.value,
            name = state.value.name.value,
            phoneNumber = state.value.phoneNumber.value,
            email = state.value.email.value,
            dob = state.value.dob.value,
            image = state.value.image.value

        )
        viewModelScope.launch {
            repo.deleteContact(contact)

        }
    }


}