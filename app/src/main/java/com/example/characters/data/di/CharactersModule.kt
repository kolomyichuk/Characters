package com.example.characters.data.di

import com.example.characters.data.network.api.CharactersApi
import com.example.characters.data.repository.CharactersRepositoryImpl
import com.example.characters.data.room.dao.CharacterDao
import com.example.characters.domain.repository.CharactersRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object CharactersModule {

    @Provides
    @Singleton
    fun provideCharactersApi(retrofit: Retrofit): CharactersApi {
        return retrofit.create(CharactersApi::class.java)
    }

    @Provides
    @Singleton
    fun provideCharactersRepository(
        api: CharactersApi,
        dao: CharacterDao
    ): CharactersRepository {
        return CharactersRepositoryImpl(
            api = api,
            dao = dao
        )
    }

}
