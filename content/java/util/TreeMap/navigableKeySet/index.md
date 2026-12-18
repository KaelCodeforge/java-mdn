---
title: navigableKeySet()
compat: java.util.TreeMap#navigableKeySet
---

# navigableKeySet()

```java
public NavigableSet<K> navigableKeySet()
```

## 描述

`TreeMap` 的 **`navigableKeySet()`** 返回 map 中键的 `NavigableSet` 视图，迭代顺序为**键的升序**。视图由 map 支撑（backed）：从视图里删除键会同步删除 map 中的映射，反过来修改 map 也会反映到视图里。视图支持 `first()`、`last()`、`lower()`、`higher()`、`descendingIterator()` 等导航操作；支持通过 `Iterator.remove`、`Set.remove`、`removeAll`、`retainAll`、`clear` 删除（会同步删掉 map 中的对应映射）；**不支持** `add` 和 `addAll`，调用会抛 `UnsupportedOperationException`。迭代期间若结构性地修改 map（迭代器自身的 `remove` 除外），迭代结果是未定义的。`TreeMap` 的 {{Jref java.util.TreeMap#keySet}} 也返回这个视图。

## 返回值

返回类型是 `NavigableSet<K>`：键的升序视图，不是拷贝。

## 示例

导航操作与从视图删除：

<!-- doctest java/util/TreeMap/TreeMapNavigable.java#navigableKeySet-basic -->
```java
TreeMap<String, Integer> keyMap = new TreeMap<String, Integer>();
keyMap.put("b", 2);
keyMap.put("a", 1);
keyMap.put("c", 3);
NavigableSet<String> keys = keyMap.navigableKeySet();
System.out.println("keySet -> " + keys);
// => keySet -> [a, b, c]
System.out.println("first/last -> " + keys.first() + "/" + keys.last());
// => first/last -> a/c
System.out.println("lower/higher(c) -> " + keys.lower("c") + "/" + keys.higher("c"));
// => lower/higher(c) -> b/null
System.out.println("descendingIterator 第一个 -> " + keys.descendingIterator().next());
// => descendingIterator 第一个 -> c
keys.remove("b");
System.out.println("从 set 删掉 b 后，map 也变了 -> " + keyMap);
// => 从 set 删掉 b 后，map 也变了 -> {a=1, c=3}
```
<!-- /doctest -->

视图不支持新增：

<!-- doctest java/util/TreeMap/TreeMapNavigable.java#navigableKeySet-unmodifiable-add -->
```java
TreeMap<String, Integer> addMap = new TreeMap<String, Integer>();
addMap.put("a", 1);
try {
    addMap.navigableKeySet().add("z");
} catch (UnsupportedOperationException ex) {
    System.out.println("视图不支持 add -> " + ex.getClass().getName());
// => 视图不支持 add -> java.lang.UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeMap#navigableKeySet}}

## 参见

- {{Jref java.util.TreeMap#keySet}}：返回同一组键的 `Set` 视图
- {{Jref java.util.TreeMap#descendingKeySet}}：按降序排列的键视图
- {{Jref java.util.TreeMap#values}}：值的视图
- {{Jref java.util.TreeMap#entrySet}}：键值对的视图
- [`TreeMap`](../index.md)：这个类型的全部成员
