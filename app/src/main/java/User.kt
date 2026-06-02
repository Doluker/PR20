package com.example.pr20

import com.google.firebase.database.IgnoreExtraProperties
import com.google.firebase.database.PropertyName

@IgnoreExtraProperties
data class User(
    @get:PropertyName("age") @set:PropertyName("age") var Age: Int? = null,
    @get:PropertyName("email") @set:PropertyName("email") var Email: String? = null,
    @get:PropertyName("name") @set:PropertyName("name") var Name: String? = null,
    @get:PropertyName("patronymic") @set:PropertyName("patronymic") var Patronymic: String? = null,
    @get:PropertyName("phone") @set:PropertyName("phone") var Phone: Long? = null,
    @get:PropertyName("surname") @set:PropertyName("surname") var Surname: String? = null
)