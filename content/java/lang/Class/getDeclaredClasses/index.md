---
title: getDeclaredClasses()
compat: java.lang.Class#getDeclaredClasses
generated: true
---

# getDeclaredClasses()

`Class` 的 `getDeclaredClasses` 是实例方法，不接收参数，返回 `Class<?>[]`。

```java
public Class<?>[] getDeclaredClasses()
```

> 规范原文：Returns an array of Class objects reflecting all the classes and interfaces declared as members of the class represented by this Class object. This includes public, protected, default (package) access, and private classes and interfaces declared by the class, but excludes inherited classes and interfaces. This method returns an array of length 0 if the class declares no classes or interfaces as me…

## 返回值

the array of Class objects representing all the declared members of this class

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If a security manager, s, is present and any of the following conditio… | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#getDeclaredClasses}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#cast}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员