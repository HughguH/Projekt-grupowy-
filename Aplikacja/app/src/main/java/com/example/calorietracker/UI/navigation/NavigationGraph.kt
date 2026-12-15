package com.example.calorietracker.UI.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.compose.NavHost
import com.example.calorietracker.UI.screens.przykladowy.ScreenPoglad


@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(navController,
        startDestination = PogladowaSciezkaNaPoczatek){
        composable<PogladowaSciezkaNaPoczatek>{
            ScreenPoglad(
                goToGdzies = {
                    //Tutaj można dawać akcje i przejście przez navController.navigate np navController.navigate(PogladowaSciezkaNaPoczatek) wraca do samej siebie
                }

            )
        }
        //tutaj dodajesz analogicznie
    }

}