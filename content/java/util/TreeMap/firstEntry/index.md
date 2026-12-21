---
title: firstEntry()
compat: java.util.TreeMap#firstEntry
---

# firstEntry()

```java
public Map.Entry<K, V> firstEntry()
```

## 描述

`TreeMap` 的 **`firstEntry`** 返回与映射中最小键关联的键值对；映射为空时返回 `null`。

## 返回值

返回键最小的 `Map.Entry<K, V>`；映射为空时返回 `null`。返回的条目是映射快照，不支持 `Entry.setValue`，试图修改会抛 `UnsupportedOperationException`；要修改映射请用 `put`。

## 示例

**获取最小键的条目**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#firstEntry-basic -->
```java
TreeMap<Integer, String> firstMap = new TreeMap<>();
firstMap.put(20, "twenty");
firstMap.put(10, "ten");
firstMap.put(30, "thirty");
System.out.println("firstEntry -> " + firstMap.firstEntry());
// => firstEntry -> 10=ten
System.out.println("key -> " + firstMap.firstEntry().getKey()
        + "，value -> " + firstMap.firstEntry().getValue());
// => key -> 10，value -> ten
TreeMap<Integer, String> firstEmpty = new TreeMap<>();
System.out.println("空 map firstEntry -> " + firstEmpty.firstEntry());
// => 空 map firstEntry -> null
```
<!-- /doctest -->

**返回的条目是快照**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#firstEntry-snapshot -->
```java
TreeMap<Integer, String> firstSnap = new TreeMap<>();
firstSnap.put(1, "one");
Map.Entry<Integer, String> first = firstSnap.firstEntry();
try {
    first.setValue("uno");
} catch (UnsupportedOperationException e) {
    System.out.println("快照不支持 setValue -> " + e.getClass().getSimpleName());
// => 快照不支持 setValue -> UnsupportedOperationException
}
System.out.println("原 map 未变 -> " + firstSnap);
// => 原 map 未变 -> {1=one}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeMap#firstEntry}}

## 参见

- {{Jref java.util.TreeMap#firstKey}} —— 只返回最小键
- {{Jref java.util.TreeMap#lastEntry}} —— 最大键的条目
- {{Jref java.util.TreeMap#pollFirstEntry}} —— 取出并移除最小条目
- [`TreeMap`](../index.md) —— 这个类型的全部成员
