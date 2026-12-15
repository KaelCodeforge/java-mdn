---
title: of()
compat: java.util.stream.LongStream#of
generated: true
---

# of()

`LongStream` 的 `of` 是静态方法，接收 1 个参数，返回 `LongStream`，共 2 个重载。

```java
public static LongStream of(long value)
public static LongStream of(long[] values)
```

> 规范原文：Returns a sequential LongStream containing a single element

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

{{Compat java.util.stream.LongStream#of-long, java.util.stream.LongStream#of-long-2}}

## 参见

- {{Jref java.util.stream.LongStream#allMatch}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.LongStream#anyMatch}} —— 同类的方法，放在一起看更清楚
- [`LongStream`](../index.md) —— 这个类型的全部成员