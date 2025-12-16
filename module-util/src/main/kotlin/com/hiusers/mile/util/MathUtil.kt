package com.hiusers.mile.util

import taboolib.common5.scriptEngine
import java.text.DecimalFormat
import javax.script.SimpleBindings

/**
 * 数学工具类
 *
 * @author Mile
 */
object MathUtil {

    /**
     * 将 Double 转换为两位小数
     *
     * @return 格式化后的 Double
     */
    fun Double.toTwoDecimalPlaces(): Double {
        val decimalFormat = DecimalFormat("#.##")  // 格式化为最多保留两位小数
        return decimalFormat.format(this).toDouble()  // 格式化并转回 Double
    }

    /**
     * 计算表达式
     * 使用 JavaScript 引擎执行数学表达式
     *
     * @param formula 表达式字符串
     * @param variables 变量映射
     * @return 计算结果，如果计算失败返回 null
     */
    fun calculateExpression(formula: String, variables: Map<String, Any>): Any? {
        // 创建变量上下文
        val bindings = SimpleBindings(variables)

        // 执行表达式
        return scriptEngine.eval(formula, bindings)
    }
}
