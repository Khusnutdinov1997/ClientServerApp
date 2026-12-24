package com.example.clientserver.presentation.screens.splash

import android.content.res.Configuration
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.example.clientserver.R
import com.example.clientserver.navigation.Screen
import com.example.clientserver.ui.theme.PurpleGrey40
import com.example.clientserver.ui.theme.PurpleGrey80
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    navController: NavHostController,
    splashViewModel: SplashViewModel = hiltViewModel()
) {
    val onBoardingCompleted by splashViewModel.onBoardingCompleted.collectAsState()
    LaunchedEffect(Unit) {
        delay(2000L)
        navController.popBackStack()
        if (onBoardingCompleted) navController.navigate(Screen.Home.route) else navController.navigate(
            Screen.Welcome.route)
    }
    Splash()
}

@Composable
fun Splash() {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }


    val logoAlpha by animateFloatAsState(
        targetValue = if(visible) 1f else 0f,
        animationSpec = tween(durationMillis = 1000, delayMillis = 200),
        label = "LogoAlpha"
    )

    if (isSystemInDarkTheme()){
        Box(modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(R.drawable.jujutsu_kaisen_logo),
                contentDescription = null,
                modifier = Modifier.alpha(logoAlpha) // передача анимации
            )
        }
    }else{
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(brush = Brush.verticalGradient(listOf(PurpleGrey40, PurpleGrey80))),
            contentAlignment = Alignment.Center
        ){
            Image(
                painter = painterResource(R.drawable.jujutsu_kaisen_logo),
                contentDescription = null,
                modifier = Modifier.alpha(logoAlpha) // передача анимации
            )
        }
    }
}

@Preview()
@Composable
fun SplashWhitePrev(){
    Splash()
}

@Preview(uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
fun SplashDarkPrev(){
    Splash()
}



