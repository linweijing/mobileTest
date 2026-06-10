package com.example.booking.ui

import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.booking.R
import com.example.booking.adapter.BookingAdapter
import com.example.booking.databinding.MainLayoutBinding
import com.example.booking.viewmodel.BookingViewModel

class MainActivity : AppCompatActivity() {
    //binding
    private lateinit var binding: MainLayoutBinding
    //booking adapter
    private val adapter by lazy {
        BookingAdapter()
    }
    //vm
    private val viewModel : BookingViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = MainLayoutBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initView()
        initObserve()
    }

    override fun onResume() {
        super.onResume()
        initData()
    }

    /**
     * 初始化view
     */
    private fun initView() {
        binding.recyclerView.apply {
            setHasFixedSize(true)
            setItemViewCacheSize(10)
            setItemAnimator(null)
            isNestedScrollingEnabled = false
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = this@MainActivity.adapter
        }
        binding.refreshLayout.apply {
            setEnableRefresh(true)
            setEnableLoadMore(false)
            setOnRefreshListener {
                viewModel.getBooking(true)
            }
        }
    }

    /**
     * 初始化数据
     */
    private fun initData() {
        viewModel.getBooking(false)
    }

    /**
     * 订阅数据
     */
    private fun initObserve() {
        //booking数据
        viewModel.bookingData.observe(this) {
            binding.refreshLayout.finishRefresh()
            adapter.setList(it.segments)
        }

        //失败监听
        viewModel.error.observe(this) {
            if (it) {
                adapter.setEmptyView(getEmptyView())
            } else {
                adapter.removeEmptyView()
            }
        }

    }

    /**
     * 获取空视图
     */
    private fun getEmptyView(): View {
        val empty= layoutInflater.inflate(
            R.layout.empty_layout,
            binding.recyclerView as ViewGroup,
            false
        )
        return empty
    }


}
