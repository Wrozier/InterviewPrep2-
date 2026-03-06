package com.example.interviewprep.network

import com.example.interviewprep.data.remote.api.ChuckNorrisApi

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)

object RetrofitClient {

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient = OkHttpClient.Builder().build()

    @Provides
    @Singleton
    fun provideRetrofitClient(okHttpClient: OkHttpClient):Retrofit = Retrofit.Builder()
    .baseUrl("https://api.chucknorris.io/jokes/bfakF7LBSsO7RBHL2s5Dqw")
    .client(okHttpClient)
    .addConverterFactory(GsonConverterFactory.create())
    .build()


    @Provides
    @Singleton
    fun provideChuckNorrisApi(retrofit: Rertrofit): ChuckNorrisApi =
        retrofit.create(ChuckNorrisApi::class.java)









}