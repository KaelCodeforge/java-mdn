---
title: emptySpliterator()
compat: java.util.Spliterators#emptySpliterator
generated: true
---

# emptySpliterator()

`Spliterators` 的 `emptySpliterator` 是静态方法，不接收参数，返回 `Spliterator<T>`。

```java
public static Spliterator<T> emptySpliterator()
```

> 规范原文：Creates an empty Spliterator The empty spliterator reports Spliterator#SIZED and Spliterator#SUBSIZED. Calls to java.util.Spliterator#trySplit() always return null

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>Type of elements</dd>
</dl>

## 返回值

An empty spliterator

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Spliterators#emptySpliterator}}

## 参见

- {{Jref java.util.Spliterators#emptyDoubleSpliterator}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Spliterators#emptyIntSpliterator}} —— 同类的方法，放在一起看更清楚
- [`Spliterators`](../index.md) —— 这个类型的全部成员