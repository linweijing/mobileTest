package com.example.booking.utils

import android.util.Log
import com.google.gson.GsonBuilder
import java.lang.reflect.Type

/**
 * json工具类
 */
object JsonUtils {

    private val gsonJson = GsonJsonImpl()

    /**
     * 转成json
     */
    fun toJson(obj: Any): String {
        return gsonJson.toJson(obj)
    }

    /**
     * 转成对象
     */
    fun <T> fromJson(jsonStr: String?, clazz: Class<T>): T? {
        return gsonJson.fromJson(jsonStr, clazz)
    }

    /**
     * 转成对象
     */
    fun <T>  fromJson(json: String?, typeOfT: Type): T? {
        return gsonJson.fromJson(json, typeOfT)
    }
}

internal interface JsonInterface {
    /**
     * 对象转JSON字符串
     */
    fun toJson(obj: Any): String

    /**
     * JSON字符串转对象
     */
    fun <T> fromJson(json: String?, clazz: Class<T>): T?
    /**
     * 带泛型的反序列化
     */
    fun <T> fromJson(json: String?, type: Type): T?
}

/**
 * Gson实现
 */
internal class GsonJsonImpl: JsonInterface {
    private val gson by lazy {
        GsonBuilder().disableHtmlEscaping().create()
    }

    /**
     * 转成json
     */
    override fun toJson(obj: Any): String {
        return gson.toJson(obj)
    }

    /**
     * 转成对象
     */
    override fun <T> fromJson(json: String?, clazz: Class<T>): T? {
        try {
            if (json.isNullOrEmpty()) {
                return null
            }
            return gson.fromJson(json, clazz)
        } catch (e: Exception) {
            Log.e("JsonUtils", "fromJson error: $e")
        }
        return null
    }

    /**
     * 转成对象
     */
    override fun <T> fromJson(json: String?, typeOfT: Type): T? {
        try {
            return gson.fromJson(json, typeOfT)
        } catch (e: Exception) {
            Log.e("JsonUtils", "fromJson error: $e")
        }
        return null
    }

}
