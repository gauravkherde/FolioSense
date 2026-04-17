package com.portfoliocompass.utils

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "session")

@Singleton
class SessionManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    companion object {
        private val KEY_ACCESS_TOKEN  = stringPreferencesKey("access_token")
        private val KEY_REFRESH_TOKEN = stringPreferencesKey("refresh_token")
        private val KEY_USER_ID       = stringPreferencesKey("user_id")
        private val KEY_USER_EMAIL    = stringPreferencesKey("user_email")
        private val KEY_EXPIRES_AT    = longPreferencesKey("expires_at")
    }

    /** Save session after successful login / signup. */
    suspend fun saveSession(
        accessToken: String,
        refreshToken: String,
        userId: String,
        email: String,
        expiresIn: Long
    ) {
        context.dataStore.edit { prefs ->
            prefs[KEY_ACCESS_TOKEN]  = accessToken
            prefs[KEY_REFRESH_TOKEN] = refreshToken
            prefs[KEY_USER_ID]       = userId
            prefs[KEY_USER_EMAIL]    = email
            prefs[KEY_EXPIRES_AT]    = System.currentTimeMillis() + (expiresIn * 1000)
        }
    }

    suspend fun clearSession() {
        context.dataStore.edit { it.clear() }
    }

    val accessTokenFlow: Flow<String?> = context.dataStore.data.map { it[KEY_ACCESS_TOKEN] }
    val userIdFlow:      Flow<String?> = context.dataStore.data.map { it[KEY_USER_ID] }
    val userEmailFlow:   Flow<String?> = context.dataStore.data.map { it[KEY_USER_EMAIL] }

    suspend fun getAccessToken():  String? = context.dataStore.data.first()[KEY_ACCESS_TOKEN]
    suspend fun getRefreshToken(): String? = context.dataStore.data.first()[KEY_REFRESH_TOKEN]
    suspend fun getUserId():       String? = context.dataStore.data.first()[KEY_USER_ID]
    suspend fun getUserEmail():    String? = context.dataStore.data.first()[KEY_USER_EMAIL]
    suspend fun getExpiresAt():    Long    = context.dataStore.data.first()[KEY_EXPIRES_AT] ?: 0L

    suspend fun isLoggedIn(): Boolean {
        val token = getAccessToken()
        return !token.isNullOrBlank()
    }

    /** Returns "Bearer <token>" header value. */
    suspend fun bearerToken(): String = "Bearer ${getAccessToken()}"

    /** True if access token will expire within 5 minutes. */
    suspend fun isTokenExpiringSoon(): Boolean {
        val expiresAt = getExpiresAt()
        return System.currentTimeMillis() > (expiresAt - 5 * 60 * 1000)
    }
}
