package com.example.clientserver.domain.usecases

import com.example.clientserver.domain.usecases.readOnboarding.ReadOnboardingUseCase
import com.example.clientserver.domain.usecases.saveOnboarding.SaveOnboardingUseCase

data class UseCases(
    val saveOnboardingUseCase: SaveOnboardingUseCase,
    val readOnboardingUseCase: ReadOnboardingUseCase
)
