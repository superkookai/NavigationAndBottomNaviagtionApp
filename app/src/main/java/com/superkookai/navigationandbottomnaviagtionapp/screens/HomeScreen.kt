package com.superkookai.navigationandbottomnaviagtionapp.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen(
    navigateToProfile: (Int, Boolean) -> Unit,
    navigateToSettings: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Home Screen", fontSize = 40.sp)

        var idText by remember { mutableStateOf("") }
        TextField(value = idText, onValueChange = { idText = it } ,
            label = {Text("Enter ID")})

        var isShowDetails by remember { mutableStateOf(false) }
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Switch(checked = isShowDetails, onCheckedChange = {isShowDetails = it},
                modifier = Modifier.padding(end = 10.dp))
            val isShow = if (isShowDetails) "Yes" else "No"
            Text("Show Details: $isShow")
        }


        Button({
            val id = idText.toInt()
            navigateToProfile(id, isShowDetails)
        }) {
            Text("Go to Profile")
        }
        Button({
            navigateToSettings()
        }) {
            Text("Go to Settings")
        }
    }
}