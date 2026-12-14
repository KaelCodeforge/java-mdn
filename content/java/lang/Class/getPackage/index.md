---
title: getPackage()
compat: java.lang.Class#getPackage
generated: true
---

# getPackage()

`Class` 的 `getPackage` 是实例方法，不接收参数，返回 `Package`。

```java
public Package getPackage()
```

> 规范原文：Gets the package for this class. The class loader of this class is used to find the package. If the class was loaded by the bootstrap class loader the set of packages loaded from CLASSPATH is searched to find the package of the class. Null is returned if no package object was created by the class loader of this class. Packages have attributes for versions and specifications only if the information…

## 返回值

the package of the class, or null if no package information is available from the archive or codebase

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#getPackage}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#cast}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员