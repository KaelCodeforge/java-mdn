---
title: hashCode()
compat: java.lang.ScopedValue#hashCode
generated: true
---

# hashCode()

`ScopedValue` 的 `hashCode` 是实例方法，不接收参数，返回 `int`。

```java
public int hashCode()
```

> 规范原文：A value that may be safely and efficiently shared to methods without using method parameters. In the Java programming language, data is usually passed to a method by means of a method parameter. The data may need to be passed through a sequence of many methods to get to the method that makes use of the data. Every method in the sequence of calls needs to declare the parameter and every method has…

## 返回值

返回 `int`。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ScopedValue#hashCode}}

## 参见

- {{Jref java.lang.ScopedValue#get}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ScopedValue#isBound}} —— 同类的方法，放在一起看更清楚
- [`ScopedValue`](../index.md) —— 这个类型的全部成员