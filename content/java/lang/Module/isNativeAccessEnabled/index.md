---
title: isNativeAccessEnabled()
compat: java.lang.Module#isNativeAccessEnabled
---

# isNativeAccessEnabled()

`Module` 的 **`isNativeAccessEnabled()`** 判断这个模块是否可以访问**受限方法**（restricted methods）。

```java
public boolean isNativeAccessEnabled()
```

受限方法是指需要访问本机资源（例如本机内存、链接库）的方法，默认不允许普通模块调用。模块获得本机访问权限的途径包括：启动时通过 `--enable-native-access` 选项指定，或者在创建模块层时通过控制器授予。本方法返回该模块当前是否已具备这个权限。

## 返回值

这个模块可以访问受限方法时返回 `true`，否则返回 `false`。

## 示例

<!-- doctest java/lang/Module/ModuleJob051NativeAccess.java#isNativeAccessEnabled -->
```java
Module base = Object.class.getModule();
Module unnamed = ModuleJob051NativeAccess.class.getModule();
Module logging = ModuleLayer.boot().findModule("java.logging").orElseThrow();
System.out.println("java.base 可以访问受限方法: " + base.isNativeAccessEnabled());
// => java.base 可以访问受限方法: true
System.out.println("未命名模块（未开启 native access）: " + unnamed.isNativeAccessEnabled());
// => 未命名模块（未开启 native access）: false
System.out.println("java.logging（未开启 native access）: " + logging.isNativeAccessEnabled());
// => java.logging（未开启 native access）: false
```
<!-- /doctest -->

示例以未带 `--enable-native-access` 选项的默认方式运行：`java.base` 为 `true`，当前类所在的未命名模块为 `false`。

## 版本兼容性

{{Compat java.lang.Module#isNativeAccessEnabled}}

## 参见

- [`Module`](../index.md) —— 这个类型的全部成员
- [`ModuleLayer.Controller`](../ModuleLayer/Controller/index.md) —— 创建层时控制模块关系的控制器
