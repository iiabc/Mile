package com.hiusers.mile.util

import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.util.Vector
import taboolib.common.platform.function.warning
import taboolib.common5.Coerce
import taboolib.module.navigation.BoundingBox
import java.lang.Double.max
import java.lang.Double.min

/**
 * 区域推断类
 * 用于判断位置是否在指定区域内
 *
 * 支持三种区域格式：
 * - Area: world 0 0 0 > 10 10 10 (矩形区域)
 * - Range: world 0 0 0 ~ 10 (球形区域)
 * - Single: world 0 0 0 & 1 1 1 & 2 2 2 (多个单点)
 *
 * @author Mile
 * @since 基于 Chemdah 的 InferArea
 */
abstract class InferArea(val source: String, val noWorld: Boolean) {

    /**
     * 判断 Vector 是否在区域内
     */
    fun inside(vector: Vector): Boolean {
        return inside(vector.toLocation(Bukkit.getWorlds()[0]))
    }

    /**
     * 判断 Location 是否在区域内
     */
    abstract fun inside(location: Location): Boolean

    /**
     * 矩形区域
     * 格式: world 0 0 0 > 10 10 10
     */
    class Area(source: String, noWorld: Boolean) : InferArea(source, noWorld) {

        val world: String
        val box: BoundingBox

        init {
            val index = if (noWorld) 0 else 1
            val args = source.split(" ")
            world = args[0]
            val x1 = Coerce.toDouble(args[index + 0])
            val y1 = Coerce.toDouble(args[index + 1])
            val z1 = Coerce.toDouble(args[index + 2])
            val x2 = Coerce.toDouble(args[index + 4])
            val y2 = Coerce.toDouble(args[index + 5])
            val z2 = Coerce.toDouble(args[index + 6])
            box = BoundingBox(min(x1, x2), min(y1, y2), min(z1, z2), max(x1, x2), max(y1, y2), max(z1, z2))
        }

        override fun inside(location: Location): Boolean {
            // 检查世界是否已加载，防止世界卸载时抛出异常
            val locationWorldName = if (location.isWorldLoaded) location.world?.name else null
            return (noWorld || world == locationWorldName) && box.contains(location.x, location.y, location.z)
        }
    }

    /**
     * 球形区域
     * 格式: world 0 0 0 ~ 10
     */
    class Range(source: String, noWorld: Boolean) : InferArea(source, noWorld) {

        val position: Location
        val r: Double

        init {
            val args = source.split(" ")
            if (noWorld) {
                r = Coerce.toDouble(args[4])
                position = Location(Bukkit.getWorlds()[0], Coerce.toDouble(args[0]), Coerce.toDouble(args[1]), Coerce.toDouble(args[2]))
            } else {
                r = Coerce.toDouble(args[5])
                position = Location(Bukkit.getWorld(args[0]), Coerce.toDouble(args[1]), Coerce.toDouble(args[2]), Coerce.toDouble(args[3]))
            }
        }

        override fun inside(location: Location): Boolean {
            // 检查世界是否已加载，防止世界卸载时抛出异常
            if (!position.isWorldLoaded || !location.isWorldLoaded) return false
            return (noWorld || position.world == location.world) && position.distance(location) <= r
        }
    }

    /**
     * 多个单点
     * 格式: world 0 0 0 & 1 1 1 & 2 2 2
     */
    class Single(source: String, noWorld: Boolean) : InferArea(source, noWorld) {

        val positions = ArrayList<Location>()

        init {
            source.split("&").forEach {
                val args = it.trim().split(" ")
                if (args.isEmpty()) {
                    return@forEach
                }
                positions += when (args.size) {
                    3 -> {
                        Location(null, Coerce.toDouble(args[0]), Coerce.toDouble(args[1]), Coerce.toDouble(args[2]))
                    }
                    4 -> {
                        Location(Bukkit.getWorld(args[0]), Coerce.toDouble(args[1]), Coerce.toDouble(args[2]), Coerce.toDouble(args[3]))
                    }
                    else -> {
                        error("Unsupported ${it.trim()}")
                    }
                }
            }
        }

        override fun inside(location: Location): Boolean {
            // 检查位置的世界是否已加载
            if (!location.isWorldLoaded) return false

            return positions.any {
                // 检查比较位置的世界是否已加载
                val itWorldLoaded = it.world == null || it.isWorldLoaded
                itWorldLoaded && (it.world == null || it.world == location.world)
                        && it.blockX == location.blockX
                        && it.blockY == location.blockY
                        && it.blockZ == location.blockZ
            }
        }
    }

    /**
     * 无法识别的区域格式
     */
    class Unrecognized(source: String, val message: String) : InferArea(source, false) {

        override fun inside(location: Location): Boolean {
            warning("Unrecognized area format: $source ($message)")
            return false
        }
    }

    companion object {

        /**
         * 将字符串转换为 InferArea
         *
         * @param noWorld 是否忽略世界检查
         * @return InferArea 实例
         */
        fun String.toInferArea(noWorld: Boolean = false): InferArea {
            return try {
                when {
                    ">" in this -> Area(this, noWorld)
                    "~" in this -> Range(this, noWorld)
                    else -> Single(this, noWorld)
                }
            } catch (e: Throwable) {
                Unrecognized(this, e.message.toString())
            }
        }
    }
}
