---
title: emptySpliterator()
compat: java.util.Spliterators#emptySpliterator
---

# emptySpliterator()

```java
public static Spliterator<T> emptySpliterator()
```

## 描述

`Spliterators` 的 **`emptySpliterator`** 创建一个不含任何元素的空 `Spliterator<T>`。

它适合在「本该返回一个 spliterator，但当前没有元素」时作为空结果：调用方不必特判 `null`，遍历逻辑会立即结束。

## 返回值

返回一个空的 `Spliterator<T>`。它总是报告 `SIZED` 与 `SUBSIZED` 特征，`estimateSize()` 为 `0`；`trySplit()` 总是返回 `null`；`tryAdvance` 对任何动作都返回 `false`；`forEachRemaining` 不会调用动作。类型参数由调用方按目标元素类型指定。

## 示例

**空 spliterator 的大小估计、特征与遍历行为**

<!-- doctest java/util/Spliterators/SpliteratorsJob071.java#empty-spliterator -->
```java
Spliterator<String> empty = Spliterators.emptySpliterator();
System.out.println("estimateSize: " + empty.estimateSize());
// => estimateSize: 0
System.out.println("SIZED|SUBSIZED: " + empty.hasCharacteristics(Spliterator.SIZED | Spliterator.SUBSIZED));
// => SIZED|SUBSIZED: true
System.out.println("trySplit: " + empty.trySplit());
// => trySplit: null
System.out.println("tryAdvance: " + empty.tryAdvance(s -> { }));
// => tryAdvance: false
final StringBuilder emptySeen = new StringBuilder();
empty.forEachRemaining(emptySeen::append);
System.out.println("forEachRemaining 收集到内容: [" + emptySeen + "]");
// => forEachRemaining 收集到内容: []
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Spliterators#emptySpliterator}}

## 参见

- {{Jref java.util.Spliterators#emptyIntSpliterator}} —— `int` 基本类型版本
- {{Jref java.util.Spliterators#emptyLongSpliterator}} —— `long` 基本类型版本
- {{Jref java.util.Spliterators#emptyDoubleSpliterator}} —— `double` 基本类型版本
- [`Spliterators`](../index.md) —— 这个类型的全部成员
