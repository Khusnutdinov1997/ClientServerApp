package com.example.clientserver.domain.usecases.saveOnboarding

import com.example.clientserver.data.repository.Repository

class SaveOnboardingUseCase(
    private val repository: Repository
) {

    suspend operator fun invoke(complete: Boolean){
        repository.saveOnboardingState(complete)
    }
}