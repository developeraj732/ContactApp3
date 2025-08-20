package com.example.contactapp3.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.contactapp3.presentation.ContactAppViewModel
import com.example.contactapp3.presentation.screen.AddEditScreenUI
import com.example.contactapp3.presentation.screen.HomeScreenUI

@Composable
fun AppNavigation(modifier: Modifier = Modifier, viewModel: ContactAppViewModel = hiltViewModel()) {
    val navController = rememberNavController()
    val state = viewModel.state.collectAsState()

    
    NavHost(navController = navController, startDestination = HomeScreen) {

        composable<HomeScreen> {
            HomeScreenUI(navController = navController, state = state.value)
        }

        composable<AddEditScreen> {
            
            AddEditScreenUI(navController = navController, viewModel, state = state.value,
                onEvent = {
                    val objectState = ObjectHolder.getState()
                    if (objectState != null) {
                        viewModel.updateContact(objectState)
                        viewModel.resetContacts()
                        ObjectHolder.clearState()
                    } else {
                        viewModel.upsertContact()
                        viewModel.resetContacts()
                    }
                })

        }
        
    }
}