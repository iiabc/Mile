# Mile Kether

Mile 拓展库的 Kether 脚本执行工具模块，提供安全的异步执行封装。

## 功能特性

- **runAction**：执行 Kether 脚本并返回结果
- **intAction**：执行脚本并获取 Int 结果
- **booleanAction**：执行脚本并获取 Boolean 结果
- **stringAction**：执行脚本并获取 String 结果

所有方法都是异步执行，返回 `CompletableFuture`，避免阻塞主线程。

## 使用方法

### 1. 执行脚本（无返回值）

```kotlin
import com.hiusers.mile.kether.runAction

player.runAction("tell 'Hello World'")
```

### 2. 获取返回值（异步）

```kotlin
import com.hiusers.mile.kether.intAction
import com.hiusers.mile.kether.booleanAction
import com.hiusers.mile.kether.stringAction

// 获取整数
player.intAction("random 1 100").thenAccept { result ->
    player.sendMessage("随机数: $result")
}

// 获取布尔值
player.booleanAction("has permission 'admin'").thenAccept { isAdmin ->
    if (isAdmin) {
        // ...
    }
}

// 获取字符串
player.stringAction("format 'Hello {player}'").thenAccept { message ->
    player.sendMessage(message)
}
```

### 3. 自定义变量和命名空间

```kotlin
player.runAction(
    script = "tell '{message}'",
    vars = mapOf("message" to "Hello World"),
    namespace = listOf("my_plugin", "kether")
)
```

**注意**：`namespace` 参数默认为空列表，如果需要使用特定的命名空间，请显式传入。

### 4. 错误处理

所有方法都内置了错误处理，如果脚本执行失败会返回默认值：
- `intAction` 失败返回 `0`
- `booleanAction` 失败返回 `false`
- `stringAction` 失败返回空字符串或错误消息

