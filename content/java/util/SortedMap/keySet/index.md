---
title: keySet()
compat: java.util.SortedMap#keySet
---

# keySet()

```java
public abstract Set<K> keySet()
```

## 描述

`SortedMap` 的 **`keySet()`** 返回包含本映射中所有键的 `Set` 视图，其迭代器按键的**升序**返回键。

如果在遍历这个集合期间修改了映射（迭代器自身的 `remove` 操作除外），迭代的结果是未定义的。

## 返回值

返回本映射所含键的 `Set` 视图，按**升序**排列。集合由映射**支撑**，不是副本：对映射的修改会反映到集合中，反之亦然。它支持通过 `Iterator.remove`、`Set.remove`、`removeAll`、`retainAll` 和 `clear` 删除元素（同时删除映射中对应的映射关系），但**不支持** `add` 或 `addAll`。

## 示例

**按键升序的键集合**

<!-- doctest java/util/SortedMap/SortedMapJob077.java#keySet-order -->
```java
SortedMap<String, Integer> keyScores = new TreeMap<>();
keyScores.put("carol", 80);
keyScores.put("alice", 95);
keyScores.put("bob", 70);
System.out.println("keySet()（升序）-> " + keyScores.keySet());
// => keySet()（升序）-> [alice, bob, carol]
```
<!-- /doctest -->

**支持删除，不支持新增**

<!-- doctest java/util/SortedMap/SortedMapJob077.java#keySet-remove -->
```java
SortedMap<String, Integer> keyBacked = new TreeMap<>();
keyBacked.put("alice", 95);
keyBacked.put("bob", 70);
keyBacked.put("carol", 80);
Set<String> keys = keyBacked.keySet();
keys.remove("bob");
System.out.println("keySet().remove 后 -> " + keyBacked);
// => keySet().remove 后 -> {alice=95, carol=80}
try {
    keys.add("dave");
} catch (UnsupportedOperationException e) {
    System.out.println("keySet() 不支持 add -> " + e.getClass().getSimpleName());
// => keySet() 不支持 add -> UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SortedMap#keySet}}

## 参见

- {{Jref java.util.SortedMap#entrySet}} ：带键值对的条目视图
- {{Jref java.util.SortedMap#values}} ：按对应键升序排列的值视图
- [`SortedMap`](../index.md) ：这个类型的全部成员
