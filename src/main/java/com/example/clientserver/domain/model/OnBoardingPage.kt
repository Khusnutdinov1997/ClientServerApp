package com.example.clientserver.domain.model

import androidx.annotation.DrawableRes
import com.example.clientserver.R

sealed class OnBoardingPage(
    @DrawableRes
    val images: Int,
    val title: String,
    val description: String
) {
    object First: OnBoardingPage(
        images = R.drawable.door,
        title = "Добро пожаловать",
        description = "Забудь о догадках и фанатских теориях. Здесь только проверенная информация о каждом персонаже и их силах!"
    )
    object Second: OnBoardingPage(
        images = R.drawable.head,
        title = "Иследуй",
        description = "Отправляйся в путешествие по миру JJK. Найди ответы на все вопросы о персонажах, их способностях и мире проклятий."
    )
    object Third: OnBoardingPage(
        images = R.drawable.hand,
        title = "Сила",
        description = "Сравни мощь персонажей, анализируй их техники и пойми, кто действительно сильнейший в мире Jujutsu."
    )
}