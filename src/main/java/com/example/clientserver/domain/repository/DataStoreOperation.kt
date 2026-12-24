package com.example.clientserver.domain.repository

import kotlinx.coroutines.flow.Flow

interface DataStoreOperation {
    suspend fun saveOnBoardingState(complete: Boolean)
    fun readeOnboardingState(): Flow<Boolean>
}