package com.example.clientserver.presentation.screens.welcome.components

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.clientserver.domain.usecases.UseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@HiltViewModel
class WelcomeViewModel(
    private val useCases: UseCases,
): ViewModel() {

    fun saveOnBoardingState(complete: Boolean){
        viewModelScope.launch(Dispatchers.IO) {
            useCases.saveOnboardingUseCase(complete)
        }
    }
}