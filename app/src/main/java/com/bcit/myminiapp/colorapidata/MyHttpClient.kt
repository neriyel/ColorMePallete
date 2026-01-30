package com.bcit.myminiapp.colorapidata

import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.gson.gson

/**
 * This `val client` is imported in MainActivity.kt, to pass into the ColorSchemeRepo
 */
val client = HttpClient{
    //tell our client to use json
    install(ContentNegotiation){
        gson()
    }
}