---
title: getClasses()
compat: java.lang.Class#getClasses
generated: true
---

# getClasses()

`Class` 的 `getClasses` 是实例方法，不接收参数，返回 `Class<?>[]`。

```java
public Class<?>[] getClasses()
```

> 规范原文：Returns an array containing Class objects representing all the public classes and interfaces that are members of the class represented by this Class object. This includes public class and interface members inherited from superclasses and public class and interface members declared by the class. This method returns an array of length 0 if this Class object has no public member classes or interfaces…

## 返回值

the array of Class objects representing the public members of this class

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If a security manager, s, is present and the caller's class loader is… | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#getClasses}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#cast}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员