---
title: spliterator()
compat: java.util.LinkedList#spliterator
---

# spliterator()

```java
public Spliterator<E> spliterator()
```

## 描述

创建一个覆盖本列表元素的 **`Spliterator`**（可分割迭代器），供 `Stream` 和并行遍历使用。这个 `Spliterator` 是**延迟绑定**（late-binding）且**快速失败**（fail-fast）的，并报告 `SIZED` 与 `ORDERED` 两个特征值。

要点：

- **延迟绑定**：`spliterator()` 返回时并不固定列表内容，迭代器要到第一次遍历时才绑定到当时的列表状态；在此之前对列表的修改会被看到。
- **快速失败**：遍历开始之后，如果列表被结构性地修改（增删元素），遍历会抛出 `ConcurrentModificationException`，而不是给出不确定的结果。
- **特征值**：报告 `Spliterator.SIZED`（有精确的 `estimateSize()`）与 `Spliterator.ORDERED`（按列表顺序遍历）。实现上还额外报告 `SUBSIZED`，并实现了 `trySplit()` 以支持有限度的并行拆分。

如果只是普通顺序遍历，直接用增强 `for` 或 `listIterator()` 即可；`spliterator()` 主要服务于 `list.stream()` / `list.parallelStream()` 这类管道。

## 返回值

返回一个覆盖本列表元素的 `Spliterator<E>`。它报告 `SIZED` 与 `ORDERED` 特征值（具体实现还报告 `SUBSIZED`），顺序与列表从第一个到最后一个元素一致。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 遍历开始后列表被结构性修改（快速失败机制） | `ConcurrentModificationException` |

## 示例

<!-- doctest java/util/LinkedList/LinkedListJob31.java#spliterator-basic -->
```java
LinkedList<String> list12 = new LinkedList<>(Arrays.asList("a", "b", "c", "d"));
Spliterator<String> spliterator = list12.spliterator();
System.out.println("ORDERED = " + spliterator.hasCharacteristics(Spliterator.ORDERED));
// => ORDERED = true
System.out.println("SIZED = " + spliterator.hasCharacteristics(Spliterator.SIZED));
// => SIZED = true
System.out.println("SUBSIZED = " + spliterator.hasCharacteristics(Spliterator.SUBSIZED));
// => SUBSIZED = true
System.out.println("estimateSize() = " + spliterator.estimateSize());
// => estimateSize() = 4
StringBuilder first = new StringBuilder();
spliterator.tryAdvance(s -> first.append(s));
System.out.println("tryAdvance 取出 = " + first);
// => tryAdvance 取出 = a
System.out.println("之后 estimateSize() = " + spliterator.estimateSize());
// => 之后 estimateSize() = 3
StringBuilder rest = new StringBuilder();
spliterator.forEachRemaining(s -> rest.append(s));
System.out.println("forEachRemaining 剩余 = " + rest);
// => forEachRemaining 剩余 = bcd
```
<!-- /doctest -->

空列表上的 `Spliterator` 没有元素可提供：

<!-- doctest java/util/LinkedList/LinkedListJob31.java#spliterator-empty -->
```java
LinkedList<String> emptyList = new LinkedList<>();
Spliterator<String> emptySpliterator = emptyList.spliterator();
System.out.println("空列表 estimateSize() = " + emptySpliterator.estimateSize());
// => 空列表 estimateSize() = 0
System.out.println("空列表 tryAdvance 返回 = " + emptySpliterator.tryAdvance(s -> { }));
// => 空列表 tryAdvance 返回 = false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedList#spliterator}}

## 参见

- {{Jref java.util.LinkedList#listIterator}}：普通的双向列表迭代器
- {{Jref java.util.LinkedList#descendingIterator}}：逆序遍历的迭代器
- {{Jref java.util.LinkedList#toArray}}：把元素拷贝到数组
- [`LinkedList`](../index.md) —— 这个类型的全部成员
