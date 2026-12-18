---
title: headSet()
compat: java.util.SortedSet#headSet
---

# headSet()

```java
public abstract SortedSet<E> headSet(E toElement)
```

## 描述

返回本集合中**严格小于** `toElement` 的那一部分元素构成的视图。

视图支持原集合支持的全部可选集合操作。视图只接受范围内的元素：尝试向视图插入范围之外的元素会抛出 `IllegalArgumentException`。

## 参数

<dl class="api-list">
<dt><code>toElement</code></dt>
<dd>返回集合的高端点（不包含）：结果只包含严格小于它的元素。</dd>
</dl>

## 返回值

返回一个 `SortedSet<E>` 视图，包含本集合中所有严格小于 `toElement` 的元素（如果元素按逆序比较器排序，"小于"按该比较器的顺序理解）。

这个视图**由本集合支撑**（backed by this set），不是一份拷贝：在视图中做的修改会反映到原集合，原集合的修改也会反映到视图中。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `toElement` 与本集合的比较器不兼容；或者集合没有比较器时 `toElement` 没有实现 `Comparable` | `ClassCastException` |
| `toElement` 为 `null` 且本集合不允许 `null` 元素 | `NullPointerException` |
| 本集合本身已经是限定范围的视图，而 `toElement` 落在其范围之外 | `IllegalArgumentException` |

实现类可以选择（但不强制）在 `toElement` 无法与集合中现有元素比较时抛出 `ClassCastException`。

## 示例

<!-- doctest java/util/SortedSet/SortedSetJob081.java#headSet-basic -->
```java
SortedSet<Integer> headBase = new TreeSet<>(Arrays.asList(10, 20, 30, 40, 50));
SortedSet<Integer> head = headBase.headSet(30);
System.out.println("headSet(30)，不含 30 -> " + head);
// => headSet(30)，不含 30 -> [10, 20]
head.add(25);
System.out.println("视图里加 25 -> " + head + "，原集合 -> " + headBase);
// => 视图里加 25 -> [10, 20, 25]，原集合 -> [10, 20, 25, 30, 40, 50]
headBase.add(15);
System.out.println("原集合里加 15 -> 视图 " + head);
// => 原集合里加 15 -> 视图 [10, 15, 20, 25]
try {
    head.add(30);
} catch (IllegalArgumentException ex) {
    System.out.println("往视图加 30 -> " + ex.getClass().getSimpleName());
// => 往视图加 30 -> IllegalArgumentException
}
SortedSet<String> headNulls = new TreeSet<>();
headNulls.add("a");
try {
    headNulls.headSet(null);
} catch (NullPointerException ex) {
    System.out.println("headSet(null) -> " + ex.getClass().getSimpleName());
// => headSet(null) -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SortedSet#headSet}}

## 参见

- {{Jref java.util.SortedSet#tailSet}} —— 取大于等于某值的元素视图
- {{Jref java.util.SortedSet#subSet}} —— 同时限定上下端点
- [`SortedSet`](../index.md) —— 这个接口的全部成员
