---
title: pollFirstEntry()
compat: java.util.TreeMap#pollFirstEntry
---

# pollFirstEntry()

```java
public Map.Entry<K, V> pollFirstEntry()
```

## 描述

`TreeMap` 的 **`pollFirstEntry()`** 删除并返回键最小的键值对；map 为空时返回 `null`。和只读的 {{Jref java.util.TreeMap#firstEntry}} 不同，它会真正把条目从 map 里移除。

## 返回值

返回类型是 `Map.Entry<K, V>`：被移除的最小键条目（移除前值的快照，不支持 `setValue`）；map 为空时返回 `null`。调用之后，该键不再存在于 map 中。

## 示例

依次弹出最小条目，map 随之缩小：

<!-- doctest java/util/TreeMap/TreeMapNavigable.java#pollFirstEntry-basic -->
```java
TreeMap<String, Integer> pollFirstMap = new TreeMap<String, Integer>();
pollFirstMap.put("b", 2);
pollFirstMap.put("a", 1);
pollFirstMap.put("c", 3);
Map.Entry<String, Integer> firstPolled = pollFirstMap.pollFirstEntry();
System.out.println("pollFirstEntry -> " + firstPolled + "，剩余 " + pollFirstMap);
// => pollFirstEntry -> a=1，剩余 {b=2, c=3}
System.out.println("再 poll 一次 -> " + pollFirstMap.pollFirstEntry() + "，剩余 " + pollFirstMap);
// => 再 poll 一次 -> b=2，剩余 {c=3}
```
<!-- /doctest -->

空 map 返回 `null`：

<!-- doctest java/util/TreeMap/TreeMapNavigable.java#pollFirstEntry-empty -->
```java
System.out.println("空 map pollFirstEntry -> " + new TreeMap<String, Integer>().pollFirstEntry());
// => 空 map pollFirstEntry -> null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeMap#pollFirstEntry}}

## 参见

- {{Jref java.util.TreeMap#firstEntry}}：只读地取最小条目
- {{Jref java.util.TreeMap#pollLastEntry}}：弹出最大条目
- {{Jref java.util.TreeMap#lastEntry}}：只读取最大条目
- {{Jref java.util.TreeMap#remove}}：按键删除映射
- [`TreeMap`](../index.md)：这个类型的全部成员
