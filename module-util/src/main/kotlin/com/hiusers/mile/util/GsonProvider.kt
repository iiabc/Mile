package com.hiusers.mile.util

import com.google.gson.Gson
import com.google.gson.GsonBuilder

object GsonProvider {
    
    val standard: Gson by lazy {
        GsonBuilder()
            .disableHtmlEscaping()
            .serializeNulls()
            .create()
    }
}
