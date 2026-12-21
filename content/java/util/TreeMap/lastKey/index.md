---
title: lastKey()
compat: java.util.TreeMap#lastKey
---

# lastKey()

```java
public K lastKey()
```

## 描述

`TreeMap` 的 **`lastKey()`** 返回当前映射中**最大**的键，也就是按键的排序顺序排在最后的那一个。它只读不删，适合在已排序的键里取右端点。

## 返回值

最后一个（最大）键，类型是 `K`。返回的是 map 中保存的**键对象本身**，不是副本，也不会改动映射。

map 为空时没有「最大键」，抛出 `NoSuchElementException`。

| 情况 | 行为 |
|---|---|
| 非空 map | 返回排序后最后一个键 |
| 空 map | 抛 `NoSuchElementException` |

## 异常

| 情况 | 抛出的异常 |
|---|---|
| map 为空，没有最后一个键 | `NoSuchElementException` |

## 示例

取出排序后最大的键：

<!-- doctest java/util/TreeMap/TreeMapNavigable.java#lastKey-basic -->
```java
TreeMap<String, Integer> lastMap = new TreeMap<String, Integer>();
lastMap.put("apple", 1);
lastMap.put("cherry", 3);
lastMap.put("banana", 2);
System.out.println("lastKey -> " + lastMap.lastKey());
// => lastKey -> cherry
System.out.println("按 key 排序后的全部键 -> " + lastMap.keySet());
// => 按 key 排序后的全部键 -> [apple, banana, cherry]
```
<!-- /doctest -->

空 map 调用时抛 `NoSuchElementException`：

<!-- doctest java/util/TreeMap/TreeMapNavigable.java#lastKey-empty -->
```java
try {
    new TreeMap<String, Integer>().lastKey();
} catch (NoSuchElementException ex) {
    System.out.println("空 map 调 lastKey -> " + ex.getClass().getName());
// => 空 map 调 lastKey -> java.util.NoSuchElementException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeMap#lastKey}}

## 参见

- {{Jref java.util.TreeMap#firstKey}}：取最小的键，与 `lastKey` 对称
- {{Jref java.util.TreeMap#lastEntry}}：取最大键对应的键值对，不删除
- {{Jref java.util.TreeMap#pollLastEntry}}：取出并**删除**最大键的条目
- [`TreeMap`](../index.md)：这个类型的全部成员
