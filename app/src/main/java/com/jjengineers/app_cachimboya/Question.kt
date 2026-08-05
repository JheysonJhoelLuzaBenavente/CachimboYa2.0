package com.jjengineers.app_cachimboya

data class Question(
    val text: String,
    val options: List<String>,
    val correctAnswer: String,
    val subject: String,
    val imageResId: Int? = null
)