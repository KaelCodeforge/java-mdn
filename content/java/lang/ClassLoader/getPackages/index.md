---
title: getPackages()
compat: java.lang.ClassLoader#getPackages
generated: true
---

# getPackages()

`ClassLoader` 的 `getPackages` 是实例方法，不接收参数，返回 `Package[]`。

```java
protected Package[] getPackages()
```

> 规范原文：Returns all of the Packages defined by this class loader and its ancestors

## 返回值

The array of Package objects defined by this ClassLoader

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ClassLoader#getPackages}}

## 参见

- {{Jref java.lang.ClassLoader#clearAssertionStatus}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ClassLoader#defineClass-String-ByteBuffer-ProtectionDomain}} —— 同类的方法，放在一起看更清楚
- [`ClassLoader`](../index.md) —— 这个类型的全部成员