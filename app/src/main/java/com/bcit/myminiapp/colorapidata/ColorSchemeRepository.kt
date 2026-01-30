package com.bcit.myminiapp.colorapidata

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.google.gson.Gson
import com.google.gson.JsonObject
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Note fetchColorScheme() switches to the Dispatchers.IO thread because it automatically
 * inherits the dispatcher of their parent (itc the main thread? which is bad).
 *
 * You could do ``` coroutineScope {
 *                         return async{ ... fetch logic ... }.await()
 *                         }```
 * BUT ``` return withContext(Dispatchers.IO) { ... fetch logic ... }``` does the same.
 *
 * Advanced note: Why not just launch with Dispatchers.IO instead? ie why not:
 * ```coroutineScope.launch(Dispatchers.IO) {...}```
 * Because that pushes the IO responsibility to the CALLER, not the SUSPEND fxn
 * 1. This still works but every caller (coroutine) needs to remember which Dispatcher to use
 *      in the launch declaration.
 */
class ColorSchemeRepository(private val httpClient: HttpClient) {

    /**
     * Returns a ColorScheme
     */
    suspend fun fetchColorScheme(seed: String, mode: String, count: Int): ColorScheme {
        return withContext(Dispatchers.IO) {
            val response =
                httpClient.get("${BASE_URL}scheme?hex=$seed&format=json&mode=$mode&count=$count")
            val json = response.body<JsonObject>().toString()

            Gson().fromJson(json, ColorScheme::class.java)
        }
    }
}

class ColorSchemeState(private val repository: ColorSchemeRepository) {

    var colorScheme by mutableStateOf<ColorScheme?>(null)

    suspend fun fetchColorScheme(seed: String, mode: String, count: Int): ColorScheme {
        return repository.fetchColorScheme(seed, mode, count)
    }

    // Note: this fxn is not really state related (helper fxn)
    fun extractColorsFromScheme(colorScheme: ColorScheme): List<ColorItem> {
        return colorScheme.colors.map { color ->
            ColorItem(
                hex = Hex(color.hex.value),
                name = Name(color.name.value)
            )
        }
    }
}