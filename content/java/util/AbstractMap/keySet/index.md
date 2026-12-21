---
title: keySet()
compat: java.util.AbstractMap#keySet
---

# keySet()

```java
public Set<K> keySet()
```

## 描述

返回 map 包含的所有**键的 `Set` 视图**。这个集合由 map 支撑（backed by）：map 的修改会反映到集合中，从集合里删除键也会把对应的映射从 map 中删掉，反之亦然。如果在迭代该集合的过程中修改了 map（通过迭代器自身的 `remove` 操作除外），迭代结果是未定义的。该集合支持通过 `Iterator.remove`、`Set.remove`、`removeAll`、`retainAll` 和 `clear` 删除元素，这些操作会把对应的映射从 map 中移除；它**不支持** `add` 和 `addAll` 操作。

`AbstractMap` 的默认实现返回一个继承 `AbstractSet` 的匿名子类：它的迭代器包装了 `entrySet()` 的迭代器并逐个取 `getKey()`；`size` 委托给本 map 的 `size()`，`contains` 委托给 `containsKey()`，`clear` 委托给本 map 的 `clear()`。集合在**第一次调用时创建**并保存在字段里，之后重复调用返回同一个实例；因为没有做同步，多线程下不能保证总是同一个实例。该视图不支持 `add`（底层 `AbstractSet` 的 `add` 默认就抛 `UnsupportedOperationException`）。

## 返回值

返回 `Set<K>`：键的集合视图，**不是**独立的副本。特点：

- 同一个键不会出现两次；
- 对 map 的修改会反映在集合里，反之亦然（通过迭代器的 `remove()` 可以删除映射）；
- 不支持 `add`；
- 连续多次调用通常返回同一个缓存的集合实例。

## 示例

展示键集合视图的内容、缓存身份、对 map 修改的联动，以及从视图中删除键会同步删除映射：

<!-- doctest java/util/AbstractMap/AbstractMapBasics.java#keySet -->
```java
ModifiableMap<String, Integer> ks = new ModifiableMap<String, Integer>();
ks.put("a", 1);
ks.put("b", 2);
Set<String> keys = ks.keySet();
System.out.println("keySet: " + keys + "，size: " + keys.size() + "，contains(\"a\"): " + keys.contains("a"));
// => keySet: [a, b]，size: 2，contains("a"): true
System.out.println("重复调用返回同一个缓存实例: " + (keys == ks.keySet()));
// => 重复调用返回同一个缓存实例: true
ks.put("c", 3);
System.out.println("map 变化反映到视图: " + keys);
// => map 变化反映到视图: [a, b, c]
keys.remove("b");
System.out.println("从 keySet 删除后 map: " + ks);
// => 从 keySet 删除后 map: {a=1, c=3}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractMap#keySet}}

## 参见

- {{Jref java.util.AbstractMap#values}} —— 值的集合视图
- {{Jref java.util.AbstractMap#entrySet}} —— 键值对集合视图
- {{Jref java.util.AbstractMap#containsKey}} —— 键集合的 `contains` 委托给它的方法
- [`AbstractMap`](../index.md) —— 这个类型的全部成员
