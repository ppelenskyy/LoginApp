package com.example.loginapp.model

import java.io.Serializable

open class UserAPP (
    var mail: String,
    var pass: String,
    var age: Int = 0,
    var gender: String? = null,
    var name: String? = null
) : Serializable {
    override fun toString(): String {
        return mail
    }
}