package com.lcermeno.reddit.baseproject.presentation

import android.transition.CircularPropagation
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.lcermeno.reddit.baseproject.domain.Character
import com.lcermeno.reddit.baseproject.domain.CharacterListState
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.Alignment
import com.lcermeno.reddit.baseproject.navigation.AppNavDisplay
import com.lcermeno.reddit.baseproject.routes.Route


@Composable
fun MainScreen(mainViewModel: MainViewModel = hiltViewModel(),onCharacterClick: (Character) -> Unit) {

    val uiState = mainViewModel.uiState.collectAsState()
    val state = uiState.value

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (state) {
                is CharacterListState.Loading -> {
                    Loading()
                }

                is CharacterListState.Success -> {
                    LazyColumn(modifier = Modifier.fillMaxSize()) {
                        items(state.data) { character ->
                            CharacterItem(character,
                                onClick = {
                                    onCharacterClick(character)
                                })
                        }
                    }
                }

                is CharacterListState.Error -> {
                    Error(state.message)
                }
            }
        }

    }
}


@Composable
fun Loading() {
    CircularProgressIndicator()
}

@Composable
fun Error(message: String) {
    Text(text = message)
}

@Composable
fun CharacterItem(
    character: Character,
    onClick: (Character) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick(character) },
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