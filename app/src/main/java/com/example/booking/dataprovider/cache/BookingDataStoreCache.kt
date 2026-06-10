package com.example.booking.dataprovider.cache

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.booking.BookingApplication
import kotlinx.coroutines.flow.first

/**
 * 缓存数据的dataStore
 */
private val Context.bookingDataStore: DataStore<Preferences> by preferencesDataStore(
    name = BookingDataStoreCache.BOOKING_DATA_STORE_KEY
)

/**
 * 缓存数据实现
 * IBookingLocalCache接口实现
 */
class BookingDataStoreCache(
    private val context: Context = BookingApplication.appContext
) : IBookingLocalCache {

    companion object {
        // json key
        private val KEY_BOOKING_JSON = stringPreferencesKey("booking_json")
        // dataStore key
        const val BOOKING_DATA_STORE_KEY = "booking_cache"
    }

    override suspend fun getBookingJson(): String? {
        return context.bookingDataStore.data.first()[KEY_BOOKING_JSON]
    }

    override suspend fun saveBooking(json: String) {
        context.bookingDataStore.edit { preferences ->
            preferences[KEY_BOOKING_JSON] = json
        }
    }

    override suspend fun clear() {
        context.bookingDataStore.edit { preferences ->
            preferences.remove(KEY_BOOKING_JSON)
        }
    }
}
