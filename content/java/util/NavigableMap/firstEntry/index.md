---
title: firstEntry()
compat: java.util.NavigableMap#firstEntry
---

# firstEntry()

```java
public abstract Map.Entry<K, V> firstEntry()
```

## 描述

`NavigableMap` 的 **`firstEntry`** 返回与 map 中最小键关联的键值对条目；map 为空时返回 `null`。

条目是映射在产生那一刻的快照，通常不支持 `Entry.setValue`；它不会从 map 中移除任何映射，移除并返回用 {{Jref java.util.NavigableMap#pollFirstEntry}}。

## 返回值

返回键最小的 `Map.Entry<K, V>`；map 为空时返回 `null`（与 `SortedMap.firstKey()` 对空 map 抛 `NoSuchElementException` 不同）。

## 示例

<!-- doctest java/util/NavigableMap/NavigableMapJob059.java#firstEntry -->
```java
NavigableMap<Integer, String> mapFirstEntry = sample();
System.out.println("firstEntry() -> " + mapFirstEntry.firstEntry());
// => firstEntry() -> 10=a
NavigableMap<Integer, String> emptyFirstEntry = new TreeMap<>();
System.out.println("空 map 的 firstEntry() -> " + emptyFirstEntry.firstEntry());
// => 空 map 的 firstEntry() -> null
```
<!-- /doctest -->

与 `firstKey()` 不同，空 map 上 `firstEntry()` 安静地返回 `null`；只取最小键也可以看父接口的 `firstKey()`，不过它在空 map 上会抛 `NoSuchElementException`。

## 版本兼容性

{{Compat java.util.NavigableMap#firstEntry}}

## 参见

- {{Jref java.util.NavigableMap#lastEntry}}：最大键的条目
- {{Jref java.util.NavigableMap#pollFirstEntry}}：移除并返回最小键的条目
- {{Jref java.util.NavigableMap#descendingMap}}：逆序视图，其 `firstEntry` 即原 map 的最大键
- [`NavigableMap`](../index.md) —— 这个接口的全部成员
