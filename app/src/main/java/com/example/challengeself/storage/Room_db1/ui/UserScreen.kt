package com.example.challengeself.storage.Room_db1.ui

import android.annotation.SuppressLint
import android.app.Application
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Create
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.challengeself.storage.Room_db1.UserViewModel
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp


@Composable
fun UserScreen(){

    val viewModel: UserViewModel = viewModel()
    val context = LocalContext.current.applicationContext as Application
//    val viewModel: UserViewModel = viewModel (
//        factory = object : ViewModelProvider.Factory{
//            override fun <T : ViewModel> create(modelClass: Class<T>): T {
//                if (modelClass.isAssignableFrom(UserViewModel::class.java)){
//                    return UserViewModel(context) as T
//                 }
//                throw IllegalArgumentException("Unknown ViewModel class")
//            }
//        }
//    )
    var showForm by remember { mutableStateOf(false) }
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }


    val userList by viewModel.readAllData.observeAsState(emptyList())

    Scaffold (
        floatingActionButton = {
            FloatingActionButton(onClick = {
                showForm = true
                Toast.makeText(context,"Open Form", Toast.LENGTH_SHORT).show()

            }) {
                Icon(Icons.Default.Create, contentDescription = "Button")

            }
        }
    ){innerPadding ->
        Column (
            modifier = Modifier
                .fillMaxSize()
                .background(color = MaterialTheme.colorScheme.background)
                .padding(innerPadding),
            verticalArrangement = Arrangement.Top,
        ){
            if (showForm){

                UserForm(
                    firstName = firstName,
                    onFirstNameChange = {firstName = it},
                    lastName = lastName,
                    onLastNameChange = {lastName = it},
                    age = age,
                    onAgeChange = {age = it},
                    onSave = {
                        viewModel.addUser(firstName,lastName,age)
                        showForm=false
                        firstName = ""
                        lastName = ""
                        age = ""
                    },
                    onCancel = {
                        showForm = false
                    },
                    )
            }else{
                LazyColumn (
                    modifier = Modifier
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ){
                    items (userList){user->
                        Card (
                            modifier = Modifier
                                .fillMaxWidth(),
                            shape = RoundedCornerShape(8.dp),
                            elevation = CardDefaults.cardElevation(),

                        ){
                            Row (
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp)
                                    .clickable{
                                        firstName = user.firstName
                                        lastName = user.lastName
                                        age = user.age.toString()
                                        showForm = true
                                    },
//                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically
                            ){
                                Text(
                                    text = "${user.id}",
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.Gray,
//                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.width(30.dp)
                                )
                                Spacer(Modifier.width(8.dp))

                                Text(
                                    text = "${user.firstName} ${user.lastName}",
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.Gray,
//                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.weight(0.01f)
//                                    modifier = Modifier.width(50.dp)

                                )

                                Text(
                                    text = "${user.age}",
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.Gray,
//                                    textAlign = TextAlign.Center
                                )
                                Spacer(Modifier.width(8.dp))
                                Button(
                                    onClick = {
                                        viewModel.deleteUser(user)
                                    },
                                    modifier = Modifier.width(100.dp)

                                ) {
                                    Text("Delete")
                                }


                            }


                        }

//                        Text("ID: ${user.id},${user.firstName} ${user.lastName}, Age: ${user.age}",


                    }

                }
            }
        }
    }
}

@Composable
fun UserForm(
    firstName : String,
    onFirstNameChange: (String) -> Unit,
    lastName : String,
    onLastNameChange: (String) -> Unit,
    age : String,
    onAgeChange: (String) -> Unit,
    onSave: () -> Unit,
    onCancel: () -> Unit
){
    val context = LocalContext.current

    Column (
        modifier = Modifier
            .fillMaxSize()
            .background(color = MaterialTheme.colorScheme.background)
            .padding(16.dp),
    ){

        Text("Enter your information:")

        Spacer(Modifier.height(8.dp))

        TextField(
            value = firstName,
            onValueChange = onFirstNameChange,
            label = { Text("First Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(8.dp))

        TextField(
            value = lastName,
            onValueChange = onLastNameChange,
            label = { Text("Last Name") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))
        TextField(
            value = age,
            onValueChange = onAgeChange,
            label = { Text("Age") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))

        Row (
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ){
            Button(
                onClick = onSave
            ) {
                Text(
                    text = "Save"
                )
            }
            Button(
                onClick = onCancel
            ) {
                Text("Cancel")
//                Toast.makeText(context,"Open Form", Toast.LENGTH_SHORT).show()

            }
        }
    }
}

@Composable
fun textview(){


    Row (
        modifier = Modifier
            .fillMaxWidth()

    ){
        Text(
            text = "ID",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Gray
        )
        Spacer(Modifier.width(35.dp))

        Text(
            text = "First Name",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Gray
        )
        Spacer(Modifier.width(4.dp))
        Text(
            text = "Last Name",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Gray
        )

        Spacer(Modifier.width(12.dp))
        Text(
            text = "AGE",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Gray
        )
    }
}



@SuppressLint("ViewModelConstructorInComposable")
@Preview
@Composable
fun userScreenPreview(){

    textview()
//    UserForm(
//        firstName = "firstName",
//        onFirstNameChange = {},
//        lastName = "lastName",
//        onLastNameChange = {},
//        age = "age",
//        onAgeChange = {},
//        onSave = {},
//        onCancel = {}
//    )
//    GreetingPreview()
}