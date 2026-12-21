---
title: checkedNavigableSet()
compat: java.util.Collections#checkedNavigableSet
---

# checkedNavigableSet()

```java
public static NavigableSet<E> checkedNavigableSet(java.util.NavigableSet<E> set, Class<E> type)
```

## 描述

`Collections.checkedNavigableSet` 返回指定**可导航集合**（`NavigableSet`）的动态类型安全视图：插入错误类型的元素会立刻抛 `ClassCastException`。它保留 `NavigableSet` 的导航方法，适合 `TreeSet` 这类有序集合。返回的是指定集合的动态类型安全**视图**（不是副本，也不等于原对象）：通过视图插入类型不符的元素会立刻抛 `ClassCastException`。只要生成视图时底层集合里没有类型错误的元素，并且之后都通过视图访问，就能保证底层集合不会混入错误类型的元素。视图与底层共享数据，通过底层做的修改在视图里同样可见。视图不把 `hashCode` / `equals` 委托给底层集合，而是使用 `Object` 的默认实现（为了保持 Set/List 的契约）。底层可序列化时视图也可序列化；`null` 被视为任意引用类型的合法值，底层允许插 `null` 时视图也允许。

## 参数

<dl class="api-list">
<dt><code>set</code></dt>
<dd>要包成类型安全视图的可导航集合，不能为 <code>null</code>。</dd>
<dt><code>type</code></dt>
<dd>视图允许存放的元素类型，不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `NavigableSet<E>`：指定可导航集合的动态类型安全视图。写入错误类型抛 `ClassCastException`；视图与底层集合共享数据。

## 示例

**导航方法**

<!-- doctest java/util/Collections/CollectionsMembers011.java#checkedNavigableSet-basic -->
```java
NavigableSet<Integer> treeSet = new TreeSet<Integer>();
NavigableSet<Integer> checkedNavSet = Collections.checkedNavigableSet(treeSet, Integer.class);
checkedNavSet.add(10);
checkedNavSet.add(20);
System.out.println("ceiling(15) -> " + checkedNavSet.ceiling(15) + "，floor(15) -> " + checkedNavSet.floor(15));
// => ceiling(15) -> 20，floor(15) -> 10
```
<!-- /doctest -->

**写入错误类型**

<!-- doctest java/util/Collections/CollectionsMembers011.java#checkedNavigableSet-wrong-type -->
```java
NavigableSet<Integer> backingNavSet = new TreeSet<Integer>(Arrays.asList(10, 20));
Set rawNavSet = (Set) Collections.checkedNavigableSet(backingNavSet, Integer.class);
try {
    rawNavSet.add("bad");
} catch (ClassCastException e) {
    System.out.println("插入错误类型 -> " + e.getClass().getSimpleName());
// => 插入错误类型 -> ClassCastException
}
System.out.println("checkedNavigableSet 仍为 -> " + rawNavSet);
// => checkedNavigableSet 仍为 -> [10, 20]

// ---------- checkedQueue ----------
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#checkedNavigableSet}}

## 参见

- {{Jref java.util.Collections#checkedSortedSet}}：`SortedSet` 版本
- {{Jref java.util.Collections#checkedSet}}：`Set` 版本
- {{Jref java.util.Collections#checkedCollection}}：类型安全视图的通用说明

- [`Collections`](../index.md)
