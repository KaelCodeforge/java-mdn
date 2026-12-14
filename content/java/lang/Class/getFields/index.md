---
title: getFields()
compat: java.lang.Class#getFields
generated: true
---

# getFields()

`Class` 的 `getFields` 是实例方法，不接收参数，返回 `Field[]`。

```java
public Field[] getFields()
```

> 规范原文：Returns an array containing Field objects reflecting all the accessible public fields of the class or interface represented by this Class object. If this Class object represents a class or interface with no no accessible public fields, then this method returns an array of length 0. If this Class object represents a class, then this method returns the public fields of the class and of all its super…

## 返回值

the array of Field objects representing the public fields

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If a security manager, s, is present and the caller's class loader is… | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#getFields}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#cast}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员