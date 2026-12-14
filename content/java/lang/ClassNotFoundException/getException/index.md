---
title: getException()
compat: java.lang.ClassNotFoundException#getException
generated: true
---

# getException()

`ClassNotFoundException` 的 `getException` 是实例方法，不接收参数，返回 `Throwable`。

```java
public Throwable getException()
```

> 规范原文：Returns the exception that was raised if an error occurred while attempting to load the class. Otherwise, returns null. This method predates the general-purpose exception chaining facility. The Throwable#getCause() method is now the preferred means of obtaining this information

## 返回值

the Exception that was raised while loading a class

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ClassNotFoundException#getException}}

## 参见

- {{Jref java.lang.ClassNotFoundException#getCause}} —— 同类的方法，放在一起看更清楚
- [`ClassNotFoundException`](../index.md) —— 这个类型的全部成员