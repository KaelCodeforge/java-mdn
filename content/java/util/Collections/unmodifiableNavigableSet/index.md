---
title: unmodifiableNavigableSet()
compat: java.util.Collections#unmodifiableNavigableSet
---

# unmodifiableNavigableSet()

```java
public static NavigableSet<T> unmodifiableNavigableSet(java.util.NavigableSet<T> set)
```

## 描述

`Collections.unmodifiableNavigableSet` 返回指定可导航集合的**不可修改视图**。它让模块可以把内部可导航集合以“只读”的方式交给调用方：查询操作直接读到底层集合，而任何修改视图的尝试，无论直接调用、通过迭代器，还是通过 `subSet`、`headSet`、`tailSet` 视图，都会抛 `UnsupportedOperationException`。

它是**视图**而不是副本：通过原始引用对底层集合做的修改，会反映在返回的集合上。导航方法（如 `lower`、`floor`、`ceiling`、`higher`、`descendingSet`）仍然可用，只是其中会改动集合的操作（如 `pollFirst`、`pollLast`）被禁止。

如果指定可导航集合可序列化，返回的可导航集合也可序列化。

## 参数

<dl class="api-list">
<dt><code>set</code></dt>
<dd>要为其返回不可修改视图的底层可导航集合。传 <code>null</code> 会抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回指定可导航集合的不可修改视图：与底层集合共享数据，读操作透传，任何写入或删除（包括 `headSet` 等子视图上的写入）都抛 `UnsupportedOperationException`。它是新对象，不是原集合本身。

## 示例

**底层修改可见、视图与子视图都禁止写入**

<!-- doctest java/util/Collections/CollectionsJob013.java#unmodifiableNavigableSet-view -->
```java
NavigableSet<String> backingUNS = new TreeSet<>(Arrays.asList("a", "b", "c"));
NavigableSet<String> viewUNS = Collections.unmodifiableNavigableSet(backingUNS);
backingUNS.add("d");
System.out.println("view = " + viewUNS);
// => view = [a, b, c, d]
System.out.println("ceiling(b) = " + viewUNS.ceiling("b"));
// => ceiling(b) = b
System.out.println("descendingSet = " + viewUNS.descendingSet());
// => descendingSet = [d, c, b, a]
try {
    viewUNS.add("e");
} catch (UnsupportedOperationException e) {
    System.out.println("add -> " + e.getClass().getSimpleName());
// => add -> UnsupportedOperationException
}
try {
    viewUNS.pollFirst();
} catch (UnsupportedOperationException e) {
    System.out.println("pollFirst -> " + e.getClass().getSimpleName());
// => pollFirst -> UnsupportedOperationException
}
try {
    viewUNS.headSet("b", true).clear();
} catch (UnsupportedOperationException e) {
    System.out.println("headSet.clear -> " + e.getClass().getSimpleName());
// => headSet.clear -> UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#unmodifiableNavigableSet}}

## 参见

- {{Jref java.util.Collections#unmodifiableSortedSet}}：不可修改有序集合视图
- {{Jref java.util.Collections#unmodifiableSet}}：不可修改集合视图
- {{Jref java.util.Collections#synchronizedNavigableSet}}：同步可导航集合视图
- [`Collections`](../index.md)：这个类型的全部成员
