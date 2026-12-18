---
title: descendingKeySet()
compat: java.util.TreeMap#descendingKeySet
---

# descendingKeySet()

```java
public NavigableSet<K> descendingKeySet()
```

## 描述

`TreeMap` 的 **`descendingKeySet`** 返回这个映射所含键的逆序 `NavigableSet` 视图：集合的迭代器按降序返回键。

这个集合由映射支撑，对映射的修改会反映到集合上，反之亦然。如果在迭代集合的过程中修改了映射（迭代器自身的 `remove` 操作除外），迭代结果是未定义的。集合支持通过 `Iterator.remove`、`Set.remove`、`removeAll`、`retainAll` 和 `clear` 移除元素（对应移除映射中的条目），不支持 `add` 与 `addAll`。

## 返回值

返回映射中键的逆序导航集合视图，类型为 `NavigableSet<K>`。它是视图而不是副本，返回的集合与映射共享数据。

## 示例

**降序键视图**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#descendingKeySet-basic -->
```java
TreeMap<Integer, String> descSetMap = new TreeMap<>();
descSetMap.put(1, "one");
descSetMap.put(2, "two");
descSetMap.put(3, "three");
NavigableSet<Integer> descKeys = descSetMap.descendingKeySet();
System.out.println("降序键视图 -> " + descKeys);
// => 降序键视图 -> [3, 2, 1]
System.out.println("first() 是最大键 -> " + descKeys.first());
// => first() 是最大键 -> 3
System.out.println("last() 是最小键 -> " + descKeys.last());
// => last() 是最小键 -> 1
```
<!-- /doctest -->

**视图与映射双向同步**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#descendingKeySet-backed -->
```java
TreeMap<Integer, String> descSetBacked = new TreeMap<>();
descSetBacked.put(1, "one");
descSetBacked.put(2, "two");
descSetBacked.put(3, "three");
NavigableSet<Integer> backed = descSetBacked.descendingKeySet();
backed.remove(2);
System.out.println("从视图删除后 map -> " + descSetBacked);
// => 从视图删除后 map -> {1=one, 3=three}
descSetBacked.put(4, "four");
System.out.println("map 新增后视图 -> " + backed);
// => map 新增后视图 -> [4, 3, 1]
try {
    backed.add(5);
} catch (UnsupportedOperationException e) {
    System.out.println("视图不支持 add -> " + e.getClass().getSimpleName());
// => 视图不支持 add -> UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeMap#descendingKeySet}}

## 参见

- {{Jref java.util.TreeMap#descendingMap}} —— 逆序的映射视图
- {{Jref java.util.TreeMap#keySet}} —— 升序的键视图
- [`TreeMap`](../index.md) —— 这个类型的全部成员
