---
title: findLoader()
compat: java.lang.ModuleLayer#findLoader
---

# findLoader()

```java
public ClassLoader findLoader(String name)
```

## 描述

`ModuleLayer` 的 **`findLoader`** 方法返回定义指定名字模块的 `ClassLoader`。如果本层没有这个模块，就按 {{Jref java.lang.ModuleLayer#findModule}} 的规则继续在父层里查找。

## 参数

<dl class="api-list">
<dt><code>name</code></dt>
<dd>要查找的模块名，例如 <code>"java.base"</code>。</dd>
</dl>

## 返回值

返回定义该模块的 `ClassLoader`。如果模块由引导类加载器加载，这个方法返回 `null`（正因为 `null` 有“引导类加载器”这个语义，它不返回 `Optional<ClassLoader>`）。本层和所有父层都找不到该模块时抛 `IllegalArgumentException`，而不是返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 本层及所有父层都没有指定名字的模块 | `IllegalArgumentException` |

## 示例

<!-- doctest java/lang/ModuleLayer/ModuleLayerTour.java#findLoader -->
```java
System.out.println("java.base 由引导加载器加载，表示为: " + ModuleLayer.boot().findLoader("java.base"));
// => java.base 由引导加载器加载，表示为: null
Configuration findLoaderCf = ModuleLayer.boot().configuration()
        .resolve(ModuleFinder.of(), ModuleFinder.ofSystem(), Set.of("jdk.jcmd"));
ModuleLayer findLoaderLayer = ModuleLayer.boot().defineModulesWithOneLoader(
        findLoaderCf, ClassLoader.getSystemClassLoader());
ClassLoader moduleLoader = findLoaderLayer.findLoader("jdk.jcmd");
System.out.println("本层模块的加载器非空: " + (moduleLoader != null) + "，父级是系统加载器: " + (moduleLoader.getParent() == ClassLoader.getSystemClassLoader()));
// => 本层模块的加载器非空: true，父级是系统加载器: true
System.out.println("父层的 java.base 也能找到（返回 null）: " + findLoaderLayer.findLoader("java.base"));
// => 父层的 java.base 也能找到（返回 null）: null
try {
    findLoaderLayer.findLoader("no.such.module");
} catch (IllegalArgumentException e) {
    System.out.println("本层和父层都没有: " + e.getClass().getSimpleName() + " - " + e.getMessage());
// => 本层和父层都没有: IllegalArgumentException - Module no.such.module not known to this layer
}
try {
    ModuleLayer.empty().findLoader("java.base");
} catch (IllegalArgumentException e) {
    System.out.println("空层没有父层可找: " + e.getMessage());
// => 空层没有父层可找: Module java.base not known to this layer
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ModuleLayer#findLoader}}

## 参见

- {{Jref java.lang.ModuleLayer#findModule}} —— 查找模块本身（找不到返回空 `Optional`）
- {{Jref java.lang.ModuleLayer#defineModulesWithOneLoader-Configuration-List-ClassLoader}} —— 用方法创建的类加载器定义模块
- [`ModuleLayer`](../index.md) —— 这个类型的全部成员
