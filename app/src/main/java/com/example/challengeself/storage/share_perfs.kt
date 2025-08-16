package com.example.challengeself.storage

import android.annotation.SuppressLint
import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


@SuppressLint("UseKtx")
@Composable
fun MyScreen(context: Context){

    var name by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    var numberPhone by remember { mutableStateOf("") }
    var resultPhone by remember { mutableStateOf("") }



    val sharedPerf = context.getSharedPreferences("myPref", Context.MODE_PRIVATE)

    var isDarkMode by remember { mutableStateOf(sharedPerf.getBoolean("dark_mode",false)) }

//background color based on dark mode
    val backgroundColor  = if (isDarkMode) androidx.compose.ui.graphics.Color.DarkGray else androidx.compose.ui.graphics.Color.White


    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = backgroundColor)
            .padding(16.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // --- Dark Mode Toggle ---
        Text(
            text = if (isDarkMode) "Dark Mode is ON" else "Dark Mode is OFF",
            style = MaterialTheme.typography.headlineSmall,
            color = if (isDarkMode) MaterialTheme.colorScheme.background else MaterialTheme.colorScheme.onBackground


        )
        Spacer(modifier = Modifier.height(16.dp))

        Switch(
            checked = isDarkMode,
            onCheckedChange = { checked ->
                isDarkMode = checked
                sharedPerf.edit().putBoolean("dark_mode", checked).apply()
            }
        )
        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
            sharedPerf.edit().remove("dark_mode").apply()
            isDarkMode = false
        }) {
            Text("Remove Dark Mode Setting")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = {
            sharedPerf.edit().clear().apply()
            isDarkMode = false
            result = ""
        }) {
            Text("Clear All Preferences")
        }


        Spacer(modifier = Modifier.height(32.dp))

        // --- Username Save / Load ---
        TextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Enter your name") }
        )

        TextField(
            value = numberPhone,
            onValueChange = {numberPhone = it},
            label = { Text("Enter your phone number") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            sharedPerf.edit().putString("userName", name).apply()
            sharedPerf.edit().putString("numberPhone", numberPhone).apply()
        }) {
            Text("Save")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = {
            result = sharedPerf.getString("userName", "No name saved") ?: ""
            resultPhone = sharedPerf.getString("numberPhone", "No number saved") ?: ""
//            result = "Name: $name"

//            result = sharedPerf.getString("userName", "No name saved") ?: ""
//            numberPhone = sharedPerf.getString("numberPhone", "No number saved") ?: ""
//            result = "Name: $name"

        }) {
            Text("Load")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = {
            sharedPerf.edit().remove("userName").apply()
            sharedPerf.edit().remove("numberPhone").apply()
            result = ""
            resultPhone = ""
        }) {
            Text("Remove")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Result: $result",
            color = if (isDarkMode) MaterialTheme.colorScheme.background else MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = "Number Phone: $resultPhone",
            color = if (isDarkMode) MaterialTheme.colorScheme.background else MaterialTheme.colorScheme.onBackground
        )
    }
}



@Preview
@Composable
fun MyScreenPreview(){
    val context = LocalContext.current
    MyScreen(context = context)
//    Greeting( context = context)
}