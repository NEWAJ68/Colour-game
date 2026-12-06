package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val Context.magicPrefsDataStore: DataStore<Preferences> by preferencesDataStore(name = "magic_pencil_prefs")

data class UserSettings(
    val soundEnabled: Boolean = true,
    val smartSuggestionsEnabled: Boolean = true,
    val highContrastOutlines: Boolean = false,
    val jumboBrushDefault: Boolean = false,
    val reducedMotion: Boolean = false,
    val bonusStars: Int = 0,
    val lastDailyClaimDate: String = "",
    val dailyStreak: Int = 0
) {
    fun canClaimDailyReward(todayKey: String = currentDayKey()): Boolean =
        lastDailyClaimDate != todayKey
}

fun currentDayKey(): String = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())

class SettingsRepository(private val context: Context) {

    private object Keys {
        val SOUND = booleanPreferencesKey("sound_enabled")
        val SUGGESTIONS = booleanPreferencesKey("smart_suggestions")
        val HIGH_CONTRAST = booleanPreferencesKey("high_contrast_outlines")
        val JUMBO_BRUSH = booleanPreferencesKey("jumbo_brush_default")
        val REDUCED_MOTION = booleanPreferencesKey("reduced_motion")
        val BONUS_STARS = intPreferencesKey("bonus_stars")
        val LAST_DAILY_DATE = stringPreferencesKey("last_daily_date")
        val DAILY_STREAK = intPreferencesKey("daily_streak")
    }

    val settingsFlow: Flow<UserSettings> = context.magicPrefsDataStore.data.map { prefs ->
        UserSettings(
            soundEnabled = prefs[Keys.SOUND] ?: true,
            smartSuggestionsEnabled = prefs[Keys.SUGGESTIONS] ?: true,
            highContrastOutlines = prefs[Keys.HIGH_CONTRAST] ?: false,
            jumboBrushDefault = prefs[Keys.JUMBO_BRUSH] ?: false,
            reducedMotion = prefs[Keys.REDUCED_MOTION] ?: false,
            bonusStars = prefs[Keys.BONUS_STARS] ?: 0,
            lastDailyClaimDate = prefs[Keys.LAST_DAILY_DATE] ?: "",
            dailyStreak = prefs[Keys.DAILY_STREAK] ?: 0
        )
    }

    suspend fun setSoundEnabled(enabled: Boolean) {
        context.magicPrefsDataStore.edit { it[Keys.SOUND] = enabled }
    }

    suspend fun setSmartSuggestions(enabled: Boolean) {
        context.magicPrefsDataStore.edit { it[Keys.SUGGESTIONS] = enabled }
    }

    suspend fun setHighContrastOutlines(enabled: Boolean) {
        context.magicPrefsDataStore.edit { it[Keys.HIGH_CONTRAST] = enabled }
    }

    suspend fun setJumboBrushDefault(enabled: Boolean) {
        context.magicPrefsDataStore.edit { it[Keys.JUMBO_BRUSH] = enabled }
    }

    suspend fun setReducedMotion(enabled: Boolean) {
        context.magicPrefsDataStore.edit { it[Keys.REDUCED_MOTION] = enabled }
    }

    suspend fun claimDailyReward(): Boolean {
        val today = currentDayKey()
        var claimedNow = false
        context.magicPrefsDataStore.edit { prefs ->
            if (prefs[Keys.LAST_DAILY_DATE] != today) {
                prefs[Keys.LAST_DAILY_DATE] = today
                prefs[Keys.BONUS_STARS] = (prefs[Keys.BONUS_STARS] ?: 0) + 5
                prefs[Keys.DAILY_STREAK] = (prefs[Keys.DAILY_STREAK] ?: 0) + 1
                claimedNow = true
            }
        }
        return claimedNow
    }

    suspend fun resetRewards() {
        context.magicPrefsDataStore.edit { prefs ->
            prefs[Keys.BONUS_STARS] = 0
            prefs[Keys.LAST_DAILY_DATE] = ""
            prefs[Keys.DAILY_STREAK] = 0
        }
    }
}
