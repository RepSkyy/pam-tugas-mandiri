package com.jetbrains.kmpapp

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel

import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController

import androidx.navigation.toRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

import androidx.navigation.compose.rememberNavController
import com.jetbrains.kmpapp.presentation.DaftarViewModel
import com.jetbrains.kmpapp.presentation.DetailViewModel
import com.jetbrains.kmpapp.data.Asisten
import com.jetbrains.kmpapp.data.AsistenPalsu
import com.jetbrains.kmpapp.presentation.AsistenViewModel
import com.jetbrains.kmpapp.presentation.FormLaporanViewModel
import com.jetbrains.kmpapp.ui.AsistenScreen
import com.jetbrains.kmpapp.ui.FormLaporanScreen
import com.jetbrains.kmpapp.ui.LayarDaftarLaporan
import com.jetbrains.kmpapp.ui.LayarDetail
import com.jetbrains.kmpapp.ui.LayarProfil
import com.jetbrains.kmpapp.ui.PertemuanEmpatScreen

@Composable
fun App(
    formViewModel: FormLaporanViewModel? = null,
    asisten: Asisten = AsistenPalsu(),
) {
    val laporanViewModel = formViewModel ?: remember { FormLaporanViewModel() }
    val asistenViewModel = remember { AsistenViewModel(asisten) }
    val navController = rememberNavController()
    var tabDipilih by remember { mutableStateOf<Rute>(Rute.Daftar) }

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = tabDipilih == Rute.Daftar,
                    onClick = {
                        tabDipilih = Rute.Daftar
                        navController.pindahTab(Rute.Daftar)
                    },
                    icon = { Text("D") },
                    label = { Text("Daftar") },
                )
                NavigationBarItem(
                    selected = tabDipilih == Rute.Lapor,
                    onClick = {
                        tabDipilih = Rute.Lapor
                        navController.pindahTab(Rute.Lapor)
                    },
                    icon = { Text("+") },
                    label = { Text("Lapor") },
                )
                NavigationBarItem(
                    selected = tabDipilih == Rute.Profil,
                    onClick = {
                        tabDipilih = Rute.Profil
                        navController.pindahTab(Rute.Profil)
                    },
                    icon = { Text("P") },
                    label = { Text("Profil") },
                )
                NavigationBarItem(
                    selected = tabDipilih == Rute.Asisten,
                    onClick = {
                        tabDipilih = Rute.Asisten
                        navController.pindahTab(Rute.Asisten)
                    },
                    icon = { Text("AI") },
                    label = { Text("Asisten") },
                )
            }
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Rute.Daftar,
            modifier = Modifier.padding(innerPadding),
        ) {
            composable<Rute.Daftar> {
                val daftarViewModel: DaftarViewModel = viewModel()
                LayarDaftarLaporan(
                    viewModel = daftarViewModel,
                    onPilihLaporan = { id -> navController.navigate(Rute.Detail(id)) },
                    onBukaDemo = { navController.navigate(Rute.Demo) },
                )
            }
            composable<Rute.Detail> { backStackEntry ->
                val route = backStackEntry.toRoute<Rute.Detail>()
                val detailViewModel: DetailViewModel = viewModel(key = "detail-${route.id}")
                LayarDetail(route.id, detailViewModel)
            }
            composable<Rute.Lapor> {
                FormLaporanScreen(
                    viewModel = laporanViewModel,
                    selesai = { navController.popBackStack() },
                )
            }
            composable<Rute.Profil> {
                LayarProfil()
            }
            composable<Rute.Demo> {
                PertemuanEmpatScreen()
            }
            composable<Rute.Asisten> {
                AsistenScreen(asistenViewModel)
            }
        }
    }
}

private fun NavHostController.pindahTab(rute: Any) {
    navigate(rute) {
        popUpTo(graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}
