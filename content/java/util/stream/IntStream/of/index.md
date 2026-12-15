---
title: of()
compat: java.util.stream.IntStream#of
generated: true
---

# of()

`IntStream` 的 `of` 是静态方法，接收 1 个参数，返回 `IntStream`，共 2 个重载。

```java
public static IntStream of(int value)
public static IntStream of(int[] values)
```

> 规范原文：Returns a sequential IntStream containing a single element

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

{{Compat java.util.stream.IntStream#of-int, java.util.stream.IntStream#of-int-2}}

## 参见

- {{Jref java.util.stream.IntStream#allMatch}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.IntStream#anyMatch}} —— 同类的方法，放在一起看更清楚
- [`IntStream`](../index.md) —— 这个类型的全部成员