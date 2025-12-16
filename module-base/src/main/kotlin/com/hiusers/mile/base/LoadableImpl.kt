package com.hiusers.mile.base

import taboolib.common.LifeCycle
import taboolib.common.inject.ClassVisitor
import taboolib.common.platform.Awake
import taboolib.library.reflex.ReflexClass

/**
 * 自动扫描 Register 注解并注册 Loadable
 */
open class LoadableImpl : ClassVisitor(1) {

    override fun getLifeCycle(): LifeCycle {
        return LifeCycle.LOAD
    }

    override fun visitStart(clazz: ReflexClass) {
        if (clazz.hasAnnotation(Register::class.java)) {
            val instance = clazz.getInstance()
            if (instance is Loadable) {
                LoadableContainer.register(instance)
            }
        }
    }
    
}
