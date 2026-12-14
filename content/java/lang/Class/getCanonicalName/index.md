---
title: getCanonicalName()
compat: java.lang.Class#getCanonicalName
generated: true
---

# getCanonicalName()

`Class` 的 `getCanonicalName` 是实例方法，不接收参数，返回 `String`。

```java
public String getCanonicalName()
```

> 规范原文：Returns the canonical name of the underlying class as defined by the Java Language Specification. Returns null if the underlying class does not have a canonical name (i.e., if it is a local or anonymous class or an array whose component type does not have a canonical name)

## 返回值

the canonical name of the underlying class if it exists, and null otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#getCanonicalName}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#cast}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员