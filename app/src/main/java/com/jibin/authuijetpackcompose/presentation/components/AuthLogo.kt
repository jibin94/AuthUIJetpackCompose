package com.jibin.authuijetpackcompose.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.jibin.authuijetpackcompose.R

/**
 * Logo components for different screen layouts
 */

/**
 * Large centered logo for welcome screen
 * Used as the main focal point on the welcome screen
 */
@Composable
fun WelcomeLogo(
    modifier: Modifier = Modifier
) {
    Image(
        painter = painterResource(id = R.drawable.logo),
        contentDescription = "App logo",
        modifier = modifier
            .width(240.dp)
            .height(180.dp),
        contentScale = ContentScale.Fit
    )
}

/**
 * Smaller positioned logo for auth screens (login/signup)
 * Positioned at the top-left with specific styling
 */
@Composable
fun AuthScreenLogo(
    modifier: Modifier = Modifier,
    alignment: Alignment.Horizontal = Alignment.Start
) {
    Image(
        painter = painterResource(id = R.drawable.logo),
        contentDescription = "App logo",
        modifier = modifier
            .padding(top = 54.dp)
            .height(100.dp)
            .offset(x = (-20).dp)
    )
}