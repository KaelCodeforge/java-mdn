---
title: lastKey()
compat: java.util.SortedMap#lastKey
---

# lastKey()

```java
public abstract K lastKey()
```

## 描述

`SortedMap` 的 **`lastKey()`** 返回当前映射中最后一个（最高的）键。

## 返回值

返回本映射中当前最后一个（最高的）键，类型为 `K`。按映射的排序规则确定「最高」；映射为空时抛出 `NoSuchElementException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 映射为空 | `NoSuchElementException` |

## 示例

**取最高键**

<!-- doctest java/util/SortedMap/SortedMapJob077.java#lastKey-basic -->
```java
SortedMap<String, Integer> lastScores = new TreeMap<>();
lastScores.put("carol", 80);
lastScores.put("alice", 95);
lastScores.put("bob", 70);
System.out.println("lastKey() -> " + lastScores.lastKey());
// => lastKey() -> carol
```
<!-- /doctest -->

**空映射抛 NoSuchElementException**

<!-- doctest java/util/SortedMap/SortedMapJob077.java#lastKey-empty -->
```java
SortedMap<String, Integer> lastEmpty = new TreeMap<>();
try {
    lastEmpty.lastKey();
} catch (NoSuchElementException e) {
    System.out.println("空 map 的 lastKey() 抛 -> " + e.getClass().getSimpleName());
// => 空 map 的 lastKey() 抛 -> NoSuchElementException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SortedMap#lastKey}}

## 参见

- {{Jref java.util.SortedMap#firstKey}} ：取最低键
- {{Jref java.util.SortedMap#comparator}} ：决定哪个键「最高」
- [`SortedMap`](../index.md) ：这个类型的全部成员
