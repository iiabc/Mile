package com.hiusers.mile.kether

import org.bukkit.entity.Player
import taboolib.common.platform.function.adaptCommandSender
import taboolib.common5.Coerce
import taboolib.module.kether.KetherShell
import taboolib.module.kether.ScriptOptions
import taboolib.module.kether.printKetherErrorMessage
import java.util.concurrent.CompletableFuture

/**
 * ActionUtil
 * Kether 脚本执行工具类，全异步实现
 */
object ActionUtil {

    /**
     * 执行 Kether 脚本并返回结果
     * @param script 脚本内容
     * @param vars 变量表
     * @param namespace Kether 命名空间，默认为空列表
     */
    fun Player.runAction(
        script: String,
        vars: Map<String, Any> = emptyMap(),
        namespace: List<String> = emptyList()
    ): CompletableFuture<Any?> {
        if (script.isBlank()) return CompletableFuture.completedFuture(null)
        
        return try {
            KetherShell.eval(
                script,
                ScriptOptions.builder()
                    .sender(adaptCommandSender(this))
                    .vars(vars)
                    .namespace(namespace)
                    .build()
            )
        } catch (ex: Throwable) {
            ex.printKetherErrorMessage()
            CompletableFuture.completedFuture(null)
        }
    }

    /**
     * 执行脚本并获取 Int 结果
     */
    fun Player.intAction(
        script: String,
        vars: Map<String, Any> = emptyMap(),
        namespace: List<String> = emptyList()
    ): CompletableFuture<Int> {
        return runAction(script, vars, namespace)
            .thenApply { Coerce.toInteger(it) }
            .exceptionally { 0 }
    }

    /**
     * 执行脚本并获取 Boolean 结果
     */
    fun Player.booleanAction(
        script: String,
        vars: Map<String, Any> = emptyMap(),
        namespace: List<String> = emptyList()
    ): CompletableFuture<Boolean> {
        return runAction(script, vars, namespace)
            .thenApply { Coerce.toBoolean(it) }
            .exceptionally { false }
    }
    
    /**
     * 执行脚本并获取 String 结果
     */
    fun Player.stringAction(
        script: String,
        vars: Map<String, Any> = emptyMap(),
        namespace: List<String> = emptyList()
    ): CompletableFuture<String> {
        return runAction(script, vars, namespace)
            .thenApply { it?.toString() ?: "" }
            .exceptionally { it.localizedMessage }
    }
}
