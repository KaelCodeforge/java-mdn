---
title: reducing()
compat: java.util.stream.Collectors#reducing
generated: true
---

# reducing()

`Collectors` 的 `reducing` 是静态方法，接收 1 个参数，返回 `Collector<T, ?, Optional<T>>`，共 3 个重载。

```java
public static Collector<T, ?, Optional<T>> reducing(java.util.function.BinaryOperator<T> op)
public static Collector<T, ?, T> reducing(T identity, java.util.function.BinaryOperator<T> op)
public static Collector<T, ?, U> reducing(U identity, java.util.function.Function<? super T, ? extends U> mapper, java.util.function.BinaryOperator<U> op)
```

> 规范原文：Returns a Collector which performs a reduction of its input elements under a specified BinaryOperator. The result is described as an Optional&lt;T&gt;

> 其余重载：Returns a Collector which performs a reduction of its input elements under a specified BinaryOperator using the provided identity

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>op</code></dt>
<dd>a BinaryOperator&lt;T&gt; used to reduce the input elements</dd>
<dt><code>identity</code></dt>
<dd>the identity value for the reduction (also, the value that is returned when there are no i…</dd>
<dt><code>mapper</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

a Collector which implements the reduction operation

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.Collectors#reducing-BinaryOperator, java.util.stream.Collectors#reducing-T-BinaryOperator, java.util.stream.Collectors#reducing-T-FunctionsuperT-extendsU-BinaryOperator}}

## 参见

- {{Jref java.util.stream.Collectors#averagingDouble}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.Collectors#averagingInt}} —— 同类的方法，放在一起看更清楚
- [`Collectors`](../index.md) —— 这个类型的全部成员