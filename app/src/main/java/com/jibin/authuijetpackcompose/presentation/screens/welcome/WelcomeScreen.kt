package com.jibin.authuijetpackcompose.presentation.screens.welcome

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.jibin.authuijetpackcompose.presentation.components.AuthButton
import com.jibin.authuijetpackcompose.presentation.components.AuthNavigationRow
import com.jibin.authuijetpackcompose.presentation.components.WelcomeLogo
import androidx.compose.material3.Surface
import com.jibin.authuijetpackcompose.presentation.navigation.AuthRoutes
import com.jibin.authuijetpackcompose.ui.theme.AlegreyaFontFamily
import com.jibin.authuijetpackcompose.ui.theme.AlegreyaSansFontFamily
import com.jibin.authuijetpackcompose.utils.StringConstants

/**
 * Welcome screen - First screen users see
 * Features app logo, welcome message, and navigation to login/signup
 * 
 * @param navController Navigation controller for screen transitions
 * @param modifier Optional modifier for customization
 */
@Composable
fun WelcomeScreen(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp)
        ) {
            // Top spacer to push content to center
            Spacer(modifier = Modifier.weight(1f))

            // App logo - main visual element
            WelcomeLogo(
                modifier = Modifier.padding(24.dp)
            )

            // Welcome title
            Text(
                text = StringConstants.WELCOME_TITLE,
                fontSize = 32.sp,
                fontFamily = AlegreyaFontFamily,
                fontWeight = FontWeight(700),
                color = MaterialTheme.colorScheme.onBackground
            )

            // App description/tagline
            Text(
                text = StringConstants.WELCOME_SUBTITLE,
                textAlign = TextAlign.Center,
                fontFamily = AlegreyaSansFontFamily,
                fontSize = 18.sp,
                fontWeight = FontWeight(500),
                color = MaterialTheme.colorScheme.onBackground
            )

            // Bottom spacer to push buttons to bottom
            Spacer(modifier = Modifier.weight(1f))

            // Primary action - Sign in
            AuthButton(
                text = StringConstants.GET_STARTED_BUTTON,
                onClick = { navController.navigate(AuthRoutes.LOGIN) }
            )

            // Secondary action - Sign up navigation
            AuthNavigationRow(
                normalText = StringConstants.DONT_HAVE_ACCOUNT,
                clickableText = StringConstants.SIGN_UP_LINK,
                onClickableTextTap = { navController.navigate(AuthRoutes.SIGNUP) }
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 320, heightDp = 640)
@Composable
fun WelcomeScreenPreview() {
    WelcomeScreen(rememberNavController())
}