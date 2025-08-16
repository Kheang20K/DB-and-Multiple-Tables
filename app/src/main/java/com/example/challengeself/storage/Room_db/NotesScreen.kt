package com.example.challengeself.storage.Room_db

import android.app.Application
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.TextField
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


@Composable
fun NoteScreen() {

    val context = LocalContext.current.applicationContext as Application
//    val viewModel: NoteViewModel = viewModel(
//        factory = object : ViewModelProvider.Factory{
//            override fun <T : ViewModel> create(modelClass: Class<T>): T {
//                if (modelClass.isAssignableFrom(NoteViewModel::class.java)){
//                    return NoteViewModel(context) as T
//                }
//                throw IllegalArgumentException("Unknown ViewModel class")
//            }
//
//        }
//    )
    val viewModel: NoteViewModel = viewModel(
        factory = object : ViewModelProvider.Factory{
            override fun <T : ViewModel> create(modelClass: Class<T>): T{
                if (modelClass.isAssignableFrom(NoteViewModel::class.java)){
                    return NoteViewModel(context) as T
                }
                throw IllegalArgumentException("Unknown ViewModel class")
            }
        }
    )

    val notes by viewModel.notes.collectAsState()

    var title by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }

    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(19.dp)
            .background(MaterialTheme.colorScheme.background)
    ){
        TextField(
            value = title,
            onValueChange = {title = it},
            label = { Text("Title") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        TextField(
            value = content,
            onValueChange = {content = it},
            label = { Text("Content") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                if (title.isNotBlank() && content.isNotBlank()){
                    viewModel.insertAdd(title,content)
                    title = ""
                    content = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Add Note")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card (
            modifier = Modifier
                .fillMaxWidth(),
            shape = MaterialTheme.shapes.medium

        ){
            Column(
                modifier = Modifier
                    .fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally

            ){
                LazyColumn {
                    items (notes){ note ->
                        NoteItem(
                            note = note,
                            onDelete = {viewModel.delete(note)}
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun NoteItem(note: NoteData,onDelete: ()-> Unit){
    val context = LocalContext.current

    Row (
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onDelete()
                Toast.makeText(context, "You deleted a note", Toast.LENGTH_SHORT).show()
            }
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ){
        Column (modifier = Modifier.weight(1f)){
            Text(text = note.title, style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = note.content, style = MaterialTheme.typography.bodyMedium)
        }
        Button(
            onClick = {
                onDelete()
                Toast.makeText(context,"You deleted a note", Toast.LENGTH_SHORT).show()

            }
        ) {
            Text(text = "Delete")
        }
    }
}
