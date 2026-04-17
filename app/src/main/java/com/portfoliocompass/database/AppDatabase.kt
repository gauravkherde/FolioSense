package com.portfoliocompass.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.portfoliocompass.database.dao.*
import com.portfoliocompass.database.entity.*

@Database(
    entities = [
        PortfolioUploadEntity::class,
        StockEntity::class,
        MutualFundEntity::class,
        PriceCacheEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun portfolioUploadDao(): PortfolioUploadDao
    abstract fun stockDao(): StockDao
    abstract fun mutualFundDao(): MutualFundDao
    abstract fun priceCacheDao(): PriceCacheDao
}
