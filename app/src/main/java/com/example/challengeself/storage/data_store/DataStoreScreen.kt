package com.example.challengeself.storage.data_store

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DataStoreScreen(viewModel: DataViewModel){
    val name by viewModel.name.collectAsState()

    var input by remember { mutableStateOf("") }

    Column (
        modifier = Modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        OutlinedTextField(
            value = input,
            onValueChange = {input = it},
            label = { Text("Enter Name") },
//            modifier = Modifier.padding(bottom = 16.dp)
        )
        Button(
            onClick = {
                viewModel.saveName(input)
            }
        ) {
            Text(text = "Save Name")
        }
        Button(
            onClick = {
                viewModel.clearName()
            }
        ) {
            Text(text = "Remove Name")
        }

        Text(text = "Save Name: $name")
    }
}