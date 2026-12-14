---
title: emptyIntSpliterator()
compat: java.util.Spliterators#emptyIntSpliterator
generated: true
---

# emptyIntSpliterator()

`Spliterators` 的 `emptyIntSpliterator` 是静态方法，不接收参数，返回 `Spliterator.OfInt`。

```java
public static Spliterator.OfInt emptyIntSpliterator()
```

> 规范原文：Creates an empty Spliterator.OfInt The empty spliterator reports Spliterator#SIZED and Spliterator#SUBSIZED. Calls to java.util.Spliterator#trySplit() always return null

## 返回值

An empty spliterator

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Spliterators#emptyIntSpliterator}}

## 参见

- {{Jref java.util.Spliterators#emptyDoubleSpliterator}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Spliterators#emptyLongSpliterator}} —— 同类的方法，放在一起看更清楚
- [`Spliterators`](../index.md) —— 这个类型的全部成员