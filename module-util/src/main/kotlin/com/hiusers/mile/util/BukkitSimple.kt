package com.hiusers.mile.util

import org.bukkit.entity.Player
import taboolib.common.platform.ProxyCommandSender
import taboolib.common.platform.command.CommandContext
import taboolib.common.platform.command.player
import taboolib.module.lang.sendLang

/**
 * Bukkit 简单工具类
 * 提供命令相关的便捷方法
 *
 * @author Mile
 */
object BukkitSimple {

    /**
     * 扩展函数：在命令上下文中安全执行玩家操作
     * 如果玩家不在线，会发送语言文件中的错误消息
     *
     * @param context 命令上下文
     * @param action 要在玩家上执行的操作
     */
    fun ProxyCommandSender.runWithPlayer(
        context: CommandContext<ProxyCommandSender>,
        action: Player.() -> Unit
    ) {
        val proxyPlayer = context.player("player")
        val player = proxyPlayer.castSafely<Player>()
        player?.action() ?: sendLang("player_not_online", proxyPlayer.name)
    }

    /**
     * 在命令上下文中安全获取玩家操作的结果列表
     * 用于命令补全等场景
     *
     * @param context 命令上下文
     * @param action 要在玩家上执行的操作，返回字符串列表
     * @return 操作结果列表，如果玩家不在线则返回空列表
     */
    fun runWithPlayer(
        context: CommandContext<ProxyCommandSender>,
        action: Player.() -> List<String>?
    ): List<String> {
        val proxyPlayer = context.player("player")
        val player = proxyPlayer.castSafely<Player>()
        return player?.action() ?: listOf()
    }
}
