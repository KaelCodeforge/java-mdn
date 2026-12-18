---
title: synchronizedSortedMap()
compat: java.util.Collections#synchronizedSortedMap
---

# synchronizedSortedMap()

```java
public static SortedMap<K, V> synchronizedSortedMap(java.util.SortedMap<K, V> map)
```

## 描述

`Collections.synchronizedSortedMap` 返回一个由指定有序映射支持的**同步（线程安全）有序映射**视图。为了保证金访问是串行的，对底层有序映射的**所有**访问都必须通过返回的有序映射（或它的视图）进行。

它保留 `SortedMap` 的有序方法（`firstKey`、`lastKey`、`subMap`、`headMap`、`tailMap`、`comparator`），并给每次访问加上同一把锁。

遍历返回映射的任何集合视图，或者它的 `subMap`、`headMap`、`tailMap` 视图的集合视图时，必须手动在**返回的原映射**上同步：

```java
SortedMap<String, Integer> m = Collections.synchronizedSortedMap(new TreeMap<String, Integer>());
SortedMap<String, Integer> sub = m.subMap("a", "m");
Set<String> keys = sub.keySet();   // 获取视图本身不必同步
synchronized (m) {                 // 锁的是 m，不是 sub 或 keys
    for (String key : keys) {
        // 必须在同步块内遍历
    }
}
```

不这样做可能导致不确定的行为。如果指定有序映射可序列化，返回的有序映射也可序列化。

## 参数

<dl class="api-list">
<dt><code>map</code></dt>
<dd>要被“包装”成同步有序映射的底层有序映射。传 <code>null</code> 会抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回指定有序映射的同步视图：与底层映射共享数据，每个操作都经过同步的包装对象。它不是原映射本身。

## 示例

**通过视图读写与有序查询**

<!-- doctest java/util/Collections/CollectionsJob013.java#synchronizedSortedMap-view -->
```java
SortedMap<String, Integer> backingSM = new TreeMap<>();
backingSM.put("c", 3);
backingSM.put("a", 1);
backingSM.put("b", 2);
SortedMap<String, Integer> syncSM = Collections.synchronizedSortedMap(backingSM);
syncSM.put("d", 4);
System.out.println("sync = " + syncSM);
// => sync = {a=1, b=2, c=3, d=4}
System.out.println("firstKey = " + syncSM.firstKey() + ", lastKey = " + syncSM.lastKey());
// => firstKey = a, lastKey = d
System.out.println("headMap(c) = " + new TreeMap<>(syncSM.headMap("c")));
// => headMap(c) = {a=1, b=2}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#synchronizedSortedMap}}

## 参见

- {{Jref java.util.Collections#synchronizedNavigableMap}}：同步可导航映射视图
- {{Jref java.util.Collections#synchronizedMap}}：同步映射视图
- {{Jref java.util.Collections#unmodifiableSortedMap}}：只读有序映射视图
- [`Collections`](../index.md)：这个类型的全部成员
