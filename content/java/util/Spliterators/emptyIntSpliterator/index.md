---
title: emptyIntSpliterator()
compat: java.util.Spliterators#emptyIntSpliterator
---

# emptyIntSpliterator()

```java
public static Spliterator.OfInt emptyIntSpliterator()
```

## 描述

`Spliterators` 的 **`emptyIntSpliterator`** 创建一个不含任何元素的空 `Spliterator.OfInt`。

它返回的是 `int` 基本类型特化的空 spliterator，可以直接与 `IntConsumer` 或 `PrimitiveIterator.OfInt` 配合使用，不需要装箱。

## 返回值

返回一个空的 `Spliterator.OfInt`。它总是报告 `SIZED` 与 `SUBSIZED` 特征，`estimateSize()` 为 `0`；`trySplit()` 总是返回 `null`；`tryAdvance(IntConsumer)` 对任何动作都返回 `false`；`forEachRemaining` 不会调用动作。

## 示例

**空 `OfInt` spliterator 的大小估计、特征与遍历行为**

<!-- doctest java/util/Spliterators/SpliteratorsJob071.java#empty-int-spliterator -->
```java
Spliterator.OfInt emptyInt = Spliterators.emptyIntSpliterator();
System.out.println("estimateSize: " + emptyInt.estimateSize());
// => estimateSize: 0
System.out.println("SIZED|SUBSIZED: " + emptyInt.hasCharacteristics(Spliterator.SIZED | Spliterator.SUBSIZED));
// => SIZED|SUBSIZED: true
System.out.println("trySplit: " + emptyInt.trySplit());
// => trySplit: null
System.out.println("tryAdvance: " + emptyInt.tryAdvance((int v) -> { }));
// => tryAdvance: false
final StringBuilder emptyIntSeen = new StringBuilder();
emptyInt.forEachRemaining((int v) -> emptyIntSeen.append(v));
System.out.println("forEachRemaining 收集到内容: [" + emptyIntSeen + "]");
// => forEachRemaining 收集到内容: []
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Spliterators#emptyIntSpliterator}}

## 参见

- {{Jref java.util.Spliterators#emptySpliterator}} —— 对象类型版本
- {{Jref java.util.Spliterators#emptyLongSpliterator}} —— `long` 基本类型版本
- {{Jref java.util.Spliterators#emptyDoubleSpliterator}} —— `double` 基本类型版本
- [`Spliterators`](../index.md) —— 这个类型的全部成员
