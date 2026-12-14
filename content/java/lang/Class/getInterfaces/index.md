---
title: getInterfaces()
compat: java.lang.Class#getInterfaces
generated: true
---

# getInterfaces()

`Class` 的 `getInterfaces` 是实例方法，不接收参数，返回 `Class<?>[]`。

```java
public Class<?>[] getInterfaces()
```

> 规范原文：Determines the interfaces implemented by the class or interface represented by this object. If this object represents a class, the return value is an array containing objects representing all interfaces implemented by the class. The order of the interface objects in the array corresponds to the order of the interface names in the implements clause of the declaration of the class represented by thi…

## 返回值

an array of interfaces implemented by this class

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#getInterfaces}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#cast}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员