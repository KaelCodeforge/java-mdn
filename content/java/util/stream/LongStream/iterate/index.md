---
title: iterate()
compat: java.util.stream.LongStream#iterate
generated: true
---

# iterate()

`LongStream` 的 `iterate` 是静态方法，接收 2 个参数，返回 `LongStream`。

```java
public static LongStream iterate(long seed, java.util.function.LongUnaryOperator function)
```

> 规范原文：Returns an infinite sequential ordered LongStream produced by iterative application of a function f to an initial element seed, producing a Stream consisting of seed, f(seed), f(f(seed)), etc. The first element (position 0) in the LongStream will be the provided seed. For n &gt; 0, the element at position n, will be the result of applying the function f to the element at position n - 1

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>seed</code></dt>
<dd>the initial element</dd>
<dt><code>function</code></dt>
<dd>a function to be applied to to the previous element to produce a new element</dd>
</dl>

## 返回值

a new sequential LongStream

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.LongStream#iterate}}

## 参见

- {{Jref java.util.stream.LongStream#allMatch}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.LongStream#anyMatch}} —— 同类的方法，放在一起看更清楚
- [`LongStream`](../index.md) —— 这个类型的全部成员