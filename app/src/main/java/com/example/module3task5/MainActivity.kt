package com.example.module3task5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.module3task5.ui.theme.Module3Task5Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Module3Task5Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MainScreen()
                }
            }
        }
    }
}

//функция, которая создаёт NavHost и описывает маршруты
@Composable
fun MainScreen(
    navController: NavHostController = rememberNavController()
) {
    //начальный экран приложения — Home
    NavHost(
        navController = navController,
        startDestination = AppRoutes.Home.name
    ) {
        //экран Home с переходом на экран Details
        composable(AppRoutes.Home.name) {
            HomeScreen(
                onNavigateToDetails = {
                    navController.navigate(AppRoutes.Details.name)
                }
            )
        }

        //экран Details с кнопкой возврата назад
        composable(AppRoutes.Details.name) {
            DetailsScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}

//главный экран с кнопкой перехода на Details
@Composable
fun HomeScreen(
    onNavigateToDetails: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Home",
            style = MaterialTheme.typography.headlineLarge
        )
        Text(
            text = "Главный экран приложения",
            modifier = Modifier.padding(vertical = 16.dp),
            style = MaterialTheme.typography.bodyLarge
        )
        Button(onClick = onNavigateToDetails) {
            Text("Перейти на экран Details")
        }
    }
}

//экран с информационным текстом и кнопкой назад
@Composable
fun DetailsScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Details",
            style = MaterialTheme.typography.headlineLarge
        )
        Text(
            text = "Информационный текст экрана Details.\n" +
                "Здесь может отображаться подробная информация о выбранном элементе.",
            modifier = Modifier.padding(vertical = 16.dp),
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center
        )
        Button(onClick = onBack) {
            Text("Назад")
        }
    }
}
