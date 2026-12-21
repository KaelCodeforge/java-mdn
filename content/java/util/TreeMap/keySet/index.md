---
title: keySet()
compat: java.util.TreeMap#keySet
---

# keySet()

```java
public Set<K> keySet()
```

## 描述

`TreeMap` 的 **`keySet`** 返回映射中所含键的 `Set` 视图：集合的迭代器按键的升序返回键。

集合的 spliterator 是延迟绑定（late-binding）、快速失败（fail-fast）的，并且额外报告 `Spliterator.SORTED` 与 `Spliterator.ORDERED`，其遇到顺序为键的升序。如果树映射的比较器为 `null`，spliterator 的比较器也为 `null`；否则 spliterator 的比较器与树映射的比较器相同或施加相同的全序。

集合由映射支撑，对映射的修改会反映到集合上，反之亦然。如果在迭代集合的过程中修改了映射（迭代器自身的 `remove` 操作除外），迭代结果是未定义的。集合支持通过 `Iterator.remove`、`Set.remove`、`removeAll`、`retainAll` 和 `clear` 移除元素（对应移除映射中的条目），不支持 `add` 与 `addAll` 操作。

## 返回值

返回映射中键的集合视图，类型为 `Set<K>`，按键升序排列。它是视图而不是副本，返回的集合与映射共享数据。

## 示例

**升序键视图**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#keySet-basic -->
```java
TreeMap<String, Integer> keyMap = new TreeMap<>();
keyMap.put("banana", 2);
keyMap.put("apple", 1);
keyMap.put("cherry", 3);
Set<String> keys = keyMap.keySet();
System.out.println("升序键视图 -> " + keys);
// => 升序键视图 -> [apple, banana, cherry]
for (String k : keys) {
    System.out.println("遍历 key -> " + k);
// => 遍历 key -> apple
// => 遍历 key -> banana
// => 遍历 key -> cherry
}
```
<!-- /doctest -->

**视图与映射双向同步**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#keySet-backed -->
```java
TreeMap<String, Integer> keyBacked = new TreeMap<>();
keyBacked.put("a", 1);
keyBacked.put("b", 2);
keyBacked.put("c", 3);
Set<String> keyView = keyBacked.keySet();
keyView.remove("b");
System.out.println("从视图移除后 map -> " + keyBacked);
// => 从视图移除后 map -> {a=1, c=3}
keyBacked.put("d", 4);
System.out.println("map 修改后视图 -> " + keyView);
// => map 修改后视图 -> [a, c, d]
try {
    keyView.add("e");
} catch (UnsupportedOperationException e) {
    System.out.println("视图不支持 add -> " + e.getClass().getSimpleName());
// => 视图不支持 add -> UnsupportedOperationException
}
keyView.clear();
System.out.println("clear 视图后 map -> " + keyBacked);
// => clear 视图后 map -> {}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeMap#keySet}}

## 参见

- {{Jref java.util.TreeMap#descendingKeySet}} —— 降序的键视图
- {{Jref java.util.TreeMap#entrySet}} —— 键值对集合视图
- [`TreeMap`](../index.md) —— 这个类型的全部成员
