---
title: lastEntry()
compat: java.util.TreeMap#lastEntry
---

# lastEntry()

```java
public Map.Entry<K, V> lastEntry()
```

## 描述

`TreeMap` 的 **`lastEntry`** 返回与映射中最大键关联的键值对；映射为空时返回 `null`。

## 返回值

返回键最大的 `Map.Entry<K, V>`；映射为空时返回 `null`。返回的条目是映射快照，不支持 `Entry.setValue`，试图修改会抛 `UnsupportedOperationException`；要修改映射请用 `put`。

## 示例

**获取最大键的条目**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#lastEntry-basic -->
```java
TreeMap<Integer, String> lastMap = new TreeMap<>();
lastMap.put(20, "twenty");
lastMap.put(10, "ten");
lastMap.put(30, "thirty");
System.out.println("lastEntry -> " + lastMap.lastEntry());
// => lastEntry -> 30=thirty
System.out.println("key -> " + lastMap.lastEntry().getKey()
        + "，value -> " + lastMap.lastEntry().getValue());
// => key -> 30，value -> thirty
TreeMap<Integer, String> lastEmpty = new TreeMap<>();
System.out.println("空 map lastEntry -> " + lastEmpty.lastEntry());
// => 空 map lastEntry -> null
```
<!-- /doctest -->

**返回的条目是快照**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#lastEntry-snapshot -->
```java
TreeMap<Integer, String> lastSnap = new TreeMap<>();
lastSnap.put(1, "one");
Map.Entry<Integer, String> last = lastSnap.lastEntry();
try {
    last.setValue("uno");
} catch (UnsupportedOperationException e) {
    System.out.println("快照不支持 setValue -> " + e.getClass().getSimpleName());
// => 快照不支持 setValue -> UnsupportedOperationException
}
System.out.println("原 map 未变 -> " + lastSnap);
// => 原 map 未变 -> {1=one}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeMap#lastEntry}}

## 参见

- {{Jref java.util.TreeMap#lastKey}} —— 只返回最大键
- {{Jref java.util.TreeMap#firstEntry}} —— 最小键的条目
- {{Jref java.util.TreeMap#pollLastEntry}} —— 取出并移除最大条目
- [`TreeMap`](../index.md) —— 这个类型的全部成员
