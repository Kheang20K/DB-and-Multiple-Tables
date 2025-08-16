package com.example.challengeself

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.lifecycleScope
import com.example.challengeself.philipp_storage.AllData
import com.example.challengeself.storage.MyScreen
import com.example.challengeself.storage.Room_db.NoteDataBase
import com.example.challengeself.storage.Room_db.NoteScreen
import com.example.challengeself.storage.Room_db.NoteViewModel
import com.example.challengeself.storage.Room_db1.ui.UserScreen
import com.example.challengeself.storage.data_store.CounterDataStore
import com.example.challengeself.storage.data_store.CounterScreen
import com.example.challengeself.storage.data_store.CounterViewModel
import com.example.challengeself.storage.data_store.DataStoreManager
import com.example.challengeself.storage.data_store.DataStoreScreen
import com.example.challengeself.storage.data_store.DataViewModel
import com.example.challengeself.storage.share_perfs.CounterApp
import com.example.challengeself.ui.theme.ChallengeSelfTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        //                Data Store
        val dataStore = DataStoreManager(this)
        val viewModel = DataViewModel(dataStore)
        //                Data Store Counter
        val dataStoreCounter = CounterDataStore(this)
        val viewModels = CounterViewModel(dataStoreCounter)

        setContent {
            ChallengeSelfTheme {
//                Share pref
//                MyScreen(context = this)
//                CounterApp(context = this)

//                Data Store
//                DataStoreScreen( viewModel)

                //                Data Store
//                CounterScreen(viewModels)

//                DB room
//                NoteScreen()
//                UserScreen()

//                Mulitble
                AllData()


            }
        }
    }
}


