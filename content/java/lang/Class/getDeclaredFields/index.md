---
title: getDeclaredFields()
compat: java.lang.Class#getDeclaredFields
generated: true
---

# getDeclaredFields()

`Class` 的 `getDeclaredFields` 是实例方法，不接收参数，返回 `Field[]`。

```java
public Field[] getDeclaredFields()
```

> 规范原文：Returns an array of Field objects reflecting all the fields declared by the class or interface represented by this Class object. This includes public, protected, default (package) access, and private fields, but excludes inherited fields. If this Class object represents a class or interface with no declared fields, then this method returns an array of length 0. If this Class object represents an a…

## 返回值

the array of Field objects representing all the declared fields of this class

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If a security manager, s, is present and any of the following conditio… | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#getDeclaredFields}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#cast}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员