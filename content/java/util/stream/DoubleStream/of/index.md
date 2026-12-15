---
title: of()
compat: java.util.stream.DoubleStream#of
generated: true
---

# of()

`DoubleStream` 的 `of` 是静态方法，接收 1 个参数，返回 `DoubleStream`，共 2 个重载。

```java
public static DoubleStream of(double value)
public static DoubleStream of(double[] values)
```

> 规范原文：Returns a sequential DoubleStream containing a single element

> 其余重载：Returns a sequential ordered stream whose elements are the specified values

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>the single element</dd>
<dt><code>values</code></dt>
<dd>the elements of the new stream</dd>
</dl>

## 返回值

- a singleton sequential stream
- the new stream

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.DoubleStream#of-double, java.util.stream.DoubleStream#of-double-2}}

## 参见

- {{Jref java.util.stream.DoubleStream#allMatch}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.DoubleStream#anyMatch}} —— 同类的方法，放在一起看更清楚
- [`DoubleStream`](../index.md) —— 这个类型的全部成员