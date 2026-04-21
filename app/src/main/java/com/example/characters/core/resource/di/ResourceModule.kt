package com.example.characters.core.resource.di

import com.example.characters.core.resource.AndroidResourceProviderImpl
import com.example.characters.core.resource.ResourceProvider
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
interface ResourceModule {

    @Binds
    fun bindResourceProvider(
        impl: AndroidResourceProviderImpl
    ): ResourceProvider

}