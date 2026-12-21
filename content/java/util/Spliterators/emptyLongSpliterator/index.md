---
title: emptyLongSpliterator()
compat: java.util.Spliterators#emptyLongSpliterator
---

# emptyLongSpliterator()

```java
public static Spliterator.OfLong emptyLongSpliterator()
```

## 描述

`Spliterators` 的 **`emptyLongSpliterator`** 创建一个不含任何元素的空 `Spliterator.OfLong`。

它返回的是 `long` 基本类型特化的空 spliterator，可以直接与 `LongConsumer` 或 `PrimitiveIterator.OfLong` 配合使用，不需要装箱。

## 返回值

返回一个空的 `Spliterator.OfLong`。它总是报告 `SIZED` 与 `SUBSIZED` 特征，`estimateSize()` 为 `0`；`trySplit()` 总是返回 `null`；`tryAdvance(LongConsumer)` 对任何动作都返回 `false`；`forEachRemaining` 不会调用动作。

## 示例

**空 `OfLong` spliterator 的大小估计、特征与遍历行为**

<!-- doctest java/util/Spliterators/SpliteratorsJob071.java#empty-long-spliterator -->
```java
Spliterator.OfLong emptyLong = Spliterators.emptyLongSpliterator();
System.out.println("estimateSize: " + emptyLong.estimateSize());
// => estimateSize: 0
System.out.println("SIZED|SUBSIZED: " + emptyLong.hasCharacteristics(Spliterator.SIZED | Spliterator.SUBSIZED));
// => SIZED|SUBSIZED: true
System.out.println("trySplit: " + emptyLong.trySplit());
// => trySplit: null
System.out.println("tryAdvance: " + emptyLong.tryAdvance((long v) -> { }));
// => tryAdvance: false
final StringBuilder emptyLongSeen = new StringBuilder();
emptyLong.forEachRemaining((long v) -> emptyLongSeen.append(v));
System.out.println("forEachRemaining 收集到内容: [" + emptyLongSeen + "]");
// => forEachRemaining 收集到内容: []
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Spliterators#emptyLongSpliterator}}

## 参见

- {{Jref java.util.Spliterators#emptySpliterator}} —— 对象类型版本
- {{Jref java.util.Spliterators#emptyIntSpliterator}} —— `int` 基本类型版本
- {{Jref java.util.Spliterators#emptyDoubleSpliterator}} —— `double` 基本类型版本
- [`Spliterators`](../index.md) —— 这个类型的全部成员
