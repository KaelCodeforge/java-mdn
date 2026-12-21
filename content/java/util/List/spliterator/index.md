---
title: spliterator()
compat: java.util.List#spliterator
---

# spliterator()

```java
public Spliterator<E> spliterator()
```

## 描述

`List` 的 **`spliterator()`** 创建一个遍历当前列表元素的 `Spliterator`，用于顺序或并行的批量遍历。

规范保证它报告两个特征值：

- `Spliterator.SIZED`：遍历前就能知道元素总数（`estimateSize()` 准确）；
- `Spliterator.ORDERED`：元素按列表的顺序遍历。

具体实现可以报告额外的特征值，并且应当在自己的文档里说明。默认实现通过列表的 `Iterator` 创建一个**延迟绑定**（late-binding）的 `Spliterator`，它继承了列表迭代器的 **fail-fast** 特性：遍历开始后如果列表被结构性修改，通常会抛 `ConcurrentModificationException`。默认创建出来的 `Spliterator` 还会额外报告 `Spliterator.SUBSIZED`。

绝大多数情况下不需要直接操作 `Spliterator`：顺序遍历用 `iterator()` 或 for-each 即可，需要并行流时用 `list.stream()` 或 `list.parallelStream()`，底层会自己获取 spliterator。

## 返回值

返回 `Spliterator<E>`：覆盖当前列表元素的拆分迭代器。

## 示例

<!-- doctest java/util/List/ListMembersJob048.java#spliterator-basic -->
```java
List<String> spList = new ArrayList<String>(Arrays.asList("a", "b", "c"));
Spliterator<String> sp = spList.spliterator();
System.out.println("SIZED -> " + sp.hasCharacteristics(Spliterator.SIZED));
// => SIZED -> true
System.out.println("ORDERED -> " + sp.hasCharacteristics(Spliterator.ORDERED));
// => ORDERED -> true
System.out.println("SUBSIZED -> " + sp.hasCharacteristics(Spliterator.SUBSIZED));
// => SUBSIZED -> true
System.out.println("estimateSize() -> " + sp.estimateSize());
// => estimateSize() -> 3
StringBuilder spSeen = new StringBuilder();
sp.forEachRemaining(s -> spSeen.append(s));
System.out.println("forEachRemaining -> " + spSeen);
// => forEachRemaining -> abc
Spliterator<String> sp2 = spList.spliterator();
sp2.tryAdvance(s -> spSeen.append("|").append(s));
System.out.println("tryAdvance 消费一个后 -> " + spSeen + "，estimateSize() -> " + sp2.estimateSize());
// => tryAdvance 消费一个后 -> abc|a，estimateSize() -> 2
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.List#spliterator}}

## 参见

- {{Jref java.util.List#iterator}} —— 普通顺序迭代器
- {{Jref java.util.Collection#spliterator}} —— `Collection` 上的 `spliterator` 约定
- [`java.util.Spliterator`](../../Spliterator/) —— 拆分迭代器接口的完整定义
- [`List`](../index.md) —— 这个类型的全部成员
