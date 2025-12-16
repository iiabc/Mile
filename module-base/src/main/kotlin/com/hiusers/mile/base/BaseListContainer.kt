package com.hiusers.mile.base

/**
 * 基础列表容器类
 * 提供基于 List 的存储功能
 *
 * @author Mile
 */
abstract class BaseListContainer<T> {

    private val list: MutableList<T> = mutableListOf()

    /**
     * 添加元素
     */
    fun add(value: T) {
        list.add(value)
    }

    /**
     * 清空容器
     */
    open fun clear() {
        list.clear()
    }

    /**
     * 获取列表（可变）
     */
    fun getList(): MutableList<T> {
        return list
    }

    /**
     * 获取所有元素（不可变）
     */
    fun getAll(): List<T> {
        return list
    }
}

