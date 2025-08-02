package com.example.uas_pemrogramanmobile

data class Message(
    val text: String,
    val isSentByUser: Boolean // true jika pesan dikirim oleh pengguna, false jika diterima
)