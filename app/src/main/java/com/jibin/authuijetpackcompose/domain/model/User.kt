package com.jibin.authuijetpackcompose.domain.model

/**
 * User domain model representing a user in the system
 * Used across the application for user-related operations
 * 
 * @param id Unique identifier for the user
 * @param fullName User's full name
 * @param email User's email address
 */
data class User(
    val id: String = "",
    val fullName: String = "",
    val email: String = ""
)

/**
 * Authentication credentials for login
 * 
 * @param email User's email address
 * @param password User's password
 */
data class LoginCredentials(
    val email: String,
    val password: String
)

/**
 * Registration data for new user signup
 * 
 * @param fullName User's full name
 * @param email User's email address
 * @param password User's chosen password
 */
data class SignupData(
    val fullName: String,
    val email: String,
    val password: String
)