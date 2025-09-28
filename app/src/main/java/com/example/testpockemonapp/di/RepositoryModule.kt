package com.example.testpockemonapp.di

import com.example.testpockemonapp.data.api.PokemonApiService
import com.example.testpockemonapp.data.repository.RepositoryImpl
import com.example.testpockemonapp.domain.Repository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideRepository(apiService: PokemonApiService): Repository {
        return RepositoryImpl(apiService)
    }
}
