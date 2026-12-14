---
title: getExactSizeIfKnown()
compat: java.util.Spliterator#getExactSizeIfKnown
generated: true
---

# getExactSizeIfKnown()

`Spliterator` 的 `getExactSizeIfKnown` 是实例方法，不接收参数，返回 `long`。

```java
public long getExactSizeIfKnown()
```

> 规范原文：Returns an estimate of the number of elements that would be encountered by a #forEachRemaining traversal, or returns Long#MAX_VALUE if infinite, unknown, or too expensive to compute. If this Spliterator is #SIZED and has not yet been partially traversed or split, or this Spliterator is #SUBSIZED and has not yet been partially traversed, this estimate must be an accurate count of elements that woul…

## 返回值

the estimated size, or Long.MAX_VALUE if infinite, unknown, or too expensive to compute

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Spliterator#getExactSizeIfKnown}}

## 参见

- {{Jref java.util.Spliterator#characteristics}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Spliterator#estimateSize}} —— 同类的方法，放在一起看更清楚
- [`Spliterator`](../index.md) —— 这个类型的全部成员