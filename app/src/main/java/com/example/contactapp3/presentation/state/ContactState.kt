package com.example.contactapp3.presentation.state

import android.media.Image
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import com.example.contactapp3.data.tables.Contact

data class ContactState(
    val contactList: List<Contact> = emptyList(),
    val id: MutableState<Int?> = mutableStateOf(null),
    val name: MutableState<String> = mutableStateOf(""),
    val phoneNumber: MutableState<String> = mutableStateOf(""),
    val email: MutableState<String> = mutableStateOf(""),
    val dob: MutableState<Long?> = mutableStateOf(null),
    val image: MutableState<ByteArray?> = mutableStateOf(null)
)
