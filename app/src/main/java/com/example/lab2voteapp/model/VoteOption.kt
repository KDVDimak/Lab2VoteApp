package com.example.lab2voteapp.model

data class VoteOption(
    val id: Int,
    val title: String,
    val votes: Int = 0
)