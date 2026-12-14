---
title: getConstructors()
compat: java.lang.Class#getConstructors
generated: true
---

# getConstructors()

`Class` 的 `getConstructors` 是实例方法，不接收参数，返回 `Constructor<?>[]`。

```java
public Constructor<?>[] getConstructors()
```

> 规范原文：Returns an array containing Constructor objects reflecting all the public constructors of the class represented by this Class object. An array of length 0 is returned if the class has no public constructors, or if the class is an array class, or if the class reflects a primitive type or void. Note that while this method returns an array of Constructor&lt;T&gt; objects (that is an array of construc…

## 返回值

the array of Constructor objects representing the public constructors of this class

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If a security manager, s, is present and the caller's class loader is… | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#getConstructors}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#cast}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员