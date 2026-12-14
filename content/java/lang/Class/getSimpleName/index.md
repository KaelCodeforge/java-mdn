---
title: getSimpleName()
compat: java.lang.Class#getSimpleName
generated: true
---

# getSimpleName()

`Class` 的 `getSimpleName` 是实例方法，不接收参数，返回 `String`。

```java
public String getSimpleName()
```

> 规范原文：Returns the simple name of the underlying class as given in the source code. Returns an empty string if the underlying class is anonymous. The simple name of an array is the simple name of the component type with "[]" appended. In particular the simple name of an array whose component type is anonymous is "[]"

## 返回值

the simple name of the underlying class

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#getSimpleName}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#cast}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员