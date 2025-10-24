package com.jibin.authuijetpackcompose.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jibin.authuijetpackcompose.ui.theme.AlegreyaSansFontFamily

/**
 * Reusable navigation row component for switching between auth screens
 * Used for "Don't have account?" and "Already have account?" links
 * 
 * @param normalText Regular text to display
 * @param clickableText Clickable text that triggers navigation
 * @param onClickableTextTap Callback when clickable text is tapped
 * @param modifier Optional modifier for customization
 */
@Composable
fun AuthNavigationRow(
    normalText: String,
    clickableText: String,
    onClickableTextTap: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.padding(top = 12.dp, bottom = 52.dp)
    ) {
        Text(
            text = normalText,
            style = TextStyle(
                fontSize = 18.sp,
                fontFamily = AlegreyaSansFontFamily,
                color = Color(0xFF1B5E20)
            )
        )

        Text(
            text = clickableText,
            style = TextStyle(
                fontSize = 18.sp,
                fontFamily = AlegreyaSansFontFamily,
                fontWeight = FontWeight(800),
                color = Color(0xFF2E7D32)
            ),
            modifier = Modifier.clickable { onClickableTextTap() }
        )
    }
}