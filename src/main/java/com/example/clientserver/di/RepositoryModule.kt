package com.example.clientserver.di

import android.content.Context
import com.example.clientserver.data.local.pref.DataStoreOperationImpl
import com.example.clientserver.data.repository.Repository
import com.example.clientserver.domain.repository.DataStoreOperation
import com.example.clientserver.domain.usecases.UseCases
import com.example.clientserver.domain.usecases.readOnboarding.ReadOnboardingUseCase
import com.example.clientserver.domain.usecases.saveOnboarding.SaveOnboardingUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {
    @Provides
    @Singleton
    fun providesDatastoreOperation(@ApplicationContext context: Context): DataStoreOperation{
        return DataStoreOperationImpl(context)
    }
    @Provides
    @Singleton
    fun provideUseCase(repository: Repository): UseCases{
        return UseCases(
            readOnboardingUseCase = ReadOnboardingUseCase(repository),
            saveOnboardingUseCase = SaveOnboardingUseCase(repository)
        )
    }
}