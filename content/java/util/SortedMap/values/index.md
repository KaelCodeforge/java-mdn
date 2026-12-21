---
title: values()
compat: java.util.SortedMap#values
---

# values()

```java
public abstract Collection<V> values()
```

## 描述

`SortedMap` 的 **`values()`** 返回包含本映射中所有值的 `Collection` 视图，其迭代器按对应键的**升序**返回值。

如果在遍历这个集合期间修改了映射（迭代器自身的 `remove` 操作除外），迭代的结果是未定义的。

## 返回值

返回本映射所含值的 `Collection` 视图，按**对应键的升序**排列（因此值本身并不一定有序）。集合由映射**支撑**，不是副本：对映射的修改会反映到集合中，反之亦然。它支持通过 `Iterator.remove`、`Collection.remove`、`removeAll`、`retainAll` 和 `clear` 删除元素（同时删除映射中对应的映射关系），但**不支持** `add` 或 `addAll`。

## 示例

**按 key 升序返回值**

<!-- doctest java/util/SortedMap/SortedMapJob077.java#values-order -->
```java
SortedMap<String, Integer> valScores = new TreeMap<>();
valScores.put("carol", 80);
valScores.put("alice", 95);
valScores.put("bob", 70);
System.out.println("values() 按 key 升序 -> " + valScores.values());
// => values() 按 key 升序 -> [95, 70, 80]
```
<!-- /doctest -->

**支持删除，不支持新增**

<!-- doctest java/util/SortedMap/SortedMapJob077.java#values-remove -->
```java
SortedMap<String, Integer> valBacked = new TreeMap<>();
valBacked.put("bob", 70);
valBacked.put("carol", 80);
valBacked.put("alice", 95);
System.out.println("values().remove(70) -> " + valBacked.values().remove(70));
// => values().remove(70) -> true
System.out.println("原 map 变为 -> " + valBacked);
// => 原 map 变为 -> {alice=95, carol=80}
try {
    valBacked.values().add(100);
} catch (UnsupportedOperationException e) {
    System.out.println("values() 不支持 add -> " + e.getClass().getSimpleName());
// => values() 不支持 add -> UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SortedMap#values}}

## 参见

- {{Jref java.util.SortedMap#keySet}} ：按键升序排列的键视图
- {{Jref java.util.SortedMap#entrySet}} ：按键升序排列的条目视图
- [`SortedMap`](../index.md) ：这个类型的全部成员
