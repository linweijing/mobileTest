package com.example.booking.dataprovider.cache

/**
 * 缓存数据接口
 */
interface IBookingLocalCache {

    /**
     * 读取缓存的JSON数据
     */
    suspend fun getBookingJson(): String?

    /**
     * 保存缓存的JSON数据
     */
    suspend fun saveBooking(json: String)

    /**
     * 清空缓存
     */
    suspend fun clear()

}