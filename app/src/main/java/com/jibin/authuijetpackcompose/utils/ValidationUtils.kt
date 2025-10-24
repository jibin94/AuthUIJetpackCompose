package com.jibin.authuijetpackcompose.utils

import android.util.Patterns

/**
 * Utility object for form validation
 * Contains common validation functions used across auth screens
 */
object ValidationUtils {
    
    /**
     * Validates email format using Android's built-in pattern matcher
     * 
     * @param email Email string to validate
     * @return true if email format is valid, false otherwise
     */
    fun isValidEmail(email: String): Boolean {
        return email.isNotBlank() && Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }
    
    /**
     * Validates password strength
     * Currently checks for minimum length, can be extended for complexity
     * 
     * @param password Password string to validate
     * @return true if password meets requirements, false otherwise
     */
    fun isValidPassword(password: String): Boolean {
        return password.length >= 6 // Minimum 6 characters
    }
    
    /**
     * Validates full name format
     * Checks for non-empty string with reasonable length
     * 
     * @param fullName Full name string to validate
     * @return true if name is valid, false otherwise
     */
    fun isValidFullName(fullName: String): Boolean {
        return fullName.isNotBlank() && fullName.trim().length >= 2
    }
    
    /**
     * Validates complete login form
     * 
     * @param email Email to validate
     * @param password Password to validate
     * @return true if both fields are valid, false otherwise
     */
    fun isValidLoginForm(email: String, password: String): Boolean {
        return isValidEmail(email) && isValidPassword(password)
    }
    
    /**
     * Validates complete signup form
     * 
     * @param fullName Full name to validate
     * @param email Email to validate
     * @param password Password to validate
     * @return true if all fields are valid, false otherwise
     */
    fun isValidSignupForm(fullName: String, email: String, password: String): Boolean {
        return isValidFullName(fullName) && isValidEmail(email) && isValidPassword(password)
    }
}