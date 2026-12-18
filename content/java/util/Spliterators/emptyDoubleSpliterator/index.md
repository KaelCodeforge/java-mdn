---
title: emptyDoubleSpliterator()
compat: java.util.Spliterators#emptyDoubleSpliterator
---

# emptyDoubleSpliterator()

```java
public static Spliterator.OfDouble emptyDoubleSpliterator()
```

## 描述

`Spliterators` 的 **`emptyDoubleSpliterator`** 创建一个不含任何元素的空 `Spliterator.OfDouble`。

它返回的是 `double` 基本类型特化的空 spliterator，可以直接与 `DoubleConsumer` 或 `PrimitiveIterator.OfDouble` 配合使用，不需要装箱。

## 返回值

返回一个空的 `Spliterator.OfDouble`。它总是报告 `SIZED` 与 `SUBSIZED` 特征，`estimateSize()` 为 `0`；`trySplit()` 总是返回 `null`；`tryAdvance(DoubleConsumer)` 对任何动作都返回 `false`；`forEachRemaining` 不会调用动作。

## 示例

**空 `OfDouble` spliterator 的大小估计、特征与遍历行为**

<!-- doctest java/util/Spliterators/SpliteratorsJob071.java#empty-double-spliterator -->
```java
Spliterator.OfDouble emptyDouble = Spliterators.emptyDoubleSpliterator();
System.out.println("estimateSize: " + emptyDouble.estimateSize());
// => estimateSize: 0
System.out.println("SIZED|SUBSIZED: " + emptyDouble.hasCharacteristics(Spliterator.SIZED | Spliterator.SUBSIZED));
// => SIZED|SUBSIZED: true
System.out.println("trySplit: " + emptyDouble.trySplit());
// => trySplit: null
System.out.println("tryAdvance: " + emptyDouble.tryAdvance((double v) -> { }));
// => tryAdvance: false
final StringBuilder emptyDoubleSeen = new StringBuilder();
emptyDouble.forEachRemaining((double v) -> emptyDoubleSeen.append(v));
System.out.println("forEachRemaining 收集到内容: [" + emptyDoubleSeen + "]");
// => forEachRemaining 收集到内容: []
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Spliterators#emptyDoubleSpliterator}}

## 参见

- {{Jref java.util.Spliterators#emptySpliterator}} —— 对象类型版本
- {{Jref java.util.Spliterators#emptyIntSpliterator}} —— `int` 基本类型版本
- {{Jref java.util.Spliterators#emptyLongSpliterator}} —— `long` 基本类型版本
- [`Spliterators`](../index.md) —— 这个类型的全部成员
