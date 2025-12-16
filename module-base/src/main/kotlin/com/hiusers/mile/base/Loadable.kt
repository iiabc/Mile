package com.hiusers.mile.base

import taboolib.common.LifeCycle

/**
 * 自动加载接口
 * 实现此接口并配合 @Register 注解可实现自动生命周期管理
 */
interface Loadable {
    
    /**
     * 加载时机
     */
    val lifeCycle: LifeCycle
        get() = LifeCycle.ENABLE

    /**
     * 加载优先级 (越小越先加载)
     */
    val priority: Int
        get() = 0

    /**
     * 模块加载时调用
     */
    fun load() {}
    
    /**
     * 模块卸载时调用
     */
    fun unload() {}
}

