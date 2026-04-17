package com.portfoliocompass.di

import android.content.Context
import androidx.room.Room
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.portfoliocompass.BuildConfig
import com.portfoliocompass.database.AppDatabase
import com.portfoliocompass.database.dao.*
import com.portfoliocompass.network.SupabaseAuthService
import com.portfoliocompass.network.SupabaseEdgeFunctionService
import com.portfoliocompass.network.SupabaseRestService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideGson(): Gson = GsonBuilder()
        .setLenient()
        .create()


    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        val logging = HttpLoggingInterceptor().apply {
            level = if (BuildConfig.DEBUG) HttpLoggingInterceptor.Level.BODY
            else HttpLoggingInterceptor.Level.NONE
        }
        return OkHttpClient.Builder()
            .addInterceptor(logging)
            // Supabase requires apikey header on every request
            .addInterceptor { chain ->
                val req = chain.request().newBuilder()
                    .addHeader("apikey", BuildConfig.SUPABASE_ANON_KEY)
                    .addHeader("Content-Type", "application/json")
                    .build()
                chain.proceed(req)
            }
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .build()
    }

    @Provides
    @Singleton
    @Named("auth")
    fun provideAuthRetrofit(client: OkHttpClient, gson: Gson): Retrofit =
        Retrofit.Builder()
            .baseUrl("${BuildConfig.SUPABASE_URL}/auth/v1/")
            .client(client)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()

    @Provides
    @Singleton
    @Named("rest")
    fun provideRestRetrofit(client: OkHttpClient, gson: Gson): Retrofit =
        Retrofit.Builder()
            .baseUrl("${BuildConfig.SUPABASE_URL}/rest/v1/")
            .client(client)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()

    @Provides
    @Singleton
    @Named("edge")
    fun provideEdgeRetrofit(client: OkHttpClient, gson: Gson): Retrofit =
        Retrofit.Builder()
            .baseUrl("${BuildConfig.SUPABASE_URL}/functions/v1/")
            .client(client)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()

    @Provides
    @Singleton
    fun provideAuthService(@Named("auth") retrofit: Retrofit): SupabaseAuthService =
        retrofit.create(SupabaseAuthService::class.java)

    @Provides
    @Singleton
    fun provideRestService(@Named("rest") retrofit: Retrofit): SupabaseRestService =
        retrofit.create(SupabaseRestService::class.java)

    @Provides
    @Singleton
    fun provideEdgeService(@Named("edge") retrofit: Retrofit): SupabaseEdgeFunctionService =
        retrofit.create(SupabaseEdgeFunctionService::class.java)
}

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, "portfolio_compass_db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides fun provideUploadDao(db: AppDatabase): PortfolioUploadDao = db.portfolioUploadDao()
    @Provides fun provideStockDao(db: AppDatabase): StockDao = db.stockDao()
    @Provides fun provideMFDao(db: AppDatabase): MutualFundDao = db.mutualFundDao()
    @Provides fun providePriceCacheDao(db: AppDatabase): PriceCacheDao = db.priceCacheDao()
}
