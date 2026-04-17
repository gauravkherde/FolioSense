package com.portfoliocompass.database.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Cached upload record — mirrors portfolio_uploads Supabase table.
 */
@Entity(tableName = "portfolio_uploads")
data class PortfolioUploadEntity(
    @PrimaryKey val id: String,
    val userId: String,
    val filename: String,
    val uploadedAt: String,
    val netWorth: Double,
    val totalInvested: Double,
    val totalPnl: Double,
    val totalPnlPct: Double,
    val diversificationScore: Double,
    // Serialized JSON for the full summary object
    val summaryJson: String?
)

/**
 * Cached stock holding — mirrors portfolio_stocks Supabase table.
 */
@Entity(
    tableName = "portfolio_stocks",
    foreignKeys = [ForeignKey(
        entity = PortfolioUploadEntity::class,
        parentColumns = ["id"],
        childColumns = ["uploadId"],
        onDelete = ForeignKey.CASCADE
    )],
    indices = [Index("uploadId")]
)
data class StockEntity(
    @PrimaryKey val id: String,
    val uploadId: String,
    val ticker: String,
    val isin: String?,
    val sector: String?,
    val quantity: Double,
    val avgPrice: Double,
    val currentPrice: Double,
    val currentValue: Double,
    val investedValue: Double,
    val gainPct: Double,
    val unrealizedPnl: Double,
    val rsi: Double?,
    val signal: String,
    val quantityLongTerm: Double
)

/**
 * Cached mutual fund holding — mirrors portfolio_mf Supabase table.
 */
@Entity(
    tableName = "portfolio_mf",
    foreignKeys = [ForeignKey(
        entity = PortfolioUploadEntity::class,
        parentColumns = ["id"],
        childColumns = ["uploadId"],
        onDelete = ForeignKey.CASCADE
    )],
    indices = [Index("uploadId")]
)
data class MutualFundEntity(
    @PrimaryKey val id: String,
    val uploadId: String,
    val fundName: String,
    val isin: String?,
    val instrumentType: String?,
    val quantity: Double,
    val avgPrice: Double,
    val currentNav: Double,
    val currentValue: Double,
    val investedValue: Double,
    val gainPct: Double,
    val unrealizedPnl: Double
)

/**
 * Local price cache — mirrors price_cache Supabase table.
 */
@Entity(tableName = "price_cache")
data class PriceCacheEntity(
    @PrimaryKey val symbol: String,
    val price: Double,
    val previousClose: Double,
    val changePct: Double,
    val updatedAt: Long, // epoch millis
    val source: String
)
