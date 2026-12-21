---
title: unmodifiableSortedSet()
compat: java.util.Collections#unmodifiableSortedSet
---

# unmodifiableSortedSet()

```java
public static SortedSet<T> unmodifiableSortedSet(java.util.SortedSet<T> set)
```

## 描述

`Collections.unmodifiableSortedSet` 返回指定有序集合的**不可修改视图**。它让模块可以把内部有序集合以“只读”的方式交给调用方：查询操作直接读到底层集合，而任何修改视图的尝试，无论直接调用、通过迭代器，还是通过 `subSet`、`headSet`、`tailSet` 视图，都会抛 `UnsupportedOperationException`。

它是**视图**而不是副本：通过原始引用对底层集合做的修改，会反映在返回的集合上。有序方法（`first`、`last`、`comparator`、范围视图）仍然可用，只是范围视图上的写操作同样被禁止。

如果指定有序集合可序列化，返回的有序集合也可序列化。

## 参数

<dl class="api-list">
<dt><code>set</code></dt>
<dd>要为其返回不可修改视图的底层有序集合。传 <code>null</code> 会抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回指定有序集合的不可修改视图：与底层集合共享数据，读操作透传，任何写入或删除（包括 `tailSet` 等子视图上的写入）都抛 `UnsupportedOperationException`。它是新对象，不是原集合本身。

## 示例

**底层修改可见、视图与子视图都禁止写入**

<!-- doctest java/util/Collections/CollectionsJob013.java#unmodifiableSortedSet-view -->
```java
SortedSet<String> backingUSS = new TreeSet<>(Arrays.asList("a", "b"));
SortedSet<String> viewUSS = Collections.unmodifiableSortedSet(backingUSS);
backingUSS.add("c");
System.out.println("view = " + viewUSS);
// => view = [a, b, c]
System.out.println("last = " + viewUSS.last());
// => last = c
try {
    viewUSS.add("d");
} catch (UnsupportedOperationException e) {
    System.out.println("add -> " + e.getClass().getSimpleName());
// => add -> UnsupportedOperationException
}
try {
    viewUSS.tailSet("b").clear();
} catch (UnsupportedOperationException e) {
    System.out.println("tailSet.clear -> " + e.getClass().getSimpleName());
// => tailSet.clear -> UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#unmodifiableSortedSet}}

## 参见

- {{Jref java.util.Collections#unmodifiableNavigableSet}}：不可修改可导航集合视图
- {{Jref java.util.Collections#unmodifiableSet}}：不可修改集合视图
- {{Jref java.util.Collections#synchronizedSortedSet}}：同步有序集合视图
- [`Collections`](../index.md)：这个类型的全部成员
