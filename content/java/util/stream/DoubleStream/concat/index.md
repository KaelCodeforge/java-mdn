---
title: concat()
compat: java.util.stream.DoubleStream#concat
generated: true
---

# concat()

`DoubleStream` 的 `concat` 是静态方法，接收 2 个参数，返回 `DoubleStream`。

```java
public static DoubleStream concat(java.util.stream.DoubleStream stream, java.util.stream.DoubleStream otherStream)
```

> 规范原文：Creates a lazily concatenated stream whose elements are all the elements of the first stream followed by all the elements of the second stream. The resulting stream is ordered if both of the input streams are ordered, and parallel if either of the input streams is parallel. When the resulting stream is closed, the close handlers for both input streams are invoked

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>stream</code></dt>
<dd>the first stream</dd>
<dt><code>otherStream</code></dt>
<dd>the second stream</dd>
</dl>

## 返回值

the concatenation of the two input streams

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.DoubleStream#concat}}

## 参见

- {{Jref java.util.stream.DoubleStream#allMatch}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.DoubleStream#anyMatch}} —— 同类的方法，放在一起看更清楚
- [`DoubleStream`](../index.md) —— 这个类型的全部成员