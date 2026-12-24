package com.example.clientserver.data.repository

import com.example.clientserver.domain.repository.DataStoreOperation
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class Repository @Inject constructor(
    private val dataStoreOperation: DataStoreOperation
) {
    suspend fun saveOnboardingState(complete: Boolean){
        dataStoreOperation.saveOnBoardingState(complete)
    }

    fun readOnboardingState(): Flow<Boolean>{
        return dataStoreOperation.readeOnboardingState()
    }
}