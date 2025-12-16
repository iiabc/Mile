package com.hiusers.mile.base

/**
 * 基础容器类
 * 提供基于 Map 的键值对存储功能
 *
 * @author Mile
 */
abstract class BaseContainer<T> {

    // 使用 MutableMap 存储数据，子类无需重复定义
    private val map = mutableMapOf<String, T>()

    /**
     * 插入元素
     */
    fun put(key: String, value: T) {
        map[key] = value
    }

    /**
     * 获取元素
     */
    fun get(key: String): T? {
        return map[key]
    }

    /**
     * 清空容器
     */
    fun clear() {
        map.clear()
    }

    /**
     * 获取所有的 keys
     */
    fun keys(): Set<String> {
        return map.keys
    }

    /**
     * 获取所有的 values
     */
    fun values(): Collection<T> {
        return map.values
    }

    /**
     * 获取所有键值对
     */
    fun getAll(): Map<String, T> {
        return map
    }
}

