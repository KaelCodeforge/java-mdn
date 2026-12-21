---
title: checkedSortedSet()
compat: java.util.Collections#checkedSortedSet
---

# checkedSortedSet()

```java
public static SortedSet<E> checkedSortedSet(java.util.SortedSet<E> set, Class<E> type)
```

## 描述

`Collections.checkedSortedSet` 返回指定**有序集合**（`SortedSet`）的动态类型安全视图：插入错误类型的元素会立刻抛 `ClassCastException`。它保留 `SortedSet` 的排序访问方法（`first`、`last`、`headSet` 等）。返回的是指定集合的动态类型安全**视图**（不是副本，也不等于原对象）：通过视图插入类型不符的元素会立刻抛 `ClassCastException`。只要生成视图时底层集合里没有类型错误的元素，并且之后都通过视图访问，就能保证底层集合不会混入错误类型的元素。视图与底层共享数据，通过底层做的修改在视图里同样可见。视图不把 `hashCode` / `equals` 委托给底层集合，而是使用 `Object` 的默认实现（为了保持 Set/List 的契约）。底层可序列化时视图也可序列化；`null` 被视为任意引用类型的合法值，底层允许插 `null` 时视图也允许。

## 参数

<dl class="api-list">
<dt><code>set</code></dt>
<dd>要包成类型安全视图的有序集合，不能为 <code>null</code>。</dd>
<dt><code>type</code></dt>
<dd>视图允许存放的元素类型，不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `SortedSet<E>`：指定有序集合的动态类型安全视图。写入错误类型抛 `ClassCastException`；视图与底层集合共享数据。

## 示例

**有序集合操作**

<!-- doctest java/util/Collections/CollectionsMembers011.java#checkedSortedSet-basic -->
```java
SortedSet<Integer> sortedSet = new TreeSet<Integer>();
SortedSet<Integer> checkedSortedSet = Collections.checkedSortedSet(sortedSet, Integer.class);
checkedSortedSet.add(3);
checkedSortedSet.add(1);
checkedSortedSet.add(2);
System.out.println("checkedSortedSet -> " + checkedSortedSet
        + "，first -> " + checkedSortedSet.first() + "，last -> " + checkedSortedSet.last());
// => checkedSortedSet -> [1, 2, 3]，first -> 1，last -> 3
```
<!-- /doctest -->

**插入错误类型**

<!-- doctest java/util/Collections/CollectionsMembers011.java#checkedSortedSet-wrong-type -->
```java
SortedSet<Integer> backingSortedSet = new TreeSet<Integer>(Arrays.asList(1, 2, 3));
SortedSet rawSortedSet = (SortedSet) Collections.checkedSortedSet(backingSortedSet, Integer.class);
try {
    rawSortedSet.add("bad");
} catch (ClassCastException e) {
    System.out.println("插入错误类型 -> " + e.getClass().getSimpleName());
// => 插入错误类型 -> ClassCastException
}
System.out.println("checkedSortedSet 仍为 -> " + rawSortedSet);
// => checkedSortedSet 仍为 -> [1, 2, 3]

// ---------- copy ----------
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#checkedSortedSet}}

## 参见

- {{Jref java.util.Collections#checkedSet}}：`Set` 版本
- {{Jref java.util.Collections#checkedNavigableSet}}：`NavigableSet` 版本
- {{Jref java.util.Collections#checkedCollection}}：类型安全视图的通用说明

- [`Collections`](../index.md)
