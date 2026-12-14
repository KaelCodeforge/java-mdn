---
title: getDeclaredConstructors()
compat: java.lang.Class#getDeclaredConstructors
generated: true
---

# getDeclaredConstructors()

`Class` 的 `getDeclaredConstructors` 是实例方法，不接收参数，返回 `Constructor<?>[]`。

```java
public Constructor<?>[] getDeclaredConstructors()
```

> 规范原文：Returns an array of Constructor objects reflecting all the constructors declared by the class represented by this Class object. These are public, protected, default (package) access, and private constructors. The elements in the array returned are not sorted and are not in any particular order. If the class has a default constructor, it is included in the returned array. This method returns an arr…

## 返回值

the array of Constructor objects representing all the declared constructors of this class

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If a security manager, s, is present and any of the following conditio… | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#getDeclaredConstructors}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#cast}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员