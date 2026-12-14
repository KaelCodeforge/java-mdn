---
title: out
compat: java.lang.System#out
generated: true
---

# out

`System` 的 `out` 字段，类型 `PrintStream`，不可变，属于类本身。

```java
public static final PrintStream out
```

> 规范原文：The "standard" output stream. This stream is already open and ready to accept output data. Typically this stream corresponds to display output or another output destination specified by the host environment or user. For simple stand-alone Java applications, a typical way to write a line of output data is: &lt;blockquote&gt;&lt;pre&gt; System.out.println(data) &lt;/pre&gt;&lt;/blockquote&gt; See th…

## 字段值

类型 `PrintStream`。标记为 `final`，赋值后不再改变。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.System#out}}

## 参见

- {{Jref java.lang.System#err}} —— 同类的字段，放在一起看更清楚
- {{Jref java.lang.System#in}} —— 同类的字段，放在一起看更清楚
- [`System`](../index.md) —— 这个类型的全部成员