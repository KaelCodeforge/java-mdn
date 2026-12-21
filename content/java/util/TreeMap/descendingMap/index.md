---
title: descendingMap()
compat: java.util.TreeMap#descendingMap
---

# descendingMap()

```java
public NavigableMap<K, V> descendingMap()
```

## 描述

`TreeMap` 的 **`descendingMap`** 返回这个映射所含映射关系的逆序视图。逆序视图由原映射支撑：修改原映射会反映到逆序视图，修改逆序视图也会反映到原映射。

返回映射的排序等价于 `Collections.reverseOrder(comparator())`。表达式 `m.descendingMap().descendingMap()` 返回一个与原映射 `m` 基本等价的视图。如果在迭代任一映射的集合视图期间修改了其中任一个映射（迭代器自身的 `remove` 操作除外），迭代结果是未定义的。

## 返回值

返回这个映射的逆序视图，类型为 `NavigableMap<K, V>`。它是视图而不是副本，不复制条目。

## 示例

**降序视图的基本操作**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#descendingMap-basic -->
```java
TreeMap<Integer, String> descMapOrig = new TreeMap<>();
descMapOrig.put(1, "one");
descMapOrig.put(2, "two");
descMapOrig.put(3, "three");
NavigableMap<Integer, String> descView = descMapOrig.descendingMap();
System.out.println("降序视图 -> " + descView);
// => 降序视图 -> {3=three, 2=two, 1=one}
System.out.println("firstKey -> " + descView.firstKey() + "，lastKey -> " + descView.lastKey());
// => firstKey -> 3，lastKey -> 1
System.out.println("两次 descendingMap() 回到正序 -> " + descView.descendingMap());
// => 两次 descendingMap() 回到正序 -> {1=one, 2=two, 3=three}
System.out.println("降序视图 comparator() 非 null -> " + (descView.comparator() != null));
// => 降序视图 comparator() 非 null -> true
```
<!-- /doctest -->

**视图与映射双向同步**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#descendingMap-backed -->
```java
TreeMap<Integer, String> descMapBacked = new TreeMap<>();
descMapBacked.put(1, "one");
descMapBacked.put(2, "two");
NavigableMap<Integer, String> descBacked = descMapBacked.descendingMap();
descBacked.put(3, "three");
System.out.println("通过降序视图写入后原 map -> " + descMapBacked);
// => 通过降序视图写入后原 map -> {1=one, 2=two, 3=three}
descMapBacked.remove(1);
System.out.println("原 map 删除后降序视图 -> " + descBacked);
// => 原 map 删除后降序视图 -> {3=three, 2=two}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeMap#descendingMap}}

## 参见

- {{Jref java.util.TreeMap#descendingKeySet}} —— 逆序的键集合视图
- {{Jref java.util.TreeMap#comparator}} —— 原映射使用的比较器
- [`TreeMap`](../index.md) —— 这个类型的全部成员
