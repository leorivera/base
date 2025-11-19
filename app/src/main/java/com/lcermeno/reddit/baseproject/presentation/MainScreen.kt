package com.lcermeno.reddit.baseproject.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme

import org.jetbrains.annotations.Async
import com.lcermeno.reddit.baseproject.domain.Character
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment


@Composable
fun MainScreen(mainViewModel: MainViewModel = hiltViewModel()) {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

        val uiState = mainViewModel.uiState.collectAsState()
        val state = uiState.value

        Box(modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)) {

            when (state) {
                is CharacterListState.Loading -> {
                    // progressBar.visibility = View.VISIBLE
                    Loading()

                }

                is CharacterListState.Success -> {
                    // progressBar.visibility = View.GONE
                    //   Log.e("Hola", state.data.toString())
                    LazyColumn(modifier = Modifier.fillMaxSize()) {
                        items(state.data) { character ->
                            CharacterItem(character)
                        }

                    }
                }

                is CharacterListState.Error -> {
                    //  progressBar.visibility = View.GONE
                    Error(state.message)
                }
            }
        }
    }

}


@Composable
fun Loading() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

@Composable
fun CharacterItem(character: Character) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {

        AsyncImage(
            model = character.image,
            contentDescription = character.name,
            modifier = Modifier.size(100.dp)
        )

        Spacer(modifier = Modifier.width(8.dp))

        Text(text = character.name)
    }
}

@Composable
fun Error(error: String) {
    Text(
        text = error,
    )
}
