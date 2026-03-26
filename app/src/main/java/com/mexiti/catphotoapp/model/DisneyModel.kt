package com.mexiti.catphotoapp.model

import kotlinx.serialization.Serializable

@Serializable
data class DisneyCharacter(
    val _id: Int,
    val imageUrl: String? = null,
    val name: String? = null
)

@Serializable
data class DisneyResponse(
    val data: List<DisneyCharacter>
)
