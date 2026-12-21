---
title: lastEntry()
compat: java.util.NavigableMap#lastEntry
---

# lastEntry()

```java
public abstract Map.Entry<K, V> lastEntry()
```

## 描述

`NavigableMap` 的 **`lastEntry`** 返回与 map 中最大键关联的键值对条目；map 为空时返回 `null`。

条目是映射在产生那一刻的快照，通常不支持 `Entry.setValue`；它不会从 map 中移除任何映射，移除并返回用 {{Jref java.util.NavigableMap#pollLastEntry}}。

## 返回值

返回键最大的 `Map.Entry<K, V>`；map 为空时返回 `null`。

## 示例

<!-- doctest java/util/NavigableMap/NavigableMapJob059.java#lastEntry -->
```java
NavigableMap<Integer, String> mapLastEntry = sample();
System.out.println("lastEntry() -> " + mapLastEntry.lastEntry());
// => lastEntry() -> 40=d
NavigableMap<Integer, String> emptyLastEntry = new TreeMap<>();
System.out.println("空 map 的 lastEntry() -> " + emptyLastEntry.lastEntry());
// => 空 map 的 lastEntry() -> null
```
<!-- /doctest -->

map 为空时返回 `null`，不会抛异常；需要「取出并删除」最大条目时用 {{Jref java.util.NavigableMap#pollLastEntry}}。

## 版本兼容性

{{Compat java.util.NavigableMap#lastEntry}}

## 参见

- {{Jref java.util.NavigableMap#firstEntry}}：最小键的条目
- {{Jref java.util.NavigableMap#pollLastEntry}}：移除并返回最大键的条目
- {{Jref java.util.NavigableMap#descendingMap}}：逆序视图，其 `lastEntry` 即原 map 的最小键
- [`NavigableMap`](../index.md) —— 这个接口的全部成员
