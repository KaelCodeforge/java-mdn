---
title: spliterator()
compat: java.util.PriorityQueue#spliterator
---

# spliterator()

```java
public final Spliterator<E> spliterator()
```

## 描述

`PriorityQueue` 的 **`spliterator`** 创建一个**延迟绑定**（late-binding）且 **fail-fast** 的 `Spliterator`，用来遍历队列中的元素。

这个 `Spliterator` 报告 `SIZED`、`SUBSIZED` 和 `NONNULL` 三种特征：它知道准确的大小、可以拆分成同样知道大小的子拆分器，并且遍历出的元素都非 `null`。拆分与遍历基于底层数组，元素顺序同样没有保证。重写实现应当说明额外报告的特征值。

## 返回值

返回一个遍历该队列元素的 `Spliterator<E>`。它报告 `SIZED`、`SUBSIZED`、`NONNULL`；延迟绑定意味着创建之后再修改队列，拆分器在首次遍历时能感知到最新状态（fail-fast 会在检测到并发修改时抛出 `ConcurrentModificationException`）。

## 示例

**查看特征并遍历**

<!-- doctest java/util/PriorityQueue/PriorityQueueJob065.java#spliterator-basic -->
```java
PriorityQueue<Integer> splQueue = new PriorityQueue<>(Arrays.asList(4, 1, 3, 2));
Spliterator<Integer> spl = splQueue.spliterator();
System.out.println("特性含 SIZED/SUBSIZED/NONNULL -> " + spl.hasCharacteristics(Spliterator.SIZED | Spliterator.SUBSIZED | Spliterator.NONNULL));
// => 特性含 SIZED/SUBSIZED/NONNULL -> true
System.out.println("estimateSize -> " + spl.estimateSize());
// => estimateSize -> 4
List<Integer> splSeen = new ArrayList<>();
spl.forEachRemaining(splSeen::add);
Collections.sort(splSeen);
System.out.println("遍历到全部元素(排序后) -> " + splSeen);
// => 遍历到全部元素(排序后) -> [1, 2, 3, 4]
Spliterator<Integer> whole = splQueue.spliterator();
Spliterator<Integer> left = whole.trySplit();
List<Integer> splitSeen = new ArrayList<>();
if (left != null) {
    left.forEachRemaining(splitSeen::add);
}
whole.forEachRemaining(splitSeen::add);
Collections.sort(splitSeen);
System.out.println("trySplit 非空且合并后仍是全部元素 -> " + (left != null) + "，" + splitSeen);
// => trySplit 非空且合并后仍是全部元素 -> true，[1, 2, 3, 4]
```
<!-- /doctest -->

拆分器报告 `SIZED`、`SUBSIZED`、`NONNULL`，`estimateSize()` 给出元素个数；`trySplit` 切出的两半合起来仍然覆盖全部元素。

## 版本兼容性

{{Compat java.util.PriorityQueue#spliterator}}

## 参见

- {{Jref java.util.PriorityQueue#iterator}} —— 普通迭代器
- [`Spliterator`](../../Spliterator/) —— 拆分迭代器接口
- [`PriorityQueue`](../index.md) —— 这个类型的全部成员
