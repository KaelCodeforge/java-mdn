---
title: doubleStream()
compat: java.util.stream.StreamSupport#doubleStream
generated: true
---

# doubleStream()

把 Spliterator.OfDouble 包成 DoubleStream

`StreamSupport` 的 `doubleStream` 是静态方法，接收 2 个参数，返回 `DoubleStream`，共 2 个重载。

```java
public static DoubleStream doubleStream(java.util.Spliterator.OfDouble spliterator, boolean parallel)
public static DoubleStream doubleStream(java.util.function.Supplier<? extends java.util.Spliterator.OfDouble> supplier, int characteristics, boolean parallel)
```

> 规范原文：Creates a new sequential or parallel DoubleStream from a Spliterator.OfDouble. The spliterator is only traversed, split, or queried for estimated size after the terminal operation of the stream pipeline commences. It is strongly recommended the spliterator report a characteristic of IMMUTABLE or CONCURRENT, or be &lt;a href="../Spliterator.html#binding"&gt;late-binding&lt;/a&gt;. Otherwise, boolea…

> 其余重载：Creates a new sequential or parallel DoubleStream from a Supplier of Spliterator.OfDouble. The Supplier#get() method will be invoked on the supplier no more than once, and only after the terminal operation of the stream pipeline commences. For spliterators that report a characteristic of IMMUTABLE o…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>spliterator</code></dt>
<dd>A Spliterator.OfDouble describing the stream elements</dd>
<dt><code>parallel</code></dt>
<dd>if true then the returned stream is a parallel stream; if false the returned stream is a s…</dd>
<dt><code>supplier</code></dt>
<dd>A Supplier of a Spliterator.OfDouble</dd>
<dt><code>characteristics</code></dt>
<dd>Spliterator characteristics of the supplied Spliterator.OfDouble. The characteristics must…</dd>
</dl>

## 返回值

a new sequential or parallel DoubleStream

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.StreamSupport#doubleStream-SpliteratorOfDouble-boolean, java.util.stream.StreamSupport#doubleStream-Supplier-int-boolean}}

## 参见

- {{Jref java.util.stream.StreamSupport#intStream-SpliteratorOfInt-boolean}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.StreamSupport#longStream-SpliteratorOfLong-boolean}} —— 同类的方法，放在一起看更清楚
- [`StreamSupport`](../index.md) —— 这个类型的全部成员