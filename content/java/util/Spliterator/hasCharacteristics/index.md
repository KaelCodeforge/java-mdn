---
title: hasCharacteristics()
compat: java.util.Spliterator#hasCharacteristics
generated: true
---

# hasCharacteristics()

`Spliterator` 的 `hasCharacteristics` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean hasCharacteristics(int characteristics)
```

> 规范原文：Returns a set of characteristics of this Spliterator and its elements. The result is represented as ORed values from #ORDERED, #DISTINCT, #SORTED, #SIZED, #NONNULL, #IMMUTABLE, #CONCURRENT, #SUBSIZED. Repeated calls to characteristics() on a given spliterator, prior to or in-between calls to trySplit, should always return the same result. If a Spliterator reports an inconsistent set of characteris…

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>characteristics</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

a representation of characteristics

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Spliterator#hasCharacteristics}}

## 参见

- {{Jref java.util.Spliterator#characteristics}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Spliterator#estimateSize}} —— 同类的方法，放在一起看更清楚
- [`Spliterator`](../index.md) —— 这个类型的全部成员