package com.example.clientserver.domain.usecases.readOnboarding

import com.example.clientserver.data.repository.Repository
import kotlinx.coroutines.flow.Flow

class ReadOnboardingUseCase (
    private val repository: Repository
){
    //перегрузка оператора
    //invoke - оператор вызова объекта как функции
    operator fun invoke(): Flow<Boolean>{
        return repository.readOnboardingState()
    }
}