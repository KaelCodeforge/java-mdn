---
title: entrySet()
compat: java.util.TreeMap#entrySet
---

# entrySet()

```java
public Set<Map.Entry<K, V>> entrySet()
```

## 描述

`TreeMap` 的 **`entrySet`** 返回映射中所含映射关系的 `Set` 视图：集合的迭代器按键的升序返回条目。

该集合的 spliterator 是延迟绑定（late-binding）、快速失败（fail-fast）的，并且额外报告 `Spliterator.SORTED` 与 `Spliterator.ORDERED`，其遇到顺序为键的升序。

集合由映射支撑，对映射的修改会反映到集合上，反之亦然。如果在迭代集合的过程中修改了映射（迭代器自身的 `remove` 操作，或对迭代器返回的映射条目执行 `setValue` 操作除外），迭代结果是未定义的。集合支持通过 `Iterator.remove`、`Set.remove`、`removeAll`、`retainAll` 和 `clear` 移除元素（对应移除映射中的条目），不支持 `add` 与 `addAll` 操作。

## 返回值

返回映射中映射关系的集合视图，类型为 `Set<Map.Entry<K, V>>`，按键升序排列。它是视图而不是副本，返回的集合与映射共享数据。

## 示例

**升序迭代与打印条目**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#entrySet-basic -->
```java
TreeMap<String, Integer> entryMap = new TreeMap<>();
entryMap.put("banana", 2);
entryMap.put("apple", 1);
entryMap.put("cherry", 3);
Set<Map.Entry<String, Integer>> entries = entryMap.entrySet();
for (Map.Entry<String, Integer> e : entries) {
    System.out.println(e.getKey() + " -> " + e.getValue());
// => apple -> 1
}
System.out.println("entrySet 视图 -> " + entries);
// => banana -> 2
// => cherry -> 3
// => entrySet 视图 -> [apple=1, banana=2, cherry=3]
```
<!-- /doctest -->

**通过视图移除条目**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#entrySet-backed -->
```java
TreeMap<String, Integer> entryBacked = new TreeMap<>();
entryBacked.put("a", 1);
entryBacked.put("b", 2);
Set<Map.Entry<String, Integer>> entryView = entryBacked.entrySet();
Iterator<Map.Entry<String, Integer>> it = entryView.iterator();
it.next();
it.remove();
System.out.println("迭代器 remove 后 map -> " + entryBacked);
// => 迭代器 remove 后 map -> {b=2}
System.out.println("视图同步 -> " + entryView);
// => 视图同步 -> [b=2]
entryBacked.put("c", 3);
System.out.println("map 修改后视图 -> " + entryView);
// => map 修改后视图 -> [b=2, c=3]
try {
    entryView.add(new java.util.AbstractMap.SimpleEntry<String, Integer>("d", 4));
} catch (UnsupportedOperationException e) {
    System.out.println("视图不支持 add -> " + e.getClass().getSimpleName());
// => 视图不支持 add -> UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeMap#entrySet}}

## 参见

- {{Jref java.util.TreeMap#keySet}} —— 键的集合视图
- {{Jref java.util.TreeMap#values}} —— 值的集合视图
- [`TreeMap`](../index.md) —— 这个类型的全部成员
