package com.hiusers.mile.util

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import taboolib.library.configuration.ConfigurationSection
import taboolib.module.configuration.Configuration

/**
 * FileUtil
 * 提供优雅的配置文件序列化与反序列化工具
 */
object FileUtil {

    val defaultGson: Gson by lazy {
        GsonProvider.standard
    }

    /**
     * 反序列化 Configuration 到对象
     * @param gson 可选的 Gson 实例
     */
    inline fun <reified T> Configuration.deserialize(gson: Gson = defaultGson): T {
        val map = this.toMap()
        val json = gson.toJson(map)
        return gson.fromJson(json, T::class.java)
    }

    /**
     * 反序列化 Configuration 中指定 Key 的 Section 到对象
     * @param key 配置键路径
     * @param gson 可选的 Gson 实例
     */
    inline fun <reified T> Configuration.deserialize(key: String, gson: Gson = defaultGson): T? {
        val section = this.getConfigurationSection(key) ?: return null
        val map = section.toMap()
        val json = gson.toJson(map)
        return gson.fromJson(json, T::class.java)
    }

    /**
     * 反序列化 ConfigurationSection 到对象
     * @param key 相对路径键
     */
    inline fun <reified T> ConfigurationSection.deserialize(key: String, gson: Gson = defaultGson): T? {
        val section = this.getConfigurationSection(key) ?: return null
        val map = section.toMap()
        val json = gson.toJson(map)
        return gson.fromJson(json, T::class.java)
    }
}
