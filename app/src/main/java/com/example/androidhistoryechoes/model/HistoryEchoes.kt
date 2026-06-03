package com.example.androidhistoryechoes.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class HistoryEchoes(
    @SerialName("request_id")
    var requestId: String = "",
    @SerialName("success")
    var success: Boolean = false,
    @SerialName("message")
    var message: String = "",
    @SerialName("code")
    var code: Int = 0,
    @SerialName("data")
    var `data`: List<Data> = listOf(),
    @SerialName("time")
    var time: Int = 0,
    @SerialName("usage")
    var usage: Int = 0
) {
    @Serializable
    data class Data(
        @SerialName("id")
        var id: String = "",
        @SerialName("title")
        var title: String = "",
        @SerialName("year")
        var year: Int = 0,
        @SerialName("month")
        var month: Int = 0,
        @SerialName("day")
        var day: Int = 0,
        @SerialName("monthday")
        var monthday: String = "",
        @SerialName("date")
        var date: String = "",
        @SerialName("desc")
        var desc: String = ""
    )
}