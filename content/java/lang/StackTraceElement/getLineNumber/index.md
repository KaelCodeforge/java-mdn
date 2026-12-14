---
title: getLineNumber()
compat: java.lang.StackTraceElement#getLineNumber
generated: true
---

# getLineNumber()

`StackTraceElement` 的 `getLineNumber` 是实例方法，不接收参数，返回 `int`。

```java
public int getLineNumber()
```

> 规范原文：Returns the line number of the source line containing the execution point represented by this stack trace element. Generally, this is derived from the LineNumberTable attribute of the relevant class file (as per The Java Virtual Machine Specification, Section 4.7.8)

## 返回值

the line number of the source line containing the execution point represented by this stack trace element, or a negative number if this information is unavailable

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StackTraceElement#getLineNumber}}

## 参见

- {{Jref java.lang.StackTraceElement#equals}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StackTraceElement#getClassName}} —— 同类的方法，放在一起看更清楚
- [`StackTraceElement`](../index.md) —— 这个类型的全部成员