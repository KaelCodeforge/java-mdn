---
title: getDeclaredMethods()
compat: java.lang.Class#getDeclaredMethods
generated: true
---

# getDeclaredMethods()

`Class` 的 `getDeclaredMethods` 是实例方法，不接收参数，返回 `Method[]`。

```java
public Method[] getDeclaredMethods()
```

> 规范原文：Returns an array containing Method objects reflecting all the declared methods of the class or interface represented by this Class object, including public, protected, default (package) access, and private methods, but excluding inherited methods. If this Class object represents a type that has multiple declared methods with the same name and parameter types, but different return types, then the r…

## 返回值

the array of Method objects representing all the declared methods of this class

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If a security manager, s, is present and any of the following conditio… | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#getDeclaredMethods}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#cast}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员