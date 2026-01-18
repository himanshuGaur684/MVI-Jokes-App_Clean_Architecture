package dev.himanshu.jokes.data.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.himanshu.jokes.data.remote.ApiService
import dev.himanshu.jokes.data.remote.JokeDataSource
import dev.himanshu.jokes.data.remote.JokeDataSourceImpl
import dev.himanshu.jokes.data.repository.JokeRepositoryImpl
import dev.himanshu.jokes.domain.repository.JokeRepository
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
object DataModule {

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://official-joke-api.appspot.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideApiService(retrofit: Retrofit): ApiService {
        return retrofit.create<ApiService>(ApiService::class.java)
    }

    @Provides
    fun provideJokeDataSource(apiService: ApiService): JokeDataSource {
        return JokeDataSourceImpl(apiService)
    }

    @Provides
    fun provideJokeRepository(dataSource: JokeDataSource): JokeRepository {
        return JokeRepositoryImpl(dataSource)
    }


}