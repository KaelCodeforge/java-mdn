---
title: toGenericString()
compat: java.lang.Class#toGenericString
generated: true
---

# toGenericString()

`Class` 的 `toGenericString` 是实例方法，不接收参数，返回 `String`。

```java
public String toGenericString()
```

> 规范原文：Returns a string describing this Class, including information about modifiers and type parameters. The string is formatted as a list of type modifiers, if any, followed by the kind of type (empty string for primitive types and class, enum, interface, or interface, as appropriate), followed by the type's name, followed by an angle-bracketed comma-separated list of the type's type parameters, if any…

## 返回值

a string describing this Class, including information about modifiers and type parameters

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#toGenericString}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#cast}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员