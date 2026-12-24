package com.example.clientserver.presentation.screens.welcome.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.PagerState
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.clientserver.ui.theme.EXTRA_LAGE_PADDING
import com.example.clientserver.ui.theme.buttonBackgroundColor

@Composable
fun FinishButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    pagerState: PagerState
) {

    Row(
        modifier = modifier
            .padding(horizontal = EXTRA_LAGE_PADDING),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.Center
    ) {
        AnimatedVisibility(
            modifier = Modifier.fillMaxWidth(),
            visible = pagerState.currentPage == pagerState.pageCount-1
        ) {
            Button(
                onClick = onClick,
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = buttonBackgroundColor(),
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = "Start"
                )
            }
        }
    }
}