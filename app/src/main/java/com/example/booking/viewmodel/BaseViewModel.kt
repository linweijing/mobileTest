package com.example.booking.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.booking.event.ViewEvent
import com.example.booking.ext.SharedFlowEvents
import com.example.booking.ext.setEvent
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch

open class BaseViewModel : ViewModel() {

    // view事件
    private val _viewEvent: SharedFlowEvents<ViewEvent> = SharedFlowEvents()
    // 提供外部订阅
    val viewEvent = _viewEvent.asSharedFlow()


    /**
     * 网络请求封装
     */
    fun <T> BaseViewModel.reqToFlow(
        api: suspend() -> Flow<T>,
        onSuccess: (T) -> Unit = {},
        onError:(T:Throwable)->Unit = {},
        enableLoading: Boolean = false
    ): Job {
        return viewModelScope.launch {
            runCatching {
                api()
            }.onSuccess {
                it.onStart {
                    if (enableLoading) {
                        _viewEvent.setEvent(ViewEvent.ShowLoading)
                    }
                }.onCompletion {
                    if (enableLoading) {
                        _viewEvent.setEvent(ViewEvent.DismissLoading)
                    }
                }.catch {
                    onError(it)
                }.collect {
                    onSuccess(it)
                }
            }
        }
    }


}