---
title: err
compat: java.lang.System#err
generated: true
---

# err

`System` 的 `err` 字段，类型 `PrintStream`，不可变，属于类本身。

```java
public static final PrintStream err
```

> 规范原文：The "standard" error output stream. This stream is already open and ready to accept output data. Typically this stream corresponds to display output or another output destination specified by the host environment or user. By convention, this output stream is used to display error messages or other information that should come to the immediate attention of a user even if the principal output stream…

## 字段值

类型 `PrintStream`。标记为 `final`，赋值后不再改变。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.System#err}}

## 参见

- {{Jref java.lang.System#in}} —— 同类的字段，放在一起看更清楚
- {{Jref java.lang.System#out}} —— 同类的字段，放在一起看更清楚
- [`System`](../index.md) —— 这个类型的全部成员