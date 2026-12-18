---
title: pollLastEntry()
compat: java.util.TreeMap#pollLastEntry
---

# pollLastEntry()

```java
public Map.Entry<K, V> pollLastEntry()
```

## 描述

`TreeMap` 的 **`pollLastEntry()`** 删除并返回键最大的键值对；map 为空时返回 `null`。和只读的 {{Jref java.util.TreeMap#lastEntry}} 不同，它会真正把条目从 map 里移除。

## 返回值

返回类型是 `Map.Entry<K, V>`：被移除的最大键条目（移除前值的快照，不支持 `setValue`）；map 为空时返回 `null`。调用之后，该键不再存在于 map 中。

## 示例

依次弹出最大条目，map 随之缩小：

<!-- doctest java/util/TreeMap/TreeMapNavigable.java#pollLastEntry-basic -->
```java
TreeMap<String, Integer> pollLastMap = new TreeMap<String, Integer>();
pollLastMap.put("b", 2);
pollLastMap.put("a", 1);
pollLastMap.put("c", 3);
Map.Entry<String, Integer> lastPolled = pollLastMap.pollLastEntry();
System.out.println("pollLastEntry -> " + lastPolled + "，剩余 " + pollLastMap);
// => pollLastEntry -> c=3，剩余 {a=1, b=2}
System.out.println("再 poll 一次 -> " + pollLastMap.pollLastEntry() + "，剩余 " + pollLastMap);
// => 再 poll 一次 -> b=2，剩余 {a=1}
```
<!-- /doctest -->

空 map 返回 `null`：

<!-- doctest java/util/TreeMap/TreeMapNavigable.java#pollLastEntry-empty -->
```java
System.out.println("空 map pollLastEntry -> " + new TreeMap<String, Integer>().pollLastEntry());
// => 空 map pollLastEntry -> null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeMap#pollLastEntry}}

## 参见

- {{Jref java.util.TreeMap#lastEntry}}：只读地取最大条目
- {{Jref java.util.TreeMap#pollFirstEntry}}：弹出最小条目
- {{Jref java.util.TreeMap#firstEntry}}：只读取最小条目
- {{Jref java.util.TreeMap#remove}}：按键删除映射
- [`TreeMap`](../index.md)：这个类型的全部成员
