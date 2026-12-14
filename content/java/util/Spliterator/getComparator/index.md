---
title: getComparator()
compat: java.util.Spliterator#getComparator
generated: true
---

# getComparator()

`Spliterator` 的 `getComparator` 是实例方法，不接收参数，返回 `Comparator<? super T>`。

```java
public Comparator<? super T> getComparator()
```

> 规范原文：If this Spliterator's source is #SORTED by a Comparator, returns that Comparator. If the source is SORTED in order, returns null. Otherwise, if the source is not SORTED, throws IllegalStateException

## 返回值

a Comparator, or null if the elements are sorted in the natural order

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the spliterator does not report a characteristic of SORTED | `IllegalStateException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Spliterator#getComparator}}

## 参见

- {{Jref java.util.Spliterator#characteristics}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Spliterator#estimateSize}} —— 同类的方法，放在一起看更清楚
- [`Spliterator`](../index.md) —— 这个类型的全部成员