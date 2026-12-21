---
title: synchronizedSortedSet()
compat: java.util.Collections#synchronizedSortedSet
---

# synchronizedSortedSet()

```java
public static SortedSet<T> synchronizedSortedSet(java.util.SortedSet<T> set)
```

## 描述

`Collections.synchronizedSortedSet` 返回一个由指定有序集合支持的**同步（线程安全）有序集合**视图。为了保证金访问是串行的，对底层有序集合的**所有**访问都必须通过返回的有序集合（或它的视图）进行。

它保留 `SortedSet` 的有序方法（`first`、`last`、`subSet`、`headSet`、`tailSet`、`comparator`），并给每次访问加上同一把锁。

遍历返回的集合，或者它的 `subSet`、`headSet`、`tailSet` 视图时，必须手动在**返回的原集合**上同步：

```java
SortedSet<String> s = Collections.synchronizedSortedSet(new TreeSet<String>());
SortedSet<String> head = s.headSet("m");
synchronized (s) {           // 锁的是 s，不是 head
    for (String x : head) {
        // 必须在同步块内遍历
    }
}
```

不这样做可能导致不确定的行为。如果指定有序集合可序列化，返回的有序集合也可序列化。

## 参数

<dl class="api-list">
<dt><code>set</code></dt>
<dd>要被“包装”成同步有序集合的底层有序集合。传 <code>null</code> 会抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回指定有序集合的同步视图：与底层集合共享数据，每个操作都经过同步的包装对象。它不是原集合本身。

## 示例

**通过视图增删、有序查询与同步块遍历**

<!-- doctest java/util/Collections/CollectionsJob013.java#synchronizedSortedSet-view -->
```java
SortedSet<String> backingSS = new TreeSet<>(Arrays.asList("banana", "apple", "cherry"));
SortedSet<String> syncSS = Collections.synchronizedSortedSet(backingSS);
syncSS.add("date");
System.out.println("sync = " + syncSS);
// => sync = [apple, banana, cherry, date]
System.out.println("first = " + syncSS.first() + ", last = " + syncSS.last());
// => first = apple, last = date
synchronized (syncSS) {
    System.out.println("同步块内遍历 headSet(cherry) = " + new ArrayList<>(syncSS.headSet("cherry")));
// => 同步块内遍历 headSet(cherry) = [apple, banana]
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#synchronizedSortedSet}}

## 参见

- {{Jref java.util.Collections#synchronizedNavigableSet}}：同步可导航集合视图
- {{Jref java.util.Collections#synchronizedSet}}：同步集合视图
- {{Jref java.util.Collections#unmodifiableSortedSet}}：只读有序集合视图
- [`Collections`](../index.md)：这个类型的全部成员
