---
title: firstKey()
compat: java.util.SortedMap#firstKey
---

# firstKey()

```java
public abstract K firstKey()
```

## 描述

`SortedMap` 的 **`firstKey()`** 返回当前映射中第一个（最低的）键。

## 返回值

返回本映射中当前第一个（最低的）键，类型为 `K`。按映射的排序规则确定「最低」；映射为空时抛出 `NoSuchElementException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 映射为空 | `NoSuchElementException` |

## 示例

**取最低键**

<!-- doctest java/util/SortedMap/SortedMapJob077.java#firstKey-basic -->
```java
SortedMap<String, Integer> firstScores = new TreeMap<>();
firstScores.put("carol", 80);
firstScores.put("alice", 95);
firstScores.put("bob", 70);
System.out.println("firstKey() -> " + firstScores.firstKey());
// => firstKey() -> alice
```
<!-- /doctest -->

**空映射抛 NoSuchElementException**

<!-- doctest java/util/SortedMap/SortedMapJob077.java#firstKey-empty -->
```java
SortedMap<String, Integer> firstEmpty = new TreeMap<>();
try {
    firstEmpty.firstKey();
} catch (NoSuchElementException e) {
    System.out.println("空 map 的 firstKey() 抛 -> " + e.getClass().getSimpleName());
// => 空 map 的 firstKey() 抛 -> NoSuchElementException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SortedMap#firstKey}}

## 参见

- {{Jref java.util.SortedMap#lastKey}} ：取最高键
- {{Jref java.util.SortedMap#comparator}} ：决定哪个键「最低」
- [`SortedMap`](../index.md) ：这个类型的全部成员
