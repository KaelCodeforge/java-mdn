---
title: synchronizedNavigableMap()
compat: java.util.Collections#synchronizedNavigableMap
---

# synchronizedNavigableMap()

```java
public static NavigableMap<K, V> synchronizedNavigableMap(java.util.NavigableMap<K, V> map)
```

## 描述

`Collections.synchronizedNavigableMap` 返回一个由指定可导航映射支持的**同步（线程安全）可导航映射**视图。为了保证金访问是串行的，对底层可导航映射的**所有**访问都必须通过返回的映射（或它的视图）进行。

它保留 `NavigableMap` 的导航方法（`lowerEntry`、`floorEntry`、`ceilingEntry`、`higherEntry`、`descendingMap` 等）以及 `firstEntry`、`lastEntry` 等有序映射方法，并给每次访问加上同一把锁。

遍历返回映射的任何集合视图，或者它的 `subMap`、`headMap`、`tailMap` 视图的集合视图时，必须手动在**返回的原映射**上加锁，而不是在子视图上加锁：

```java
NavigableMap<String, Integer> m = Collections.synchronizedNavigableMap(new TreeMap<String, Integer>());
NavigableMap<String, Integer> sub = m.subMap("a", true, "m", false);
Set<String> keys = sub.keySet();   // 获取视图本身不必同步
synchronized (m) {                 // 锁的是 m，不是 sub 或 keys
    for (String key : keys) {
        // 必须在同步块内遍历
    }
}
```

不这样做可能导致不确定的行为。如果指定可导航映射可序列化，返回的可导航映射也可序列化。

## 参数

<dl class="api-list">
<dt><code>map</code></dt>
<dd>要被“包装”成同步可导航映射的底层可导航映射。传 <code>null</code> 会抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回指定可导航映射的同步视图：与底层映射共享数据，每个操作都经过同步的包装对象。它不是原映射本身。

## 示例

**通过视图读写、导航查询与同步块遍历**

<!-- doctest java/util/Collections/CollectionsJob013.java#synchronizedNavigableMap-view -->
```java
NavigableMap<String, Integer> backingNM = new TreeMap<>();
backingNM.put("b", 2);
backingNM.put("a", 1);
backingNM.put("c", 3);
NavigableMap<String, Integer> syncNM = Collections.synchronizedNavigableMap(backingNM);
syncNM.put("d", 4);
System.out.println("sync = " + syncNM);
// => sync = {a=1, b=2, c=3, d=4}
System.out.println("firstEntry = " + syncNM.firstEntry());
// => firstEntry = a=1
System.out.println("floorEntry(b) = " + syncNM.floorEntry("b"));
// => floorEntry(b) = b=2
System.out.println("descendingKeySet = " + syncNM.descendingKeySet());
// => descendingKeySet = [d, c, b, a]
NavigableMap<String, Integer> headNM = syncNM.headMap("c", true);
synchronized (syncNM) {
    System.out.println("headMap(c, true) 内 = " + new TreeMap<>(headNM));
// => headMap(c, true) 内 = {a=1, b=2, c=3}
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#synchronizedNavigableMap}}

## 参见

- {{Jref java.util.Collections#synchronizedSortedMap}}：同步有序映射视图
- {{Jref java.util.Collections#synchronizedMap}}：同步映射视图
- {{Jref java.util.Collections#unmodifiableNavigableMap}}：只读可导航映射视图
- [`Collections`](../index.md)：这个类型的全部成员
