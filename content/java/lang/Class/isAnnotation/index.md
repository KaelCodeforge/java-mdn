---
title: isAnnotation()
compat: java.lang.Class#isAnnotation
generated: true
---

# isAnnotation()

`Class` 的 `isAnnotation` 是实例方法，不接收参数，返回 `boolean`。

```java
public boolean isAnnotation()
```

> 规范原文：Determines if the specified Class object represents a primitive type. There are nine predefined Class objects to represent the eight primitive types and void. These are created by the Java Virtual Machine, and have the same names as the primitive types that they represent, namely boolean, byte, char, short, int, long, float, and double. These objects may only be accessed via the following public s…

## 返回值

true if and only if this class represents a primitive type

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#isAnnotation}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#cast}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员