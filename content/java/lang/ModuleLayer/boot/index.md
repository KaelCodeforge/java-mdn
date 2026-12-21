---
title: boot()
compat: java.lang.ModuleLayer#boot
---

# boot()

```java
public static ModuleLayer boot()
```

## 描述

`ModuleLayer` 的 **`boot`** 方法返回 Java 虚拟机的**引导层**（boot layer）：虚拟机启动时创建的、至少包含 `java.base` 模块的模块层，它的父层是空层（{{Jref java.lang.ModuleLayer#empty}}）。

引导层里的模块映射到引导类加载器和虚拟机内置的其他类加载器。创建新的模块层时，通常把引导层作为父层传入。

## 返回值

返回引导层 `ModuleLayer`。每次调用都返回同一个对象，它包含 `java.base`，并且是虚拟机中唯一含有 `java.base` 的层；它的父层是空层。在虚拟机启动、引导层尚未完全初始化的短暂阶段，该方法可能返回 `null`。

## 示例

<!-- doctest java/lang/ModuleLayer/ModuleLayerTour.java#boot -->
```java
ModuleLayer bootLayer = ModuleLayer.boot();
System.out.println("重复调用得到同一对象: " + (bootLayer == ModuleLayer.boot()));
// => 重复调用得到同一对象: true
System.out.println("包含 java.base: " + bootLayer.findModule("java.base").isPresent());
// => 包含 java.base: true
System.out.println("父层是空层: " + (bootLayer.parents().get(0) == ModuleLayer.empty()));
// => 父层是空层: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ModuleLayer#boot}}

## 参见

- {{Jref java.lang.ModuleLayer#empty}} —— 引导层的父层
- {{Jref java.lang.ModuleLayer#configuration}} —— 引导层的配置
- {{Jref java.lang.ModuleLayer#findModule}} —— 在引导层里查找模块
- [`ModuleLayer`](../index.md) —— 这个类型的全部成员
