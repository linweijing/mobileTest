package com.example.booking.dataprovider.service

/**
 * 获取网络数据服务
 */
interface IBookingService {
    /**
     * 获取booking数据
     */
    suspend fun fetchBookingJson(): String

}