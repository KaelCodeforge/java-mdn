---
title: getClassLoader()
compat: java.lang.Class#getClassLoader
generated: true
---

# getClassLoader()

`Class` 的 `getClassLoader` 是实例方法，不接收参数，返回 `ClassLoader`。

```java
public ClassLoader getClassLoader()
```

> 规范原文：Returns the class loader for the class. Some implementations may use null to represent the bootstrap class loader. This method will return null in such implementations if this class was loaded by the bootstrap class loader. If a security manager is present, and the caller's class loader is not null and the caller's class loader is not the same as or an ancestor of the class loader for the class wh…

## 返回值

the class loader that loaded the class or interface represented by this object

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if a security manager exists and its checkPermission method denies acc… | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#getClassLoader}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#cast}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员