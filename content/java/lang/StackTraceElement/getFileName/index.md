---
title: getFileName()
compat: java.lang.StackTraceElement#getFileName
generated: true
---

# getFileName()

`StackTraceElement` 的 `getFileName` 是实例方法，不接收参数，返回 `String`。

```java
public String getFileName()
```

> 规范原文：Returns the name of the source file containing the execution point represented by this stack trace element. Generally, this corresponds to the SourceFile attribute of the relevant class file (as per The Java Virtual Machine Specification, Section 4.7.7). In some systems, the name may refer to some source code unit other than a file, such as an entry in source repository

## 返回值

the name of the file containing the execution point represented by this stack trace element, or null if this information is unavailable

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StackTraceElement#getFileName}}

## 参见

- {{Jref java.lang.StackTraceElement#equals}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StackTraceElement#getClassName}} —— 同类的方法，放在一起看更清楚
- [`StackTraceElement`](../index.md) —— 这个类型的全部成员