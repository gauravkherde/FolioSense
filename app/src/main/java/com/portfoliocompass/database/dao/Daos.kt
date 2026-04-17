package com.portfoliocompass.database.dao

import androidx.room.*
import com.portfoliocompass.database.entity.*
import kotlinx.coroutines.flow.Flow

@Dao
interface PortfolioUploadDao {
    @Query("SELECT * FROM portfolio_uploads ORDER BY uploadedAt DESC")
    fun getAllUploads(): Flow<List<PortfolioUploadEntity>>

    @Query("SELECT * FROM portfolio_uploads WHERE id = :id")
    suspend fun getUploadById(id: String): PortfolioUploadEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUpload(upload: PortfolioUploadEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUploads(uploads: List<PortfolioUploadEntity>)

    @Query("DELETE FROM portfolio_uploads WHERE id = :id")
    suspend fun deleteUpload(id: String)

    @Query("SELECT COUNT(*) FROM portfolio_uploads")
    suspend fun count(): Int
}

@Dao
interface StockDao {
    @Query("SELECT * FROM portfolio_stocks WHERE uploadId = :uploadId")
    suspend fun getStocksForUpload(uploadId: String): List<StockEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStocks(stocks: List<StockEntity>)

    @Query("DELETE FROM portfolio_stocks WHERE uploadId = :uploadId")
    suspend fun deleteStocksForUpload(uploadId: String)
}

@Dao
interface MutualFundDao {
    @Query("SELECT * FROM portfolio_mf WHERE uploadId = :uploadId")
    suspend fun getMFsForUpload(uploadId: String): List<MutualFundEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMFs(mfs: List<MutualFundEntity>)

    @Query("DELETE FROM portfolio_mf WHERE uploadId = :uploadId")
    suspend fun deleteMFsForUpload(uploadId: String)
}

@Dao
interface PriceCacheDao {
    @Query("SELECT * FROM price_cache WHERE symbol = :symbol")
    suspend fun getPrice(symbol: String): PriceCacheEntity?

    @Query("SELECT * FROM price_cache WHERE symbol IN (:symbols)")
    suspend fun getPrices(symbols: List<String>): List<PriceCacheEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertPrice(price: PriceCacheEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertPrices(prices: List<PriceCacheEntity>)

    @Query("DELETE FROM price_cache WHERE updatedAt < :cutoff")
    suspend fun deleteStale(cutoff: Long)
}
