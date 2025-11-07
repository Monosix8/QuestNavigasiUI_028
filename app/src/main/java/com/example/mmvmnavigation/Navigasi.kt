package com.example.mmvmnavigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.navigation.compose.composable
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.mmvmnavigation.pam.FormIsian
import com.example.mmvmnavigation.pam.TampilData

enum class Navigasi {
    Formulir,
    Detail
}

fun compasable(route: String, function: @Composable () -> Unit) {}

@Composable
fun DataApp(
    navController: NavController = rememberNavController()
){
    Scaffold { isiRuang->
        NavHost(
            navController = navController,
            startDestination = Navigasi.Formulir.name,

            modifier = Modifier.padding(isiRuang)){
            compasable(route = Navigasi.Formulir.name){
                FormIsian (
                    //pilihanJK = JenisK.map { id -> konteks.resources.getString(id) },
                    OnSubmitBtnClick = {
                        navController.navigate(Navigasi.Detail.name)
                    }
                )
            }
            compasable(route = Navigasi.Detail.name){
                TampilData (
                    onBackBtnClick = {
                        cancelAndBackToFormulir(navController)
                    }
                )
            }
        }
    }
}

private fun cancelAndBackToFormulir(
    navController: NavController
) {
    navController.popBackStack(Navigasi.Formulir.name, inclusive = false)
}
