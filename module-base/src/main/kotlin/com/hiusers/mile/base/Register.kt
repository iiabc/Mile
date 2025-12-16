package com.hiusers.mile.base

/**
 * 自动注册标记
 * 标记在 Loadable 实现类上，该类将被自动扫描并注册
 */
@Target(AnnotationTarget.CLASS)
@Retention(AnnotationRetention.RUNTIME)
annotation class Register

