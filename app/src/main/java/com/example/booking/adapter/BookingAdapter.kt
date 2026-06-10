package com.example.booking.adapter

import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.example.booking.R
import com.example.booking.data.BookingData
import com.example.booking.data.SegmentsData

/**
 * 列表适配器实现
 */
class BookingAdapter : BaseQuickAdapter<SegmentsData, BaseViewHolder>(R.layout.booking_item_layout) {
    override fun convert(holder: BaseViewHolder, item: SegmentsData) {
        holder.setText(R.id.tvId, "id: ${item.id}")
        holder.setText(R.id.tvDestinationCity, "destinationCity: ${item.originAndDestinationPair?.destinationCity}")
        holder.setText(R.id.tvOriginCity, "originCity: ${item.originAndDestinationPair?.originCity}")
        holder.setText(R.id.tvDesCode, "destination code: ${item.originAndDestinationPair?.destination?.code}")
        holder.setText(R.id.tvDesName, "destination displayName: ${item.originAndDestinationPair?.destination?.displayName}")
        holder.setText(R.id.tvDesUrl, "destination url: ${item.originAndDestinationPair?.destination?.url}")
        holder.setText(R.id.tvOriginCode, "origin code: ${item.originAndDestinationPair?.origin?.code}")
        holder.setText(R.id.tvOriginName, "origin displayName: ${item.originAndDestinationPair?.origin?.displayName}")
        holder.setText(R.id.tvOriginName, "origin url: ${item.originAndDestinationPair?.origin?.url}")
    }
}