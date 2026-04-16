package com.example.bottomnavbar.screens

import android.app.Notification
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bottomnavbar.R
import androidx.compose.foundation.*

@Preview
@Composable
fun NotificationScreen(modifier: Modifier = Modifier) {
    val scrollState = rememberScrollState()
    Column(
        modifier = modifier.fillMaxSize().
        background(Color(0xFFFFDFBA)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.img),
            contentDescription = "Notification Image",
            modifier = Modifier.size(200.dp).padding(bottom = 20.dp)
        )
        Text(
            text = (stringResource(R.string.texto_notification)),
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White)
    }
}