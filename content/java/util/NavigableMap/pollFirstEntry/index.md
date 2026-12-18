---
title: pollFirstEntry()
compat: java.util.NavigableMap#pollFirstEntry
---

# pollFirstEntry()

```java
public abstract Map.Entry<K, V> pollFirstEntry()
```

## 描述

`NavigableMap` 的 **`pollFirstEntry`** 移除并返回与 map 中最小键关联的键值对条目；map 为空时返回 `null`。调用成功时 map 会少掉这一条映射，因此它是会修改 map 的方法。

条目是移除时的映射快照，通常不支持 `Entry.setValue`。

## 返回值

返回被移除的最小键 `Map.Entry<K, V>`；map 为空时返回 `null`，且不抛异常。

## 示例

<!-- doctest java/util/NavigableMap/NavigableMapJob059.java#pollFirstEntry -->
```java
NavigableMap<Integer, String> mapPollFirst = sample();
System.out.println("pollFirstEntry() -> " + mapPollFirst.pollFirstEntry());
// => pollFirstEntry() -> 10=a
System.out.println("poll 之后的 map -> " + mapPollFirst);
// => poll 之后的 map -> {20=b, 30=c, 40=d}
NavigableMap<Integer, String> emptyPollFirst = new TreeMap<>();
System.out.println("空 map 的 pollFirstEntry() -> " + emptyPollFirst.pollFirstEntry());
// => 空 map 的 pollFirstEntry() -> null
```
<!-- /doctest -->

与 {{Jref java.util.NavigableMap#firstEntry}} 的唯一区别是会**移除**该条目；空 map 返回 `null`。

## 版本兼容性

{{Compat java.util.NavigableMap#pollFirstEntry}}

## 参见

- {{Jref java.util.NavigableMap#firstEntry}}：只查看、不移除最小条目
- {{Jref java.util.NavigableMap#pollLastEntry}}：移除并返回最大条目
- [`NavigableMap`](../index.md) —— 这个接口的全部成员
