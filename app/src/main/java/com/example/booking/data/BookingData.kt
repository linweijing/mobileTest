package com.example.booking.data

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

/**
 * booking数据
 */
@Parcelize
data class BookingData(
    val shipReference: String?,
    val shipToken: String?,
    val canIssueTicketChecking: Boolean?,
    val expiryTime: String?,
    val duration: Int?,
    val segments: List<SegmentsData>?
) : Parcelable

/**
 * segmentsData
 */
@Parcelize
data class SegmentsData(
    val id: Int?,
    val originAndDestinationPair: OriginAndDestinationPairData?
) : Parcelable

/**
 * originAndDestinationPair
 */
@Parcelize
data class OriginAndDestinationPairData(
    val destination: CodeData?,
    val destinationCity: String?,
    val origin: CodeData?,
    val originCity: String?
) : Parcelable

/**
 * origin
 */
@Parcelize
data class CodeData(
    val code: String?,
    val displayName: String?,
    val url: String?
) : Parcelable
