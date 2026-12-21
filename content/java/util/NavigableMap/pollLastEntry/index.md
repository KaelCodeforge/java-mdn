---
title: pollLastEntry()
compat: java.util.NavigableMap#pollLastEntry
---

# pollLastEntry()

```java
public abstract Map.Entry<K, V> pollLastEntry()
```

## 描述

`NavigableMap` 的 **`pollLastEntry`** 移除并返回与 map 中最大键关联的键值对条目；map 为空时返回 `null`。调用成功时 map 会少掉这一条映射，因此它是会修改 map 的方法。

条目是移除时的映射快照，通常不支持 `Entry.setValue`。

## 返回值

返回被移除的最大键 `Map.Entry<K, V>`；map 为空时返回 `null`，且不抛异常。

## 示例

<!-- doctest java/util/NavigableMap/NavigableMapJob059.java#pollLastEntry -->
```java
NavigableMap<Integer, String> mapPollLast = sample();
System.out.println("pollLastEntry() -> " + mapPollLast.pollLastEntry());
// => pollLastEntry() -> 40=d
System.out.println("poll 之后的 map -> " + mapPollLast);
// => poll 之后的 map -> {10=a, 20=b, 30=c}
NavigableMap<Integer, String> emptyPollLast = new TreeMap<>();
System.out.println("空 map 的 pollLastEntry() -> " + emptyPollLast.pollLastEntry());
// => 空 map 的 pollLastEntry() -> null
```
<!-- /doctest -->

与 {{Jref java.util.NavigableMap#lastEntry}} 的唯一区别是会**移除**该条目；空 map 返回 `null`。

## 版本兼容性

{{Compat java.util.NavigableMap#pollLastEntry}}

## 参见

- {{Jref java.util.NavigableMap#lastEntry}}：只查看、不移除最大条目
- {{Jref java.util.NavigableMap#pollFirstEntry}}：移除并返回最小条目
- {{Jref java.util.NavigableMap#descendingMap}}：逆序视图上调用 `pollFirstEntry` 等价于原 map 的 `pollLastEntry`
- [`NavigableMap`](../index.md) —— 这个接口的全部成员
