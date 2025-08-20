package com.example.contactapp3.ui.theme

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.rememberMultiplePermissionsState

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun test2(modifier: Modifier = Modifier) {
    val permission = rememberMultiplePermissionsState(
        permissions = listOf(
            android.Manifest.permission.CAMERA,
            android.Manifest.permission.CALL_PHONE
        )
    )

    Column {
        if (permission.allPermissionsGranted) {
            Text(text = "Permission Granted")
        } else {
            Button(onClick = {
                permission.launchMultiplePermissionRequest()
            }) {
                Text(text = "Request Permission")
            }
        }
    }
}