---
title: toCollection()
compat: java.util.stream.Collectors#toCollection
generated: true
---

# toCollection()

`Collectors` 的 `toCollection` 是静态方法，接收 1 个参数，返回 `Collector<T, ?, C>`。

```java
public static Collector<T, ?, C> toCollection(java.util.function.Supplier<C>)
```

> 规范原文：Returns a Collector that accumulates the input elements into a new Collection, in encounter order. The Collection is created by the provided factory

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>the type of the input elements</dd>
<dt><code>&lt;C&gt;</code></dt>
<dd>the type of the resulting Collection</dd>
<dt><code>collectionFactory</code></dt>
<dd>a Supplier which returns a new, empty Collection of the appropriate type</dd>
</dl>

## 返回值

a Collector which collects all the input elements into a Collection, in encounter order

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.Collectors#toCollection}}

## 参见

- {{Jref java.util.stream.Collectors#averagingDouble}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.Collectors#averagingInt}} —— 同类的方法，放在一起看更清楚
- [`Collectors`](../index.md) —— 这个类型的全部成员