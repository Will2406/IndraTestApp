package com.indra.cats.di

import com.indra.cats.data.datasource.CatLocalDataSource
import com.indra.cats.data.datasource.CatLocalDataSourceImpl
import com.indra.cats.data.datasource.CatRemoteDataSource
import com.indra.cats.data.datasource.CatRemoteDataSourceImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DataSourceModule {
    
    @Binds
    @Singleton
    abstract fun bindCatLocalDataSource(
        catLocalDataSourceImpl: CatLocalDataSourceImpl
    ): CatLocalDataSource
    
    @Binds
    abstract fun bindCatRemoteDataSource(
        catRemoteDataSourceImpl: CatRemoteDataSourceImpl
    ): CatRemoteDataSource
}
