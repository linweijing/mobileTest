package com.example.booking.viewmodel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.booking.data.BookingData
import com.example.booking.dataprovider.BookingDataManager
import kotlinx.coroutines.flow.flow

/**
 * mvvm的vm
 */
class BookingViewModel : BaseViewModel() {

    companion object {
        private const val TAG = "BookingViewModel"
    }

    private val _bookingData: MutableLiveData<BookingData> by lazy { MutableLiveData() }
    val bookingData: LiveData<BookingData> = _bookingData

    private val _error: MutableLiveData<Boolean> by lazy { MutableLiveData() }
    val error: LiveData<Boolean> = _error

    private val dataProvider by lazy {
        BookingDataManager()
    }

    fun getBooking(forceRefresh: Boolean, showLoadings: Boolean = false) {
        reqToFlow(
            api = {
                flow {
                    val booking = dataProvider.getBooking(forceRefresh)
                    if (booking == null) {
                        throw IllegalStateException("Get booking failed")
                    }
                    emit(booking)
                }
            },
            onSuccess = {
                Log.d(TAG, "getBooking success: $it")
                _error.postValue(false)
                _bookingData.postValue(it)
            },
            onError = {
                Log.e(TAG, "getBooking error: $it")
                _error.postValue(true)
            },
            enableLoading = showLoadings
        )
    }
}
