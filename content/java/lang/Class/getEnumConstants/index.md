---
title: getEnumConstants()
compat: java.lang.Class#getEnumConstants
generated: true
---

# getEnumConstants()

`Class` 的 `getEnumConstants` 是实例方法，不接收参数，返回 `T[]`。

```java
public T[] getEnumConstants()
```

> 规范原文：Returns the elements of this enum class or null if this Class object does not represent an enum type

## 返回值

an array containing the values comprising the enum class represented by this Class object in the order they're declared, or null if this Class object does not represent an enum type

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#getEnumConstants}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#cast}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员