---
title: tailSet()
compat: java.util.SortedSet#tailSet
---

# tailSet()

```java
public abstract SortedSet<E> tailSet(E fromElement)
```

## 描述

返回本集合中**大于或等于** `fromElement` 的那一部分元素构成的视图。

视图支持原集合支持的全部可选集合操作。尝试向视图插入范围之外（小于 `fromElement`）的元素会抛出 `IllegalArgumentException`。

## 参数

<dl class="api-list">
<dt><code>fromElement</code></dt>
<dd>返回集合的低端点（包含）：结果包含所有大于或等于它的元素。</dd>
</dl>

## 返回值

返回一个 `SortedSet<E>` 视图，包含本集合中所有大于或等于 `fromElement` 的元素（按本集合的排序规则理解"大于或等于"）。

这个视图**由本集合支撑**，不是拷贝：视图与原集合共享底层数据，任一边的修改对另一边可见。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `fromElement` 与本集合的比较器不兼容；或者集合没有比较器时 `fromElement` 没有实现 `Comparable` | `ClassCastException` |
| `fromElement` 为 `null` 且本集合不允许 `null` 元素 | `NullPointerException` |
| 本集合本身已经是限定范围的视图，而 `fromElement` 落在其范围之外 | `IllegalArgumentException` |

实现类可以选择（但不强制）在 `fromElement` 无法与集合中现有元素比较时抛出 `ClassCastException`。

## 示例

<!-- doctest java/util/SortedSet/SortedSetJob081.java#tailSet-basic -->
```java
SortedSet<Integer> tailBase = new TreeSet<>(Arrays.asList(10, 20, 30, 40, 50));
SortedSet<Integer> tail = tailBase.tailSet(30);
System.out.println("tailSet(30)，含 30 -> " + tail);
// => tailSet(30)，含 30 -> [30, 40, 50]
tail.remove(40);
System.out.println("视图里移除 40 -> 视图 " + tail + "，原集合 -> " + tailBase);
// => 视图里移除 40 -> 视图 [30, 50]，原集合 -> [10, 20, 30, 50]
tailBase.add(60);
System.out.println("原集合里加 60 -> 视图 " + tail);
// => 原集合里加 60 -> 视图 [30, 50, 60]
try {
    tail.add(20);
} catch (IllegalArgumentException ex) {
    System.out.println("往视图加 20 -> " + ex.getClass().getSimpleName());
// => 往视图加 20 -> IllegalArgumentException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SortedSet#tailSet}}

## 参见

- {{Jref java.util.SortedSet#headSet}} —— 取严格小于某值的元素视图
- {{Jref java.util.SortedSet#subSet}} —— 同时限定上下端点
- [`SortedSet`](../index.md) —— 这个接口的全部成员
