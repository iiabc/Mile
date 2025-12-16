package com.hiusers.mile.base

import taboolib.common.LifeCycle
import taboolib.common.platform.Awake

/**
 * Loadable 容器
 * 管理所有注册的 Loadable 实例，提供加载、卸载和重置功能
 *
 * @author Mile
 */
object LoadableContainer : BaseListContainer<Loadable>() {

    /**
     * 注册 Loadable 实例
     * 此方法由 LoadableImpl 自动调用
     *
     * @param loadable Loadable 实例
     */
    fun register(loadable: Loadable) {
        add(loadable)
    }

    /**
     * 加载所有注册的 Loadable
     * 按优先级排序后依次调用 load() 方法
     */
    fun load() {
        getAll().sortedBy { it.priority }.forEach { it.load() }
    }

    /**
     * 卸载所有注册的 Loadable
     * 按倒序调用 unload() 方法
     */
    fun unload() {
        getAll().reversed().forEach { it.unload() }
    }

    /**
     * 重置所有 Loadable
     * 先卸载再加载，用于命令重载等场景
     */
    fun reset() {
        unload()
        load()
    }
}

