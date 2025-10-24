package com.jibin.authuijetpackcompose.presentation.screens.login

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController

import com.jibin.authuijetpackcompose.presentation.components.AuthButton
import com.jibin.authuijetpackcompose.presentation.components.AuthNavigationRow

import com.jibin.authuijetpackcompose.presentation.components.AuthTextField
import com.jibin.authuijetpackcompose.presentation.navigation.AuthRoutes
import com.jibin.authuijetpackcompose.ui.theme.AlegreyaFontFamily
import com.jibin.authuijetpackcompose.ui.theme.AlegreyaSansFontFamily
import com.jibin.authuijetpackcompose.utils.ValidationUtils
import com.jibin.authuijetpackcompose.utils.StringConstants

/**
 * Login screen - Allows existing users to sign in
 * Features email/password input fields and navigation to signup
 * 
 * @param navController Navigation controller for screen transitions
 * @param modifier Optional modifier for customization
 */
@Composable
fun LoginScreen(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    // State management for form fields
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var emailError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }
    
    // Validate fields on change
    fun validateEmail() {
        emailError = if (email.isNotBlank() && !ValidationUtils.isValidEmail(email)) {
            StringConstants.INVALID_EMAIL
        } else null
    }
    
    fun validatePassword() {
        passwordError = if (password.isNotBlank() && !ValidationUtils.isValidPassword(password)) {
            StringConstants.INVALID_PASSWORD
        } else null
    }

    Surface(
        color = MaterialTheme.colorScheme.background,
        modifier = modifier.fillMaxSize()
    ) {
        Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp)
                    .padding(top = 34.dp)
            ) {


                // Screen title
                Text(
                    text = StringConstants.SIGN_IN_TITLE,
                    style = TextStyle(
                        fontSize = 28.sp,
                        fontFamily = AlegreyaFontFamily,
                        fontWeight = FontWeight(500),
                        color = MaterialTheme.colorScheme.onBackground
                    ),
                    modifier = Modifier.align(Alignment.Start)
                )

                // Screen description
                Text(
                    text = StringConstants.SIGN_IN_SUBTITLE,
                    style = TextStyle(
                        fontSize = 20.sp,
                        fontFamily = AlegreyaSansFontFamily,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
                    ),
                    modifier = Modifier
                        .align(Alignment.Start)
                        .padding(bottom = 24.dp)
                )

                // Email input field
                AuthTextField(
                    value = email,
                    onValueChange = { 
                        email = it
                        validateEmail()
                    },
                    hint = StringConstants.EMAIL_HINT,
                    keyboardType = KeyboardType.Email,
                    errorMessage = emailError
                )

                // Password input field
                AuthTextField(
                    value = password,
                    onValueChange = { 
                        password = it
                        validatePassword()
                    },
                    hint = StringConstants.PASSWORD_HINT,
                    isPassword = true,
                    errorMessage = passwordError
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Sign in button
                AuthButton(
                    text = StringConstants.SIGN_IN_BUTTON,
                    onClick = {
                        validateEmail()
                        validatePassword()
                        if (ValidationUtils.isValidLoginForm(email, password)) {
                            // TODO: Implement login logic
                        }
                    },
                    enabled = ValidationUtils.isValidLoginForm(email, password) && emailError == null && passwordError == null
                )

                // Navigation to signup screen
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
fun LoginScreenPreview() {
    LoginScreen(rememberNavController())
}