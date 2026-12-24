package com.example.clientserver.presentation.screens.welcome

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.clientserver.domain.model.OnBoardingPage
import com.example.clientserver.navigation.Screen
import com.example.clientserver.presentation.screens.welcome.components.FinishButton
import com.example.clientserver.presentation.screens.welcome.components.HorizontalPagerIndicator
import com.example.clientserver.presentation.screens.welcome.components.PagerScreen
import com.example.clientserver.presentation.screens.welcome.components.WelcomeViewModel
import com.example.clientserver.ui.theme.SMALL_PADDING
import com.example.clientserver.ui.theme.activeIndicatorColor
import com.example.clientserver.ui.theme.inactiveIndicatorColor
import com.example.clientserver.ui.theme.welcomeScreenBackgroundColor
import com.example.clientserver.utils.Constants.ON_BOARDING_PAGE_COUNT

@Composable
fun WelcomeScreen(
    navController: NavController,
    welcomeViewModel: WelcomeViewModel = hiltViewModel()
) {
    val pages = listOf(
        OnBoardingPage.First,
        OnBoardingPage.Second,
        OnBoardingPage.Third
    )

    val pageState = rememberPagerState(pageCount = { ON_BOARDING_PAGE_COUNT })

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(welcomeScreenBackgroundColor())
    ) {
        HorizontalPager(
            state = pageState,
            modifier = Modifier.weight(10f),
            verticalAlignment = Alignment.CenterVertically,
        ) { position ->
            PagerScreen(pages[position])
        }
        HorizontalPagerIndicator(
            modifier = Modifier
                .weight(1f)
                .align(alignment = Alignment.CenterHorizontally)
                .padding(bottom = SMALL_PADDING),
            activeColor = activeIndicatorColor(),
            inactiveColor = inactiveIndicatorColor(),
            pageState = pageState,
            pageCount = ON_BOARDING_PAGE_COUNT
        )

        FinishButton(
            modifier = Modifier.weight(1f),
            onClick = {
                navController.popBackStack()
                navController.navigate(route = Screen.Home.route)
                welcomeViewModel.saveOnBoardingState(true)
            },
            pagerState = pageState
        )
    }
}

@Preview
@Composable
fun OnBoardingPrev(){
    val pageState = rememberPagerState(
        initialPage = 2,
        pageCount = {ON_BOARDING_PAGE_COUNT}
    )
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(welcomeScreenBackgroundColor())
    ) {
        HorizontalPager(
            state = pageState,
            modifier = Modifier.weight(10f),
            verticalAlignment = Alignment.CenterVertically,
        ) { position ->
            PagerScreen(OnBoardingPage.Third
            )
        }
        HorizontalPagerIndicator(
            modifier = Modifier
                .weight(1f)
                .align(alignment = Alignment.CenterHorizontally)
                .padding(bottom = SMALL_PADDING),
            activeColor = activeIndicatorColor(),
            inactiveColor = inactiveIndicatorColor(),
            pageState = pageState,
            pageCount = ON_BOARDING_PAGE_COUNT
        )

        FinishButton(
            modifier = Modifier.weight(1f),
            onClick = {},
            pagerState = pageState
        )
    }
}
