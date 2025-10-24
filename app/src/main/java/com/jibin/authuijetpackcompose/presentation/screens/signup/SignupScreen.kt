package com.jibin.authuijetpackcompose.presentation.screens.signup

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
 * Signup screen - Allows new users to create an account
 * Features name, email, and password input fields with navigation to login
 * 
 * @param navController Navigation controller for screen transitions
 * @param modifier Optional modifier for customization
 */
@Composable
fun SignupScreen(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    // State management for form fields
    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var nameError by remember { mutableStateOf<String?>(null) }
    var emailError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }
    
    // Validate fields on change
    fun validateName() {
        nameError = if (fullName.isNotBlank() && !ValidationUtils.isValidFullName(fullName)) {
            StringConstants.INVALID_NAME
        } else null
    }
    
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
                    text = StringConstants.SIGN_UP_TITLE,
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
                    text = StringConstants.SIGN_UP_SUBTITLE,
                    style = TextStyle(
                        fontSize = 20.sp,
                        fontFamily = AlegreyaSansFontFamily,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
                    ),
                    modifier = Modifier
                        .align(Alignment.Start)
                        .padding(bottom = 24.dp)
                )

                // Full name input field
                AuthTextField(
                    value = fullName,
                    onValueChange = { 
                        fullName = it
                        validateName()
                    },
                    hint = StringConstants.FULL_NAME_HINT,
                    keyboardType = KeyboardType.Text,
                    errorMessage = nameError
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

                // Sign up button
                AuthButton(
                    text = StringConstants.SIGN_UP_BUTTON,
                    onClick = {
                        validateName()
                        validateEmail()
                        validatePassword()
                        if (ValidationUtils.isValidSignupForm(fullName, email, password)) {
                            // TODO: Implement signup logic
                        }
                    },
                    enabled = ValidationUtils.isValidSignupForm(fullName, email, password) && nameError == null && emailError == null && passwordError == null
                )

                // Navigation to login screen
                AuthNavigationRow(
                    normalText = StringConstants.ALREADY_HAVE_ACCOUNT,
                    clickableText = StringConstants.SIGN_IN_LINK,
                    onClickableTextTap = { navController.navigate(AuthRoutes.LOGIN) }
                )
        }
    }
}

@Preview(showBackground = true, widthDp = 320, heightDp = 640)
@Composable
fun SignupScreenPreview() {
    SignupScreen(rememberNavController())
}