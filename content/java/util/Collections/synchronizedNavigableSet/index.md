---
title: synchronizedNavigableSet()
compat: java.util.Collections#synchronizedNavigableSet
---

# synchronizedNavigableSet()

```java
public static NavigableSet<T> synchronizedNavigableSet(java.util.NavigableSet<T> set)
```

## 描述

`Collections.synchronizedNavigableSet` 返回一个由指定可导航集合支持的**同步（线程安全）可导航集合**视图。为了保证金访问是串行的，对底层可导航集合的**所有**访问都必须通过返回的集合（或它的视图）进行。

它保留 `NavigableSet` 的导航方法（`lower`、`floor`、`ceiling`、`higher`、`descendingSet` 等），并给每次访问加上同一把锁。

遍历返回的集合，或者它的 `subSet`、`headSet`、`tailSet` 的视图时，必须手动在**返回的原集合**上同步，而不是在子视图上同步：

```java
NavigableSet<Integer> s = Collections.synchronizedNavigableSet(new TreeSet<Integer>());
NavigableSet<Integer> head = s.headSet(100, true);
synchronized (s) {           // 锁的是 s，不是 head
    for (Integer x : head) {
        // 必须在同步块内遍历
    }
}
```

不这样做可能导致不确定的行为。如果指定可导航集合可序列化，返回的可导航集合也可序列化。

## 参数

<dl class="api-list">
<dt><code>set</code></dt>
<dd>要被“包装”成同步可导航集合的底层可导航集合。传 <code>null</code> 会抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回指定可导航集合的同步视图：与底层集合共享数据，每个操作都经过同步的包装对象。它不是原集合本身。

## 示例

**通过视图增删、导航查询与同步块遍历**

<!-- doctest java/util/Collections/CollectionsJob013.java#synchronizedNavigableSet-view -->
```java
NavigableSet<Integer> backingNS = new TreeSet<>(Arrays.asList(10, 20, 30));
NavigableSet<Integer> syncNS = Collections.synchronizedNavigableSet(backingNS);
syncNS.add(25);
System.out.println("sync = " + syncNS);
// => sync = [10, 20, 25, 30]
System.out.println("ceiling(22) = " + syncNS.ceiling(22));
// => ceiling(22) = 25
synchronized (syncNS) {
    System.out.println("同步块内降序遍历 = " + new ArrayList<>(syncNS.descendingSet()));
// => 同步块内降序遍历 = [30, 25, 20, 10]
}
System.out.println("headSet(25, true) = " + syncNS.headSet(25, true));
// => headSet(25, true) = [10, 20, 25]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#synchronizedNavigableSet}}

## 参见

- {{Jref java.util.Collections#synchronizedSortedSet}}：同步有序集合视图
- {{Jref java.util.Collections#synchronizedSet}}：同步集合视图
- {{Jref java.util.Collections#unmodifiableNavigableSet}}：只读可导航集合视图
- [`Collections`](../index.md)：这个类型的全部成员
