package com.example.contactapp3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.contactapp3.presentation.navigation.AppNavigation
import com.example.contactapp3.ui.theme.ContactApp3Theme
import com.example.contactapp3.ui.theme.test2
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ContactApp3Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(modifier = Modifier.padding(innerPadding)) {
                        AppNavigation()
                        Test()
                    }
                }
            }
        }
    }

}

@Composable
fun Test(modifier: Modifier = Modifier) {
    val permission = listOf(
        android.Manifest.permission.CAMERA,
        android.Manifest.permission.CALL_PHONE
    )
    val isGranted = remember {
        mutableStateOf(false)
    }
    val launch = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions(),
        onResult = { result ->
            isGranted.value = result.all { it.value }
        }
    )

    if (isGranted.value) {
        Text(text = "Permission Granted")
    } else {
        Column {
            LaunchedEffect(key1 = true) {
                launch.launch(permission.toTypedArray())
            }
        }
    }

    }





