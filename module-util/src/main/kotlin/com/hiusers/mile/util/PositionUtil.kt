package com.hiusers.mile.util

import org.bukkit.entity.Entity
import taboolib.module.nms.MinecraftVersion.major

/**
 * 位置工具类
 * 提供位置和实体相关的工具方法
 *
 * @author Mile
 */
object PositionUtil {

    /**
     * 将角度转换为 Minecraft 内部旋转值
     *
     * @return 旋转结果
     */
    fun Float.rotate(): Float {
        return this * 256.0F / 360.0F
    }

    /**
     * 计算两个实体之间的距离
     *
     * @param entity 其它实体
     * @return 两实体间距离，如果当前实体为 null 则返回 0.0
     */
    fun Entity?.distancePos(entity: Entity): Double {
        this ?: return 0.0
        if (major <= 5) {
            return location.distance(entity.location)
        }
        return boundingBox.max.distance(entity.boundingBox.max)
    }
}
