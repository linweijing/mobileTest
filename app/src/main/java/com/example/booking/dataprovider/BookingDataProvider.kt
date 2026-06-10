package com.example.booking.dataprovider

import com.example.booking.data.BookingData

/**
 * 对外提供的数据接口
 */
interface BookingDataProvider {

    /**
     * 获取booking数据
     * @param forceRefresh 是否强制刷新, 否则使用缓存，缓存无效再请求service
     */
    suspend fun getBooking(forceRefresh: Boolean = false): BookingData?

}