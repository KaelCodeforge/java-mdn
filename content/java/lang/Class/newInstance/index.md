---
title: newInstance()
compat: java.lang.Class#newInstance
generated: true
---

# newInstance()

`Class` 的 `newInstance` 是实例方法，不接收参数，返回 `T`。

```java
public T newInstance()
```

> 规范原文：Creates a new instance of the class represented by this Class object. The class is instantiated as if by a new expression with an empty argument list. The class is initialized if it has not already been initialized. Note that this method propagates any exception thrown by the nullary constructor, including a checked exception. Use of this method effectively bypasses the compile-time exception chec…

## 返回值

a newly allocated instance of the class represented by this object

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the class or its nullary constructor is not accessible | `IllegalAccessException` |
| if this Class represents an abstract class, an interface, an array cla… | `InstantiationException` |
| if the initialization provoked by this method fails | `ExceptionInInitializerError` |
| If a security manager, s, is present and the caller's class loader is… | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#newInstance}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#cast}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员