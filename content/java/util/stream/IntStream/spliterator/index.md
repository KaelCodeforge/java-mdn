---
title: spliterator()
compat: java.util.stream.IntStream#spliterator
---

# spliterator()

```java
public abstract Spliterator.OfInt spliterator()
```

## 描述

`IntStream` 的 **`spliterator()`** 返回遍历该流元素的 `Spliterator.OfInt`（官方定义：返回此流元素的分割迭代器，the element spliterator for this stream）。它是一个**终端操作**（terminal operation）：拿到并开始使用这个分割迭代器后，不应该再对这个流做其他操作，流也不能被重复消费。

大多数情况下不需要直接操作 `spliterator`；它是给自定义流源或需要绕过 Stream API 的并行算法用的底层接口。普通遍历用 `iterator()` 或终端操作即可。

返回的分割迭代器是对流源的**延迟绑定**视图：在开始遍历之前对源的修改，可能在遍历时反映出来。

不同类型的流源返回的分割迭代器特性不同，可以用 `hasCharacteristics` / `characteristics()` 查询（例如 `range` 返回的是有序、有大小、不可变的）；`estimateSize()` 给出剩余元素个数的估计，遍历完会变成 0。要并行处理元素，可以调用 `trySplit()` 拆成两半。

## 返回值

返回当前流元素的 `Spliterator.OfInt`（`Spliterator` 针对 `int` 的基本类型特化，用 `tryAdvance` / `forEachRemaining` 的 `IntConsumer` 版本）。

## 示例

<!-- doctest java/util/stream/IntStream/IntStreamJob24.java#spliterator-basic -->
```java
Spliterator.OfInt sp = IntStream.range(0, 3).spliterator();
System.out.println("estimateSize(): " + sp.estimateSize());
// => estimateSize(): 3
System.out.println("是否有序 ORDERED: " + sp.hasCharacteristics(Spliterator.ORDERED));
// => 是否有序 ORDERED: true
int[] first = {-1};
boolean advanced = sp.tryAdvance((int value) -> first[0] = value);
System.out.println("tryAdvance: " + advanced + ", 取到 " + first[0]);
// => tryAdvance: true, 取到 0
StringBuilder rest = new StringBuilder();
sp.forEachRemaining((int value) -> rest.append(value).append(' '));
System.out.println("forEachRemaining: " + rest.toString().trim());
// => forEachRemaining: 1 2
System.out.println("消耗完后 estimateSize(): " + sp.estimateSize());
// => 消耗完后 estimateSize(): 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.IntStream#spliterator}}

## 参见

- {{Jref java.util.stream.IntStream#iterator}}：最基本的迭代器
- {{Jref java.util.stream.IntStream#toArray}}：一次性收集成数组
- [`IntStream`](../index.md)：这个类型的全部成员
