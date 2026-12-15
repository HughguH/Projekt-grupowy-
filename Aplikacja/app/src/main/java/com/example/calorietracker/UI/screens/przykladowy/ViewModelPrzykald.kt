package com.example.calorietracker.UI.screens.przykladowy

import androidx.lifecycle.ViewModel
import com.example.calorietracker.domain.usecase.CreateProductUseCase

class ViewModelPrzykald(
    private val createProductUseCase: CreateProductUseCase//tylko pogladowe
    //fajne żeby uzyć sobie potem przy funkcjach
): ViewModel() {
    //Taki przykład UDF
    /*
    private val _state = MutableStateFlow(data class czy inny obiekt przechowywtujący stan ekranu)
    val state = _state.asStateFlow() <- to zczytyujesz w Screen

    * */

}