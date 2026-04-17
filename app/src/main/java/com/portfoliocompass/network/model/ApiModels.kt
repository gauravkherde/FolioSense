package com.portfoliocompass.network.model

import com.google.gson.annotations.SerializedName

// ─── Auth Models ────────────────────────────────────────────────────────────

data class SignUpRequest(
    val email: String,
    val password: String
)

data class SignInRequest(
    val email: String,
    val password: String
)

data class PasswordResetRequest(
    val email: String
)

data class AuthResponse(
    @SerializedName("access_token") val accessToken: String?,
    @SerializedName("refresh_token") val refreshToken: String?,
    @SerializedName("token_type") val tokenType: String?,
    @SerializedName("expires_in") val expiresIn: Long?,
    val user: UserResponse?,
    val error: String?,
    @SerializedName("error_description") val errorDescription: String?,
    val message: String?
)

data class UserResponse(
    val id: String,
    val email: String?,
    @SerializedName("created_at") val createdAt: String?
)

data class RefreshTokenRequest(
    @SerializedName("refresh_token") val refreshToken: String
)

// ─── Supabase REST Models ────────────────────────────────────────────────────

/** portfolio_uploads row */
data class PortfolioUploadRow(
    val id: String,
    @SerializedName("user_id") val userId: String,
    val filename: String,
    @SerializedName("uploaded_at") val uploadedAt: String,
    @SerializedName("net_worth") val netWorth: Double?,
    @SerializedName("total_invested") val totalInvested: Double?,
    @SerializedName("total_pnl") val totalPnl: Double?,
    @SerializedName("total_pnl_pct") val totalPnlPct: Double?,
    @SerializedName("diversification_score") val diversificationScore: Double?,
    val summary: Any?
)

data class PortfolioUploadInsert(
    @SerializedName("user_id") val userId: String,
    val filename: String,
    @SerializedName("net_worth") val netWorth: Double,
    @SerializedName("total_invested") val totalInvested: Double,
    @SerializedName("total_pnl") val totalPnl: Double,
    @SerializedName("total_pnl_pct") val totalPnlPct: Double,
    @SerializedName("diversification_score") val diversificationScore: Int,
    val summary: Any?
)

/** portfolio_stocks row */
data class PortfolioStockRow(
    val id: String,
    @SerializedName("upload_id") val uploadId: String,
    val ticker: String,
    val isin: String?,
    val sector: String?,
    val quantity: Double?,
    @SerializedName("avg_price") val avgPrice: Double?,
    @SerializedName("current_price") val currentPrice: Double?,
    @SerializedName("current_value") val currentValue: Double?,
    @SerializedName("invested_value") val investedValue: Double?,
    @SerializedName("gain_pct") val gainPct: Double?,
    @SerializedName("unrealized_pnl") val unrealizedPnl: Double?,
    val rsi: Double?,
    val signal: String?,
    @SerializedName("quantity_long_term") val quantityLongTerm: Double?
)

data class PortfolioStockInsert(
    @SerializedName("upload_id") val uploadId: String,
    val ticker: String,
    val isin: String?,
    val sector: String?,
    val quantity: Double,
    @SerializedName("avg_price") val avgPrice: Double,
    @SerializedName("current_price") val currentPrice: Double,
    @SerializedName("current_value") val currentValue: Double,
    @SerializedName("invested_value") val investedValue: Double,
    @SerializedName("gain_pct") val gainPct: Double,
    @SerializedName("unrealized_pnl") val unrealizedPnl: Double,
    val rsi: Double?,
    val signal: String,
    @SerializedName("quantity_long_term") val quantityLongTerm: Double
)

/** portfolio_mf row */
data class PortfolioMFRow(
    val id: String,
    @SerializedName("upload_id") val uploadId: String,
    @SerializedName("fund_name") val fundName: String,
    val isin: String?,
    @SerializedName("instrument_type") val instrumentType: String?,
    val quantity: Double?,
    @SerializedName("avg_price") val avgPrice: Double?,
    @SerializedName("current_nav") val currentNav: Double?,
    @SerializedName("current_value") val currentValue: Double?,
    @SerializedName("invested_value") val investedValue: Double?,
    @SerializedName("gain_pct") val gainPct: Double?,
    @SerializedName("unrealized_pnl") val unrealizedPnl: Double?
)

data class PortfolioMFInsert(
    @SerializedName("upload_id") val uploadId: String,
    @SerializedName("fund_name") val fundName: String,
    val isin: String?,
    @SerializedName("instrument_type") val instrumentType: String?,
    val quantity: Double,
    @SerializedName("avg_price") val avgPrice: Double,
    @SerializedName("current_nav") val currentNav: Double,
    @SerializedName("current_value") val currentValue: Double,
    @SerializedName("invested_value") val investedValue: Double,
    @SerializedName("gain_pct") val gainPct: Double,
    @SerializedName("unrealized_pnl") val unrealizedPnl: Double
)

// ─── Edge Function Models ────────────────────────────────────────────────────

data class FetchPricesRequest(
    val symbols: List<String>
)

data class FetchPricesResponse(
    val prices: Map<String, LivePriceDto>?
)

data class LivePriceDto(
    val price: Double,
    val previousClose: Double,
    val changePct: Double,
    val updatedAt: String,
    val source: String
)
