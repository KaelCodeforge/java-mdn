---
title: getEnclosingMethod()
compat: java.lang.Class#getEnclosingMethod
generated: true
---

# getEnclosingMethod()

`Class` 的 `getEnclosingMethod` 是实例方法，不接收参数，返回 `Method`。

```java
public Method getEnclosingMethod()
```

> 规范原文：If this Class object represents a local or anonymous class within a method, returns a Method object representing the immediately enclosing method of the underlying class. Returns null otherwise. In particular, this method returns null if the underlying class is a local or anonymous class immediately enclosed by a type declaration, instance initializer or static initializer

## 返回值

the immediately enclosing method of the underlying class, if that class is a local or anonymous class; otherwise null

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If a security manager, s, is present and any of the following conditio… | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#getEnclosingMethod}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#cast}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员