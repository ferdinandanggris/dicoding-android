package com.example.blogpost.data.local.dao

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class PostDao(
    val title: String,
    val writer: String,
    val date: String,
    val description: String,
    val image : Int
) : Parcelable

