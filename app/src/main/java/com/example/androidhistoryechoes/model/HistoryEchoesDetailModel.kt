package com.example.androidhistoryechoes.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class HistoryEchoesDetailModel(
    @SerialName("request_id")
    var requestId: String = "",
    @SerialName("success")
    var success: Boolean = false,
    @SerialName("message")
    var message: String = "",
    @SerialName("code")
    var code: Int = 0,
    @SerialName("data")
    var `data`: Data = Data(),
    @SerialName("time")
    var time: Int = 0,
    @SerialName("usage")
    var usage: Int = 0
) {
    @Serializable
    data class Data(
        @SerialName("date")
        var date: String = "",
        @SerialName("monthday")
        var monthday: String = "",
        @SerialName("title")
        var title: String = "",
        @SerialName("content")
        var content: String = "",
        @SerialName("day")
        var day: Int = 0,
        @SerialName("id")
        var id: String = "",
        @SerialName("month")
        var month: Int = 0,
        @SerialName("year")
        var year: Int = 0,
        @SerialName("desc")
        var desc: String = ""
    )
}