---
title: getDeclaringClass()
compat: java.lang.Class#getDeclaringClass
generated: true
---

# getDeclaringClass()

`Class` 的 `getDeclaringClass` 是实例方法，不接收参数，返回 `Class<?>`。

```java
public Class<?> getDeclaringClass()
```

> 规范原文：If the class or interface represented by this Class object is a member of another class, returns the Class object representing the class in which it was declared. This method returns null if this class or interface is not a member of any other class. If this Class object represents an array class, a primitive type, or void,then this method returns null

## 返回值

the declaring class for this class

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If a security manager, s, is present and the caller's class loader is… | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#getDeclaringClass}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#cast}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员