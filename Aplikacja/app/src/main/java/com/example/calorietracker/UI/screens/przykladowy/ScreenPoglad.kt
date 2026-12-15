package com.example.calorietracker.UI.screens.przykladowy

import androidx.compose.runtime.Composable
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ScreenPoglad(
    goToGdzies:()-> Unit,
    viewModel: ViewModelPrzykald = koinViewModel(),
){
    //tutaj używasz wartości z state np val state by viewModel.state.collectAsStateWithLifecycle()
    //TYLKO Z STATE odczytujesz
    //Czyli w viewmodel musisz zrobić np funkcje które robią update _state, lub żeby wywołać etn usecase z domeny
}