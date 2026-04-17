package com.portfoliocompass.network

import com.portfoliocompass.network.model.*
import retrofit2.Response
import retrofit2.http.*

/**
 * Supabase Auth REST API.
 * Base URL: https://<project>.supabase.co/auth/v1/
 */
interface SupabaseAuthService {

    @POST("signup")
    suspend fun signUp(
        @Body request: SignUpRequest
    ): Response<AuthResponse>

    @POST("token?grant_type=password")
    suspend fun signIn(
        @Body request: SignInRequest
    ): Response<AuthResponse>

    @POST("token?grant_type=refresh_token")
    suspend fun refreshToken(
        @Body request: RefreshTokenRequest
    ): Response<AuthResponse>

    @POST("recover")
    suspend fun resetPassword(
        @Body request: PasswordResetRequest
    ): Response<Unit>

    @POST("logout")
    suspend fun signOut(
        @Header("Authorization") bearerToken: String
    ): Response<Unit>
}

/**
 * Supabase PostgREST API (database operations).
 * Base URL: https://<project>.supabase.co/rest/v1/
 */
interface SupabaseRestService {

    // ─── portfolio_uploads ─────────────────────────────────────────────────

    @GET("portfolio_uploads")
    suspend fun getUploadHistory(
        @Header("Authorization") bearerToken: String,
        @Query("order") order: String = "uploaded_at.desc",
        @Query("limit") limit: Int = 50,
        @Query("select") select: String = "id,user_id,filename,uploaded_at,net_worth,total_invested,total_pnl,total_pnl_pct,diversification_score"
    ): Response<List<PortfolioUploadRow>>

    @GET("portfolio_uploads")
    suspend fun getUploadById(
        @Header("Authorization") bearerToken: String,
        @Query("id") idFilter: String,
        @Query("select") select: String = "*"
    ): Response<List<PortfolioUploadRow>>

    @POST("portfolio_uploads")
    @Headers("Prefer: return=representation")
    suspend fun insertUpload(
        @Header("Authorization") bearerToken: String,
        @Body upload: PortfolioUploadInsert
    ): Response<List<PortfolioUploadRow>>

    @DELETE("portfolio_uploads")
    suspend fun deleteUpload(
        @Header("Authorization") bearerToken: String,
        @Query("id") idFilter: String
    ): Response<Unit>

    // ─── portfolio_stocks ──────────────────────────────────────────────────

    @GET("portfolio_stocks")
    suspend fun getStocksForUpload(
        @Header("Authorization") bearerToken: String,
        @Query("upload_id") uploadIdFilter: String,
        @Query("select") select: String = "*"
    ): Response<List<PortfolioStockRow>>

    @POST("portfolio_stocks")
    suspend fun insertStocks(
        @Header("Authorization") bearerToken: String,
        @Body stocks: List<PortfolioStockInsert>
    ): Response<Unit>

    // ─── portfolio_mf ──────────────────────────────────────────────────────

    @GET("portfolio_mf")
    suspend fun getMFsForUpload(
        @Header("Authorization") bearerToken: String,
        @Query("upload_id") uploadIdFilter: String,
        @Query("select") select: String = "*"
    ): Response<List<PortfolioMFRow>>

    @POST("portfolio_mf")
    suspend fun insertMFs(
        @Header("Authorization") bearerToken: String,
        @Body mfs: List<PortfolioMFInsert>
    ): Response<Unit>
}

/**
 * Supabase Edge Functions service.
 * Base URL: https://<project>.supabase.co/functions/v1/
 */
interface SupabaseEdgeFunctionService {

    @POST("fetch-prices")
    suspend fun fetchPrices(
        @Header("Authorization") bearerToken: String,
        @Body request: FetchPricesRequest
    ): Response<FetchPricesResponse>
}
