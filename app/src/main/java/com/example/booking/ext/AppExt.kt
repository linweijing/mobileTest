package com.example.booking.ext

import kotlinx.coroutines.flow.MutableSharedFlow

/**
 * 应用扩展
 */
typealias SharedFlowEvents<T> = MutableSharedFlow<List<T>>

/**
 * 创建SharedFlowEvents
 */
fun <T> SharedFlowEvents(): SharedFlowEvents<T> {
    return MutableSharedFlow()
}

/**
 * 事件发送
 */
suspend fun <T> SharedFlowEvents<T>.setEvent(vararg values: T) {
    val eventList = values.toList()
    this.emit(eventList)
}