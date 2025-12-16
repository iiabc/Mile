# Mile Util

Mile 拓展库的工具模块，提供常用的工具类和扩展函数。

## 功能特性

- **BukkitSimple**：命令相关的便捷方法
- **ListUtil**：列表批量替换扩展函数
- **StringUtil**：通配符匹配函数
- **MathUtil**：数学计算工具
- **PositionUtil**：位置和实体距离计算
- **InferArea**：区域判断功能
- **FileUtil**：配置文件序列化工具
- **GsonProvider**：Gson 实例提供者

## 使用方法

### FileUtil - 配置反序列化

```kotlin
import com.hiusers.mile.util.deserialize

data class MyConfig(val name: String, val age: Int)

// 反序列化整个 Configuration
val config: Configuration = ...
val myConfig: MyConfig = config.deserialize()

// 反序列化指定 Key
val section: MySection? = config.deserialize<MySection>("path.to.section")
```

### ListUtil - 列表替换

```kotlin
import com.hiusers.mile.util.replaceMulti

val list = listOf("Hello {name}", "You have {count} items")
val result = list.replaceMulti(
    "{name}" to "World",
    "{count}" to listOf("1", "2", "3")
)
// result: ["Hello World", "You have 1 items", "You have 2 items", "You have 3 items"]
```

### StringUtil - 通配符匹配

```kotlin
import com.hiusers.mile.util.matchWildcard
import com.hiusers.mile.util.matchAnyWildcard

// 单个模式匹配
matchWildcard("abc*", "abc123") // true

// 多个模式匹配
matchAnyWildcard(listOf("abc*", "*def"), "abc123") // true
```

### InferArea - 区域判断

```kotlin
import com.hiusers.mile.util.toInferArea

// 矩形区域
val area = "world 0 0 0 > 10 10 10".toInferArea()
area.inside(location) // true/false

// 球形区域
val range = "world 0 0 0 ~ 10".toInferArea()
range.inside(location) // true/false

// 多个单点
val single = "world 0 0 0 & 1 1 1".toInferArea()
single.inside(location) // true/false
```

### BukkitSimple - 命令工具

```kotlin
import com.hiusers.mile.util.BukkitSimple
import taboolib.common.platform.command.CommandContext

fun command(context: CommandContext<ProxyCommandSender>) {
    context.sender().runWithPlayer(context) { player ->
        // player 是安全的 Player 实例
        player.sendMessage("Hello")
    }
}
```
