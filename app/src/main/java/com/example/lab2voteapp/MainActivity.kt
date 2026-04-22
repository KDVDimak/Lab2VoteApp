package com.example.lab2voteapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.lab2voteapp.ui.theme.Lab2VoteAppTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Lab2VoteAppTheme {
                VoteScreen()
            }
        }
    }
}