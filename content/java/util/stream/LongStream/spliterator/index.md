---
title: spliterator()
compat: java.util.stream.LongStream#spliterator
---

# spliterator()

```java
public abstract Spliterator.OfLong spliterator()
```

## 描述

`spliterator` 返回一个覆盖本流元素的、专门处理 `long` 原始值的分割迭代器 `Spliterator.OfLong`。它是继承自 `BaseStream` 的终结操作：调用后本流被消费，不能再用于其它终结操作。

Spliterator 的特性（如是否有序、是否有固定大小）由具体流决定，可通过 `characteristics()`、`hasCharacteristics(...)`、`estimateSize()` 查询。需要并行拆分时用 `trySplit()`；只是顺序遍历时用 `iterator()` 更方便。

## 返回值

返回本流的 `Spliterator.OfLong`，用于遍历或拆分元素（`tryAdvance`、`forEachRemaining`、`trySplit`）。返回的是原始类型特化的 spliterator，遍历时使用 `long` 值而不是装箱的 `Long`。

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamJob026.java#spliterator-basic -->
```java
Spliterator.OfLong spliterator = LongStream.of(10, 20, 30).spliterator();
System.out.println("estimateSize: " + spliterator.estimateSize());
// => estimateSize: 3
System.out.println("ORDERED: " + spliterator.hasCharacteristics(Spliterator.ORDERED));
// => ORDERED: true
System.out.println("NONNULL: " + spliterator.hasCharacteristics(Spliterator.NONNULL));
// => NONNULL: false
List<Long> visited = new ArrayList<Long>();
spliterator.forEachRemaining((long v) -> visited.add(v));
System.out.println("遍历结果: " + visited);
// => 遍历结果: [10, 20, 30]
Spliterator.OfLong next = LongStream.range(1, 5).spliterator();
List<Long> taken = new ArrayList<Long>();
boolean advanced = next.tryAdvance((long v) -> taken.add(v));
System.out.println("tryAdvance 返回: " + advanced);
// => tryAdvance 返回: true
System.out.println("取出的元素: " + taken);
// => 取出的元素: [1]
System.out.println("剩余 estimateSize: " + next.estimateSize());
// => 剩余 estimateSize: 3
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.LongStream#spliterator}}

## 参见

- {{Jref java.util.stream.LongStream#iterator}}：返回基础类型迭代器
- {{Jref java.util.stream.LongStream#sequential}}：返回顺序流
- {{Jref java.util.Spliterator}}：<code>Spliterator</code> 接口说明
- [`LongStream`](../index.md) —— 这个类型的全部成员
