---
title: rangeClosed()
compat: java.util.stream.IntStream#rangeClosed
generated: true
---

# rangeClosed()

`IntStream` 的 `rangeClosed` 是静态方法，接收 2 个参数，返回 `IntStream`。

```java
public static IntStream rangeClosed(int startInclusive, int endInclusive)
```

> 规范原文：Returns a sequential ordered IntStream from startInclusive (inclusive) to endInclusive (inclusive) by an incremental step of 1

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>startInclusive</code></dt>
<dd>the (inclusive) initial value</dd>
<dt><code>endInclusive</code></dt>
<dd>the inclusive upper bound</dd>
</dl>

## 返回值

a sequential IntStream for the range of int elements

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.IntStream#rangeClosed}}

## 参见

- {{Jref java.util.stream.IntStream#allMatch}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.IntStream#anyMatch}} —— 同类的方法，放在一起看更清楚
- [`IntStream`](../index.md) —— 这个类型的全部成员