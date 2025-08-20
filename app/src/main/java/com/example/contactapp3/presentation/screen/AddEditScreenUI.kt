package com.example.contactapp3.presentation.screen

import android.annotation.SuppressLint
import android.graphics.BitmapFactory
import android.util.Patterns
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.contactapp3.R
import com.example.contactapp3.presentation.ContactAppViewModel
import com.example.contactapp3.presentation.navigation.ObjectHolder
import com.example.contactapp3.presentation.state.ContactState

@SuppressLint("StateFlowValueCalledInComposition")
@Composable
fun AddEditScreenUI(
    navController: NavController,
    viewModel: ContactAppViewModel = hiltViewModel(),
    state: ContactState,
    onEvent: () -> Unit
) {

    val context = LocalContext.current
    val imageValue = state.image.value
    val nameValue = state.name.value
    val phoneNumberValue = state.phoneNumber.value
    val emailValue = state.email.value


    LaunchedEffect(key1 = true) {
        val objectState = ObjectHolder.getState()
        if (objectState != null) {
            viewModel.setFields(objectState)
        }
    }

    DisposableEffect(key1 = true) {
        onDispose {
            val objectState = ObjectHolder.getState()
            if (objectState != null) {
                viewModel.resetContacts()
                ObjectHolder.clearState()
            } else {
                viewModel.resetContacts()
            }
        }
    }

//    val state = viewModel.state.collectAsState()
    val launcher =
        rememberLauncherForActivityResult(contract = ActivityResultContracts.GetContent()) {
            if (it != null) {
                val inputStream = context.contentResolver.openInputStream(it)
                val byte = inputStream?.readBytes()
                viewModel.setImage(byte)
            }
        }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxSize()
    )
    {
        if (imageValue == null) {
            Image(
                painter = painterResource(id = R.drawable.ic_launcher_foreground),
                contentDescription = null,
                modifier = Modifier.clickable {
                    launcher.launch("image/*")
                }
            )
        } else {
            Image(
                bitmap = BitmapFactory.decodeByteArray(
                    imageValue,
                    0, imageValue.size
                ).asImageBitmap(),
                contentDescription = null,
                modifier = Modifier
                    .clickable {
                        launcher.launch("image/*")
                    }
                    .size(200.dp)
            )
        }

            Spacer(modifier = Modifier.height(20.dp))
            OutlinedTextField(value = nameValue, onValueChange = {
                viewModel.setName(it)
            },
                shape = RoundedCornerShape(20.dp),
                singleLine = true,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Magenta,
                    unfocusedContainerColor = Color.LightGray
                ),
                placeholder = {
                    Text(text = "Name")
                }, label = { Text(text = "Name") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
            )
            Spacer(modifier = Modifier.height(30.dp))
            OutlinedTextField(value = phoneNumberValue, onValueChange = {
                viewModel.setPhoneNumber(it)
            },
                shape = RoundedCornerShape(20.dp),
                singleLine = true,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Magenta,
                    unfocusedContainerColor = Color.LightGray
                ),
                placeholder = {
                    Text(text = "Phone Number")
                }, label = { Text(text = "Phone Number") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
            )
            Spacer(modifier = Modifier.height(30.dp))
            OutlinedTextField(value = emailValue, onValueChange = {
                viewModel.setEmail(it)
            },
                shape = RoundedCornerShape(20.dp),
                singleLine = true,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Magenta,
                    unfocusedContainerColor = Color.LightGray
                ),
                placeholder = {
                    Text(text = "Email")
                }, label = { Text(text = "Email") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
            )
            Spacer(modifier = Modifier.height(30.dp))
            Button(
                onClick = {
                    if (nameValue.isEmpty()) {
                        Toast.makeText(context, "Please Enter Name", Toast.LENGTH_SHORT).show()
                    } else if (phoneNumberValue.isEmpty()) {
                        Toast.makeText(context, "Please Enter Phone Number", Toast.LENGTH_SHORT)
                            .show()
//                    }
//                    else if (state.value.phoneNumber.value.length != 10) {
//                        Toast.makeText(
//                            context,
//                            "Please Enter Valid Phone Number",
//                            Toast.LENGTH_SHORT
//                        )
//                            .show()
                    } else if (emailValue.isEmpty()) {
                        Toast.makeText(context, "Please Enter Email", Toast.LENGTH_SHORT).show()

                    } else if (!Patterns.EMAIL_ADDRESS.matcher(emailValue).matches()) {
                        Toast.makeText(context, "Please Enter Valid Email", Toast.LENGTH_SHORT)
                            .show()
                    } else {
                        onEvent.invoke()
                        navController.navigateUp()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Cyan,
                    contentColor = Color.Blue
                ), elevation = ButtonDefaults.elevatedButtonElevation(
                    defaultElevation = 10.dp, pressedElevation = 30.dp
                )
            ) {
                Text(text = "Save Contact")
            }
        }
    }
