package com.lcermeno.reddit.baseproject

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleCoroutineScope
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.lcermeno.reddit.baseproject.data.Repository.CharacterRepositoryImpl
import com.lcermeno.reddit.baseproject.data.remoto.ApiClient
import com.lcermeno.reddit.baseproject.presentation.CharacterListState
import com.lcermeno.reddit.baseproject.presentation.MainScreen
import com.lcermeno.reddit.baseproject.presentation.MainViewModel
import com.lcermeno.reddit.baseproject.ui.theme.BaseProjectTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

 /*   private val mainViewModel: MainViewModel = MainViewModel(
        characterRepository = CharacterRepositoryImpl(
            characterService= ApiClient.characterService))*/

    private val mainViewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
       // observeUiSate()
        setContent {
            BaseProjectTheme {
               MainScreen()
            }
        }
    }


   /* fun observeUiSate(){
        lifecycleScope.launch{
            repeatOnLifecycle(Lifecycle.State.STARTED){
                mainViewModel.uiState.collectLatest { uiState->
                   when(uiState){
                       is CharacterListState.Loading -> {
                          // progressBar.visibility = View.VISIBLE

                       }
                       is CharacterListState.Success -> {
                          // progressBar.visibility = View.GONE
                          Log.e("Hola",uiState.data.toString())

                       }
                       is CharacterListState.Error -> {
                           //  progressBar.visibility = View.GONE
                           Toast.makeText(this@MainActivity, uiState.message, Toast.LENGTH_SHORT).show()
                       }
                   }
                }
            }
        }
    }*/
}