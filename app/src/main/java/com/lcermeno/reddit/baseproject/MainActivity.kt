package com.lcermeno.reddit.baseproject

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.ProgressBar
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
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.lcermeno.reddit.baseproject.di.AppLocator
import com.lcermeno.reddit.baseproject.ui.theme.BaseProjectTheme
import com.lcermeno.reddit.baseproject.viewmodel.CharacterAdapter
import com.lcermeno.reddit.baseproject.viewmodel.MainViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    /* private val viewModel: MainViewModel = MainViewModel(
         characterRepository = CharacterRepositoryImpl(
             apiService = ApiClient.apiService
         )
     )*///mejorar
    private val viewModel: MainViewModel by viewModels { AppLocator.mainViewModelFactory }
    private lateinit var characterAdapter: CharacterAdapter
    private lateinit var progressBar: ProgressBar //

    /*  override fun onCreate(savedInstanceState: Bundle?) {
          super.onCreate(savedInstanceState)
          enableEdgeToEdge()
          val dummyAccess = viewModel.hashCode()

          setContent {
              BaseProjectTheme {
                  Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                      Greeting(
                          name = "Android",
                          modifier = Modifier.padding(innerPadding)
                      )
                  }
              }
          }
      }*/


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // 2. Cargar el layout XML (reemplaza enableEdgeToEdge y setContent)
        setContentView(R.layout.activity_main)
        progressBar = findViewById(R.id.progressBarLoading)
        initRecyclerView()
        observeUiState()
    }


    private fun initRecyclerView() {
        val recyclerView =
            findViewById<RecyclerView>(R.id.recyclerViewCharacters) // Accede al RV contenedor

         characterAdapter = CharacterAdapter(onItemClicked = { character ->
            // Lógica de clic
            Toast.makeText(this, "Clic en: ${character.name}", Toast.LENGTH_SHORT).show()
        })

        recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = characterAdapter
        }
    }

    private fun observeUiState() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED){
                viewModel.uiState.collect { uiState ->

                    progressBar.visibility = if (uiState.isLoading) View.VISIBLE else View.GONE

                    if (uiState.characters.isNotEmpty()) {
                        characterAdapter.submitList(uiState.characters)
                    }

                    if (uiState.error != null) {
                        Toast.makeText(this@MainActivity, "Error: ${uiState.error}", Toast.LENGTH_LONG).show()
                        Log.e("MainActivity", "ESTADO: Error -> ${uiState.error}")
                    }



                }
            }

        }

    }

}


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BaseProjectTheme {
        Greeting("Android")
    }
}