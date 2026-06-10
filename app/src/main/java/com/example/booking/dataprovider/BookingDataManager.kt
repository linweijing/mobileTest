package com.example.booking.dataprovider

import com.example.booking.data.BookingData
import com.example.booking.dataprovider.cache.BookingDataStoreCache
import com.example.booking.dataprovider.service.MockBookingService
import com.example.booking.utils.JsonUtils
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class BookingDataManager : BookingDataProvider {

    /**
     * 获取booking数据
     */
    private val service by lazy {
        MockBookingService()
    }

    /**
     * 获取缓存
     */
    private val cache by lazy {
        BookingDataStoreCache()
    }

    /**
     * 获取booking数据
     */
    override suspend fun getBooking(forceRefresh: Boolean): BookingData? {
        return withContext(Dispatchers.IO) {
            //先获取缓存
            val cachedJson = cache.getBookingJson()
            //解析缓存
            val cachedBooking = parseBooking(cachedJson)
            //如果缓存有效，并且用户没有刷新
            if (!forceRefresh && cachedBooking != null && isBookingValid(cachedBooking)) {
                return@withContext cachedBooking
            }

            runCatching {
                val serviceJson = service.fetchBookingJson() //获取网络数据
                val serviceBooking = parseBooking(serviceJson) //解析网络数据
                //保存网络数据
                if (serviceBooking != null && isBookingValid(serviceBooking)) {
                    cache.saveBooking(serviceJson)
                    serviceBooking
                } else {
                    getValidCache(cachedBooking)
                }
            }.getOrElse {
                getValidCache(cachedBooking)
            }
        }
    }

    /**
     * 获取有效缓存
     */
    private fun getValidCache(cachedBooking: BookingData?): BookingData? {
        return cachedBooking?.takeIf { isBookingValid(it) }
    }

    /**
     * 判断booking数据是否有效
     */
    private fun isBookingValid(bookingData: BookingData): Boolean {
        val expiryTime = bookingData.expiryTime?.toLongOrNull() ?: return false
        return nowSeconds() < expiryTime
    }

    /**
     * 解析booking数据
     */
    private fun parseBooking(json: String?): BookingData? {
        return JsonUtils.fromJson(json, BookingData::class.java)
    }

    /**
     * 获取当前时间戳
     * 单位秒
     */
    private fun nowSeconds(): Long {
        return System.currentTimeMillis() / 1000
    }
}
