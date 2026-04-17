package com.portfoliocompass.repository

import com.portfoliocompass.network.SupabaseAuthService
import com.portfoliocompass.network.model.*
import com.portfoliocompass.utils.Result
import com.portfoliocompass.utils.SessionManager
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepository @Inject constructor(
    private val authService: SupabaseAuthService,
    private val session: SessionManager
) {

    suspend fun signUp(email: String, password: String): Result<Unit> {
        return try {
            val res = authService.signUp(SignUpRequest(email, password))
            if (res.isSuccessful) {
                val body = res.body()
                if (body?.accessToken != null && body.user != null) {
                    session.saveSession(
                        accessToken  = body.accessToken,
                        refreshToken = body.refreshToken ?: "",
                        userId       = body.user.id,
                        email        = body.user.email ?: email,
                        expiresIn    = body.expiresIn ?: 3600
                    )
                    Result.Success(Unit)
                } else {
                    // Supabase returns 200 with message "Confirmation email sent" when email confirmation is on
                    Result.Success(Unit)
                }
            } else {
                val errBody = res.errorBody()?.string() ?: "Sign-up failed"
                Result.Error(errBody)
            }
        } catch (e: Exception) {
            Result.Error(e.message ?: "Network error", e)
        }
    }

    suspend fun signIn(email: String, password: String): Result<Unit> {
        return try {
            val res = authService.signIn(SignInRequest(email, password))
            if (res.isSuccessful) {
                val body = res.body()
                if (body?.accessToken != null && body.user != null) {
                    session.saveSession(
                        accessToken  = body.accessToken,
                        refreshToken = body.refreshToken ?: "",
                        userId       = body.user.id,
                        email        = body.user.email ?: email,
                        expiresIn    = body.expiresIn ?: 3600
                    )
                    Result.Success(Unit)
                } else {
                    Result.Error(body?.errorDescription ?: body?.error ?: "Invalid credentials")
                }
            } else {
                Result.Error("Invalid email or password")
            }
        } catch (e: Exception) {
            Result.Error(e.message ?: "Network error", e)
        }
    }

    suspend fun resetPassword(email: String): Result<Unit> {
        return try {
            val res = authService.resetPassword(PasswordResetRequest(email))
            if (res.isSuccessful) Result.Success(Unit)
            else Result.Error("Failed to send reset email")
        } catch (e: Exception) {
            Result.Error(e.message ?: "Network error", e)
        }
    }

    suspend fun signOut(): Result<Unit> {
        return try {
            val bearer = session.bearerToken()
            authService.signOut(bearer)
            session.clearSession()
            Result.Success(Unit)
        } catch (e: Exception) {
            session.clearSession()
            Result.Success(Unit) // Always succeed locally
        }
    }

    suspend fun refreshSession(): Result<Unit> {
        return try {
            val refreshToken = session.getRefreshToken() ?: return Result.Error("No refresh token")
            val res = authService.refreshToken(RefreshTokenRequest(refreshToken))
            if (res.isSuccessful) {
                val body = res.body()
                if (body?.accessToken != null && body.user != null) {
                    session.saveSession(
                        accessToken  = body.accessToken,
                        refreshToken = body.refreshToken ?: refreshToken,
                        userId       = body.user.id,
                        email        = body.user.email ?: "",
                        expiresIn    = body.expiresIn ?: 3600
                    )
                    Result.Success(Unit)
                } else Result.Error("Refresh failed")
            } else Result.Error("Session expired")
        } catch (e: Exception) {
            Result.Error(e.message ?: "Network error", e)
        }
    }

    suspend fun isLoggedIn() = session.isLoggedIn()
    suspend fun getUserEmail() = session.getUserEmail()
}
