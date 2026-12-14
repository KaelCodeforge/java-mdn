---
title: empty()
compat: java.util.stream.Stream#empty
generated: true
---

# empty()

拿一条空流，比 new 一个集合再 stream() 干净

`Stream` 的 `empty` 是静态方法，不接收参数，返回 `Stream<T>`。

```java
public static Stream<T> empty()
```

> 规范原文：Returns an empty sequential Stream

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>the type of stream elements</dd>
</dl>

## 返回值

an empty sequential stream

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.Stream#empty}}

## 参见

- {{Jref java.util.stream.Stream#allMatch}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.Stream#anyMatch}} —— 同类的方法，放在一起看更清楚
- [`Stream`](../index.md) —— 这个类型的全部成员