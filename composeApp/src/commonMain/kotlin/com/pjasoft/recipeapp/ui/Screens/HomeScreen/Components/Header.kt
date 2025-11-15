package com.pjasoft.recipeapp.ui.Screens.HomeScreen.Components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun Header(userName: String, onLogout: () -> Unit){
    val colors = MaterialTheme.colorScheme
    Row (
        modifier = Modifier
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ){
        Column(
            modifier = Modifier
                .weight(1f)
        ) {
            Text(
                text = "Hola",
                fontWeight = FontWeight.Normal,
                color = colors.onSurface
            )
            Text(
                text = userName,
                fontWeight = FontWeight.Bold,
                color = colors.onSurface
            )
        }// fin del column
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(colors.primary.copy(alpha = 0.25f)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = userName.first().toString(),
                color = colors.primary
            )
        }//fin del box
        Spacer(
            modifier = Modifier.width(10.dp)
        )
        IconButton(
            onClick = onLogout
        ){
            Icon(
                imageVector = Icons.Default.Logout,
                contentDescription = null,
                tint = colors.primary
            )
        }
    }
}
