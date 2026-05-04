package com.newsapp.network.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import java.security.MessageDigest


@Module
@InstallIn(SingletonComponent::class)
internal object HashingModule {

    @Provides
    @Singleton
    fun providesMessageDigestInstance(): MessageDigest {
        return MessageDigest.getInstance("SHA-256");
    }
}