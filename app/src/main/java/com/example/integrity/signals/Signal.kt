package com.example.integrity.signals

data class Signal(
    val name: String,
    val detected: Boolean,
    val detail: String,
    val timestampMs: Long
)
