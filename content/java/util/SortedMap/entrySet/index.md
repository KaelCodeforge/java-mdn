---
title: entrySet()
compat: java.util.SortedMap#entrySet
---

# entrySet()

```java
public abstract Set<Map.Entry<K, V>> entrySet()
```

## 描述

`SortedMap` 的 **`entrySet()`** 返回包含本映射中所有映射条目的 `Set` 视图，其迭代器按键的**升序**返回条目。

如果在遍历这个集合期间修改了映射（迭代器自身的 `remove` 操作，或对迭代器返回的条目执行 `setValue` 除外），迭代的结果是未定义的。

## 返回值

返回本映射所含映射条目的 `Set` 视图，按**键的升序**排列。集合由映射**支撑**，不是副本：对映射的修改会反映到集合中，反之亦然；它在迭代返回的条目上支持 `setValue`，也能通过 `Iterator.remove`、`Set.remove`、`removeAll`、`retainAll` 和 `clear` 删除条目（同时删除映射中对应的映射关系）。它**不支持** `add` 或 `addAll`。

## 示例

**按 key 升序迭代条目**

<!-- doctest java/util/SortedMap/SortedMapJob077.java#entrySet-order -->
```java
SortedMap<String, Integer> entryScores = new TreeMap<>();
entryScores.put("carol", 80);
entryScores.put("alice", 95);
entryScores.put("bob", 70);
StringBuilder order = new StringBuilder();
for (Map.Entry<String, Integer> e : entryScores.entrySet()) {
    if (order.length() > 0) order.append(", ");
    order.append(e.getKey()).append("=").append(e.getValue());
}
System.out.println("entrySet 按 key 升序 -> " + order);
// => entrySet 按 key 升序 -> alice=95, bob=70, carol=80
System.out.println("entrySet().size() -> " + entryScores.entrySet().size());
// => entrySet().size() -> 3
```
<!-- /doctest -->

**entrySet 与映射互为视图**

<!-- doctest java/util/SortedMap/SortedMapJob077.java#entrySet-backed -->
```java
SortedMap<String, Integer> entryBacked = new TreeMap<>();
entryBacked.put("a", 1);
entryBacked.put("b", 2);
Set<Map.Entry<String, Integer>> entryView = entryBacked.entrySet();
entryView.iterator().next().setValue(10);
System.out.println("通过 entrySet 改值反映回 map -> " + entryBacked);
// => 通过 entrySet 改值反映回 map -> {a=10, b=2}
entryBacked.put("c", 3);
System.out.println("map 的改动反映到 entrySet -> " + entryView);
// => map 的改动反映到 entrySet -> [a=10, b=2, c=3]
```
<!-- /doctest -->

`entrySet` 返回的是同一份数据的视图，而不是拷贝；通过视图修改值或通过映射新增条目，两边都能立刻看到。

## 版本兼容性

{{Compat java.util.SortedMap#entrySet}}

## 参见

- {{Jref java.util.SortedMap#keySet}} ：只含键的有序视图
- {{Jref java.util.SortedMap#values}} ：只含值的有序视图
- [`SortedMap`](../index.md) ：这个类型的全部成员
