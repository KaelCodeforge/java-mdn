---
title: getEnclosingClass()
compat: java.lang.Class#getEnclosingClass
generated: true
---

# getEnclosingClass()

`Class` 的 `getEnclosingClass` 是实例方法，不接收参数，返回 `Class<?>`。

```java
public Class<?> getEnclosingClass()
```

> 规范原文：Returns the immediately enclosing class of the underlying class. If the underlying class is a top level class this method returns null

## 返回值

the immediately enclosing class of the underlying class

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#getEnclosingClass}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#cast}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员