package com.example.contactapp3.presentation.navigation

import com.example.contactapp3.data.tables.Contact
import com.example.contactapp3.presentation.state.ContactState

object ObjectHolder {
    private var state: Contact? = null

    fun getState(): Contact? {
         return state
    }

    fun setState(contact: Contact) {
        state = contact
    }

    fun clearState() {
        state = null
    }

}