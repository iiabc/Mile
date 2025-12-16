# Mile Base

Mile 拓展库的基础模块，提供核心的加载和管理功能。

## 功能特性

- **Loadable 接口**：定义可加载组件的生命周期
- **Register 注解**：自动注册标记
- **LoadableContainer**：管理所有 Loadable 实例的容器
- **LoadableImpl**：自动扫描并注册带 @Register 注解的类
- **BaseContainer**：基于 Map 的键值对容器
- **BaseListContainer**：基于 List 的列表容器

## 使用方法

### 1. 实现 Loadable 接口

```kotlin
import com.hiusers.mile.base.Loadable
import com.hiusers.mile.base.Register
import taboolib.common.LifeCycle

@Register
object MyModule : Loadable {
    
    override val priority: Int = 100
    
    override fun load() {
        println("模块加载")
    }
    
    override fun unload() {
        println("模块卸载")
    }
}
```

### 2. 使用 LoadableContainer

```kotlin
import com.hiusers.mile.base.LoadableContainer

// 手动注册
LoadableContainer.register(myLoadable)

// 重置所有 Loadable（用于命令重载）
LoadableContainer.reset()
```

### 3. 使用容器类

```kotlin
import com.hiusers.mile.base.BaseContainer
import com.hiusers.mile.base.BaseListContainer

// Map 容器
object MyContainer : BaseContainer<String>() {
    // 使用 put、get、clear 等方法
}

// List 容器
object MyListContainer : BaseListContainer<String>() {
    // 使用 add、getAll、clear 等方法
}
```
