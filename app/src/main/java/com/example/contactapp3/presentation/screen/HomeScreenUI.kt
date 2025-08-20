package com.example.contactapp3.presentation.screen

import android.content.Intent
import android.graphics.BitmapFactory
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalViewConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.contactapp3.R
import com.example.contactapp3.data.tables.Contact
import com.example.contactapp3.presentation.ContactAppViewModel
import com.example.contactapp3.presentation.navigation.AddEditScreen
import com.example.contactapp3.presentation.navigation.ObjectHolder
import com.example.contactapp3.presentation.state.ContactState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collectLatest

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HomeScreenUI(
    navController: NavController,
    viewModel: ContactAppViewModel = hiltViewModel(),
    state: ContactState
) {

//    val state = viewModel.state.collectAsState()
    val context = LocalContext.current
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = {
                println(viewModel.state.value)
                navController.navigate(AddEditScreen) }) {
                Icon(imageVector = Icons.Default.Add, contentDescription = "Add")
            }
        }
    ){
        if (state.contactList.isEmpty()) {
            Text(text = "No Contact Found", modifier = Modifier
                .padding(top = 250.dp)
                .padding(horizontal = 150.dp),
                fontWeight = FontWeight.ExtraBold, color = Color.Blue)
        }
        LazyColumn(modifier = Modifier
            .fillMaxSize()
            .padding(it)) {
            items(state.contactList) {
                Card(
//                    onClick = { /*TODO*/ },
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight()
                        .padding(horizontal = 10.dp)
                        .combinedClickable(
                            onClick = {
                                println(it)
                            },
                            onDoubleClick = {
                                ObjectHolder.setState(it)
                                navController.navigate(AddEditScreen)
                            },
                            onLongClick = {
                                val callIntent = Intent(Intent.ACTION_CALL)
                                callIntent.setData(Uri.parse("tel:${it.phoneNumber}"))
                                context.startActivity(callIntent)
                            }
                        )
                ) {
                    Row(modifier = Modifier
                        .fillMaxSize()
                        .padding(10.dp)){
                        Row(modifier = Modifier.fillMaxWidth()) {
                            if (it.image == null) {
                                Image(
                                    painter = painterResource(id = R.drawable.ic_launcher_foreground),
                                    contentDescription = null,
                                    modifier = Modifier.size(40.dp)
                                )
                            } else {
                                Image(
                                    bitmap = BitmapFactory.decodeByteArray(
                                        it.image,
                                        0, it.image.size
                                    ).asImageBitmap(),
                                    contentDescription = null,
                                    modifier = Modifier.size(40.dp)
                                )}
                            Column {
                                Text(text = it.name)
                                Text(text = it.phoneNumber)
                                Text(text = it.email)
                            }
                            Icon(
                                imageVector = Icons.Rounded.Delete,
                                contentDescription = null,
                                modifier = Modifier.clickable {
                                    viewModel.state.value.id.value = it.id
                                    viewModel.state.value.name.value = it.name
                                    viewModel.state.value.phoneNumber.value = it.phoneNumber
                                    viewModel.state.value.email.value = it.email
                                    viewModel.state.value.dob.value = it.dob
                                    viewModel.state.value.image.value = it.image
                                    viewModel.deleteContact()
                                })
                             CustomButton(
                                 onClick = {
                                 Toast.makeText(context,"Clicked",Toast.LENGTH_SHORT).show()
                             },
                                 onLongClick = {
                                     Toast.makeText(context,"Long Clicked",Toast.LENGTH_SHORT).show()
                                 },
                                 onDoubleClick = {
                                     Toast.makeText(context,"Double Clicked",Toast.LENGTH_SHORT).show()

                                 }

                                 ) {
                                 Text(text = "Click Me")
                             }
                        }

                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
            }
        }
    }

}
@Composable
fun CustomButton(
    onClick: () -> Unit,
    onLongClick: () -> Unit = {},
    onDoubleClick: () -> Unit = {},
    content: @Composable RowScope.() -> Unit
) {
    val viewConfiguration = LocalViewConfiguration.current
    val interactionSource = remember { MutableInteractionSource() }
    val buttonClicked = remember { mutableStateListOf<Int>() }
    var doubleClicked by remember { mutableStateOf(false) }
    var longClicked by remember { mutableStateOf(false) }
    LaunchedEffect(buttonClicked.size) {
        if (buttonClicked.size < 2) {
            delay(viewConfiguration.doubleTapTimeoutMillis)
            buttonClicked.clear()
            return@LaunchedEffect
        } else {
            doubleClicked = true
        }
        buttonClicked.clear()
    }

    LaunchedEffect(interactionSource) {
        interactionSource.interactions.collectLatest { interaction ->
            when (interaction) {
                is PressInteraction.Press -> {
                    buttonClicked.add(1)
                    longClicked = false
                    delay(viewConfiguration.longPressTimeoutMillis)
                    longClicked = true
                    onLongClick()
                }

                is PressInteraction.Release -> {
                    delay(viewConfiguration.doubleTapTimeoutMillis)
                    if (longClicked.not() and doubleClicked.not()) {
                        onClick()
                    }
                    else if (doubleClicked) {
                        onDoubleClick()
                        doubleClicked = false
                    }
                }
            }
        }
    }
    OutlinedButton(
        interactionSource = interactionSource,
        onClick = {}
    ) {
        content()
    }
}