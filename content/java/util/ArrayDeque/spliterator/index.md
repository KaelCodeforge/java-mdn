---
title: spliterator()
compat: java.util.ArrayDeque#spliterator
---

# spliterator()

```java
public Spliterator<E> spliterator()
```

## 描述

`ArrayDeque` 的 **`spliterator()`** 为 deque 中的元素创建一个**延迟绑定**（late-binding）且**快速失败**（fail-fast）的 `Spliterator`。它报告四个特征值：`SIZED`、`SUBSIZED`、`ORDERED` 和 `NONNULL`。

延迟绑定意味着迭代器在创建时并不固定元素列表，而是到第一次遍历、第一次切分或第一次查询 `estimateSize()` 时才与 deque 绑定；快速失败意味着创建之后只要 deque 被结构性修改（除通过该 `Spliterator` 自身操作外），继续遍历通常抛 `ConcurrentModificationException`。与其他集合一样，快速失败只是尽力检测 bug 的机制，不能依赖它来保证正确性。

如果子类重写此方法，文档约定应说明是否报告了额外的特征值。

## 返回值

返回一个覆盖本 deque 元素的 `Spliterator<E>`，不为 `null`。它的特征包括：

| 特征 | 含义 |
|---|---|
| `ORDERED` | 按 deque 的顺序（从队头到队尾）遍历 |
| `SIZED` | `estimateSize()` 在遍历前给出准确的数量 |
| `SUBSIZED` | `trySplit()` 切出的各个子 `Spliterator` 也都是 `SIZED` |
| `NONNULL` | 元素都不为 `null`（`ArrayDeque` 禁止 `null`） |

## 示例

**特征值与遍历**

<!-- doctest java/util/ArrayDeque/ArrayDequeJob035.java#spliterator-basic -->
```java
ArrayDeque<String> source = new ArrayDeque<>(Arrays.asList("a", "b", "c"));
Spliterator<String> spliterator = source.spliterator();
System.out.println("ORDERED -> " + spliterator.hasCharacteristics(Spliterator.ORDERED));
// => ORDERED -> true
System.out.println("SIZED -> " + spliterator.hasCharacteristics(Spliterator.SIZED));
// => SIZED -> true
System.out.println("SUBSIZED -> " + spliterator.hasCharacteristics(Spliterator.SUBSIZED));
// => SUBSIZED -> true
System.out.println("NONNULL -> " + spliterator.hasCharacteristics(Spliterator.NONNULL));
// => NONNULL -> true
System.out.println("estimateSize() -> " + spliterator.estimateSize());
// => estimateSize() -> 3
StringBuilder visited = new StringBuilder();
spliterator.forEachRemaining(visited::append);
System.out.println("遍历顺序 -> " + visited);
// => 遍历顺序 -> abc
```
<!-- /doctest -->

**切分**

<!-- doctest java/util/ArrayDeque/ArrayDequeJob035.java#spliterator-split -->
```java
ArrayDeque<String> splitSource = new ArrayDeque<>(Arrays.asList("a", "b", "c", "d"));
Spliterator<String> right = splitSource.spliterator();
Spliterator<String> left = right.trySplit();
System.out.println("trySplit() 是否切分 -> " + (left != null));
// => trySplit() 是否切分 -> true
System.out.println("切分后 part 的 estimateSize() -> " + left.estimateSize());
// => 切分后 part 的 estimateSize() -> 2
System.out.println("切分后剩余 part 的 estimateSize() -> " + right.estimateSize());
// => 切分后剩余 part 的 estimateSize() -> 2
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ArrayDeque#spliterator}}

## 参见

- {{Jref java.util.ArrayDeque#iterator}}：普通的迭代器
- {{Jref java.util.ArrayDeque#toArray}}：把元素导出为数组
- [`ArrayDeque`](../index.md)：这个类型的全部成员
