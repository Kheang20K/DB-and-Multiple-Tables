package com.example.challengeself.storage.share_perfs

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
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
import androidx.compose.ui.unit.sp


@Composable
fun CounterApp(context: Context){

    val sharedPerf = context.getSharedPreferences("myCounterPref", Context.MODE_PRIVATE)
    val editor = sharedPerf.edit()

    var counter by remember { mutableStateOf(0) }

    Column (
        modifier = Modifier
            .fillMaxSize()
            .background(if (counter % 2 == 0) Color.DarkGray else Color.Red),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Text(
            "Counter: $counter",
            color = Color.White,
            fontSize = 40.sp
        )
        Spacer(modifier = Modifier.height(16.dp))

        Row {

            Button(
                onClick = {
                    if (counter >0){
                        counter--
                        editor.putInt("counter", counter)
                        editor.apply()
                    }

                }
            ){
                Text("-")
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = {
                    counter++
                    editor.putInt("counter", counter)
                    editor.apply()
                }
            ){
                Text("+")
            }

        }
        Button(
            onClick = {
                counter = 0
                editor.putInt("counter", counter)
                editor.apply()
            }
        ) {
            Text(
                text = "Reset Counter"
            )
        }

    }
}


@Composable
@Preview
fun CounterAppPreview(){
    val context = LocalContext.current
    CounterApp(context = context)
}