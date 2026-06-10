package com.example.booking.event

import androidx.annotation.StringRes

/**
 * view层事件
 */
sealed class ViewEvent {
    //显示加载
    object ShowLoading : ViewEvent()
    //隐藏加载
    object DismissLoading : ViewEvent()
}