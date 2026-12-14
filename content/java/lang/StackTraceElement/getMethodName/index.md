---
title: getMethodName()
compat: java.lang.StackTraceElement#getMethodName
generated: true
---

# getMethodName()

`StackTraceElement` 的 `getMethodName` 是实例方法，不接收参数，返回 `String`。

```java
public String getMethodName()
```

> 规范原文：Returns the name of the method containing the execution point represented by this stack trace element. If the execution point is contained in an instance or class initializer, this method will return the appropriate special method name, &lt;init&gt; or &lt;clinit&gt;, as per Section 3.9 of The Java Virtual Machine Specification

## 返回值

the name of the method containing the execution point represented by this stack trace element

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StackTraceElement#getMethodName}}

## 参见

- {{Jref java.lang.StackTraceElement#equals}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StackTraceElement#getClassName}} —— 同类的方法，放在一起看更清楚
- [`StackTraceElement`](../index.md) —— 这个类型的全部成员