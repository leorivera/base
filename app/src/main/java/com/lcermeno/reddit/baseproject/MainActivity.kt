package com.lcermeno.reddit.baseproject

import android.os.Bundle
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
import com.lcermeno.reddit.baseproject.data.remoto.CharacterService
import com.lcermeno.reddit.baseproject.data.repository.CharacterRepositoryImpl
import com.lcermeno.reddit.baseproject.navigation.AppNavDisplay
import com.lcermeno.reddit.baseproject.presentation.MainScreen
import com.lcermeno.reddit.baseproject.presentation.MainViewModel
import com.lcermeno.reddit.baseproject.ui.theme.BaseProjectTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val mainViewModel:MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val dummyAccess = mainViewModel.hashCode()
        setContent {
            BaseProjectTheme {
               // MainScreen()
                AppNavDisplay()
            }
        }
    }
}