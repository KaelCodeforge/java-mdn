---
title: firstKey()
compat: java.util.TreeMap#firstKey
---

# firstKey()

```java
public K firstKey()
```

## 描述

`TreeMap` 的 **`firstKey`** 返回映射中当前最小的键（官方表述：返回此映射中当前第一个（最低）的键，the first (lowest) key currently in this map）。

## 返回值

返回当前映射中第一个（最小的）键，类型为 `K`。映射为空时不会返回，而是抛 `NoSuchElementException`。返回的是映射中已有的键对象，不是副本。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 映射为空 | `NoSuchElementException` |

## 示例

**最小键与空映射**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#firstKey-basic -->
```java
TreeMap<Integer, String> firstKeyMap = new TreeMap<>();
firstKeyMap.put(20, "twenty");
firstKeyMap.put(10, "ten");
firstKeyMap.put(30, "thirty");
System.out.println("firstKey -> " + firstKeyMap.firstKey());
// => firstKey -> 10
TreeMap<Integer, String> firstKeyEmpty = new TreeMap<>();
try {
    firstKeyEmpty.firstKey();
} catch (NoSuchElementException e) {
    System.out.println("空 map firstKey -> " + e.getClass().getSimpleName());
// => 空 map firstKey -> NoSuchElementException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeMap#firstKey}}

## 参见

- {{Jref java.util.TreeMap#lastKey}} —— 返回最大键
- {{Jref java.util.TreeMap#firstEntry}} —— 返回最小键对应的键值对
- [`TreeMap`](../index.md) —— 这个类型的全部成员
