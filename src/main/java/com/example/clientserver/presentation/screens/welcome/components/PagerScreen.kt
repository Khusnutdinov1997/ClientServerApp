package com.example.clientserver.presentation.screens.welcome.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.example.clientserver.domain.model.OnBoardingPage
import com.example.clientserver.ui.theme.EXTRA_LAGE_PADDING
import com.example.clientserver.ui.theme.EXTRA_SMALL_PADDING
import com.example.clientserver.ui.theme.descriptionColor
import com.example.clientserver.ui.theme.titleColor

@Composable
fun PagerScreen(
    onBoardingPage: OnBoardingPage
){
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(onBoardingPage.images),
            contentDescription = null,
            modifier = Modifier
                .fillMaxHeight(0.7f)
                .fillMaxWidth(0.5f)
        )
        Text(
            modifier = Modifier.fillMaxWidth(),
            text = onBoardingPage.title,
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Bold,
            fontSize = 28.sp,
            color = titleColor()
        )
        Text(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = EXTRA_LAGE_PADDING)
                .padding(top = EXTRA_SMALL_PADDING),
            text = onBoardingPage.description,
            fontWeight = FontWeight.Medium,
            fontSize = 16.sp,
            color = descriptionColor()
        )
    }
}