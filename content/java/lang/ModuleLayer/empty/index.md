---
title: empty()
compat: java.lang.ModuleLayer#empty
---

# empty()

```java
public static ModuleLayer empty()
```

## 描述

`ModuleLayer` 的 **`empty`** 方法返回**空层**（empty layer）：一个不包含任何模块、也没有父层的模块层。它是引导层的父层，也常作为“没有模块”的占位层。

空层的 `modules()` 是空集合，`parents()` 是空列表，`configuration()` 是 `Configuration.empty()`，`findModule` 对任何名字都返回空 `Optional`，`toString()` 返回空字符串。空层没有父层可搜索，所以 `findLoader` 对任何模块名都抛 `IllegalArgumentException`。

## 返回值

返回空层 `ModuleLayer`，每次调用都返回同一个对象。

## 示例

<!-- doctest java/lang/ModuleLayer/ModuleLayerTour.java#empty -->
```java
ModuleLayer emptyLayer = ModuleLayer.empty();
System.out.println("没有模块: " + emptyLayer.modules().isEmpty());
// => 没有模块: true
System.out.println("没有父层: " + emptyLayer.parents().isEmpty());
// => 没有父层: true
System.out.println("是单例: " + (emptyLayer == ModuleLayer.empty()));
// => 是单例: true
System.out.println("findModule 恒为空: " + emptyLayer.findModule("java.base").isEmpty());
// => findModule 恒为空: true
System.out.println("toString 是空串: [" + emptyLayer.toString() + "]");
// => toString 是空串: []
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ModuleLayer#empty}}

## 参见

- {{Jref java.lang.ModuleLayer#boot}} —— 父层是空层的引导层
- {{Jref java.lang.ModuleLayer#modules}} —— 模块集合（空层为空集）
- {{Jref java.lang.ModuleLayer#parents}} —— 父层列表（空层为空列表）
- [`ModuleLayer`](../index.md) —— 这个类型的全部成员
