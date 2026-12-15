---
title: longStream()
compat: java.util.stream.StreamSupport#longStream
generated: true
---

# longStream()

把 Spliterator.OfLong 包成 LongStream

`StreamSupport` 的 `longStream` 是静态方法，接收 2 个参数，返回 `LongStream`，共 2 个重载。

```java
public static LongStream longStream(java.util.Spliterator.OfLong spliterator, boolean parallel)
public static LongStream longStream(java.util.function.Supplier<? extends java.util.Spliterator.OfLong> supplier, int characteristics, boolean parallel)
```

> 规范原文：Creates a new sequential or parallel LongStream from a Spliterator.OfLong. The spliterator is only traversed, split, or queried for estimated size after the terminal operation of the stream pipeline commences. It is strongly recommended the spliterator report a characteristic of IMMUTABLE or CONCURRENT, or be &lt;a href="../Spliterator.html#binding"&gt;late-binding&lt;/a&gt;. Otherwise, boolean) s…

> 其余重载：Creates a new sequential or parallel LongStream from a Supplier of Spliterator.OfLong. The Supplier#get() method will be invoked on the supplier no more than once, and only after the terminal operation of the stream pipeline commences. For spliterators that report a characteristic of IMMUTABLE or CO…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>spliterator</code></dt>
<dd>a Spliterator.OfLong describing the stream elements</dd>
<dt><code>parallel</code></dt>
<dd>if true then the returned stream is a parallel stream; if false the returned stream is a s…</dd>
<dt><code>supplier</code></dt>
<dd>a Supplier of a Spliterator.OfLong</dd>
<dt><code>characteristics</code></dt>
<dd>Spliterator characteristics of the supplied Spliterator.OfLong. The characteristics must b…</dd>
</dl>

## 返回值

a new sequential or parallel LongStream

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.StreamSupport#longStream-SpliteratorOfLong-boolean, java.util.stream.StreamSupport#longStream-Supplier-int-boolean}}

## 参见

- {{Jref java.util.stream.StreamSupport#doubleStream-SpliteratorOfDouble-boolean}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.StreamSupport#intStream-SpliteratorOfInt-boolean}} —— 同类的方法，放在一起看更清楚
- [`StreamSupport`](../index.md) —— 这个类型的全部成员