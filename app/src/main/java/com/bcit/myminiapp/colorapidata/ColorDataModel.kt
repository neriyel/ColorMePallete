package com.bcit.myminiapp.colorapidata

/**
 * THIS IS OUR DATA MODEL
 * note: the JSON fields and my data model field names all match (no @SerializedName needed)
 */
data class ColorScheme(
    val mode: String,
    val count: Int,
    val colors: List<ColorItem>
)

data class ColorItem(
    val hex: Hex,
    val name: Name
)

data class Hex(val value: String)
data class Name(val value: String)



