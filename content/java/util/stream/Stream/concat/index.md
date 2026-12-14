---
title: concat()
compat: java.util.stream.Stream#concat
generated: true
---

# concat()

两条流首尾接成一条，惰性求值

`Stream` 的 `concat` 是静态方法，接收 2 个参数，返回 `Stream<T>`。

```java
public static Stream<T> concat(java.util.stream.Stream<? extends T>, java.util.stream.Stream<? extends T>)
```

> 规范原文：Creates a lazily concatenated stream whose elements are all the elements of the first stream followed by all the elements of the second stream. The resulting stream is ordered if both of the input streams are ordered, and parallel if either of the input streams is parallel. When the resulting stream is closed, the close handlers for both input streams are invoked

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>The type of stream elements</dd>
<dt><code>a</code></dt>
<dd>the first stream</dd>
<dt><code>b</code></dt>
<dd>the second stream</dd>
</dl>

## 返回值

the concatenation of the two input streams

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.Stream#concat}}

## 参见

- {{Jref java.util.stream.Stream#allMatch}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.Stream#anyMatch}} —— 同类的方法，放在一起看更清楚
- [`Stream`](../index.md) —— 这个类型的全部成员