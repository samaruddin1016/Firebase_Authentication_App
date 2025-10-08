package com.sampleproject.app.models

data class OrderData(
    val name: String,
    val address: String,
    val paymentMode: String,
    val paymentStatus: String,
    val orderId: String
)
