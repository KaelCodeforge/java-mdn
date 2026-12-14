---
title: getMethods()
compat: java.lang.Class#getMethods
generated: true
---

# getMethods()

`Class` 的 `getMethods` 是实例方法，不接收参数，返回 `Method[]`。

```java
public Method[] getMethods()
```

> 规范原文：Returns an array containing Method objects reflecting all the public methods of the class or interface represented by this Class object, including those declared by the class or interface and those inherited from superclasses and superinterfaces. If this Class object represents a type that has multiple public methods with the same name and parameter types, but different return types, then the retu…

## 返回值

the array of Method objects representing the public methods of this class

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If a security manager, s, is present and the caller's class loader is… | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#getMethods}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#cast}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员