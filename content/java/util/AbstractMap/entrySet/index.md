---
title: entrySet()
compat: java.util.AbstractMap#entrySet
---

# entrySet()

```java
public abstract Set<Map.Entry<K, V>> entrySet()
```

## 描述

`AbstractMap` 里**唯一声明为 `abstract` 的方法**：返回 map 所含映射的 `Set` 视图。`AbstractMap` 的其他所有方法都建立在它之上，所以子类必须实现它，否则无法编译。

返回的集合应当是一个**视图**而不是副本：地图的修改会反映到集合中，集合上的删除（以及条目的 `setValue`）也会写回 map。如果在对该集合进行迭代期间修改了 map（通过迭代器自身的 `remove` 操作，或通过迭代器返回的 map 条目的 `setValue` 操作除外），迭代的结果是未定义的。`AbstractMap` 的默认实现假定这个集合的迭代器支持 `remove()`。该集合支持元素移除，会通过 `Iterator.remove`、`Set.remove`、`removeAll`、`retainAll` 和 `clear` 操作把对应的映射从 map 中删除；它不支持 `add` 或 `addAll` 操作。迭代顺序取决于具体实现（`AbstractMap` 不规定顺序）。

## 返回值

返回 `Set<Map.Entry<K, V>>`：由 map 支撑（backed by）的视图，包含 map 中的全部映射，每个元素是一个键值对条目；如果 map 有映射，返回的集合非空。

## 示例

下面的示例直接使用 `SimpleMap.entrySet()` 返回的视图：遍历得到条目、通过条目的 `setValue` 写回 map、再通过迭代器的 `remove()` 删除条目：

<!-- doctest java/util/AbstractMap/AbstractMapBasics.java#entrySet-view -->
```java
SimpleMap<String, Integer> sm = new SimpleMap<String, Integer>();
sm.entries.add(new AbstractMap.SimpleEntry<String, Integer>("a", 1));
sm.entries.add(new AbstractMap.SimpleEntry<String, Integer>("b", 2));
System.out.println("entrySet size: " + sm.entrySet().size());
// => entrySet size: 2
StringBuilder listing = new StringBuilder();
for (Map.Entry<String, Integer> e : sm.entrySet()) {
    if (listing.length() > 0) {
        listing.append("; ");
    }
    listing.append(e.getKey()).append(" -> ").append(e.getValue());
}
System.out.println("遍历条目: " + listing);
// => 遍历条目: a -> 1; b -> 2
Map.Entry<String, Integer> first = sm.entrySet().iterator().next();
System.out.println("setValue 返回旧值: " + first.setValue(10) + "，map.get: " + sm.get("a"));
// => setValue 返回旧值: 1，map.get: 10
Iterator<Map.Entry<String, Integer>> it = sm.entrySet().iterator();
it.next();
it.remove();
System.out.println("迭代器 remove 后 map: " + sm);
// => 迭代器 remove 后 map: {b=2}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractMap#entrySet}}

## 参见

- {{Jref java.util.AbstractMap#keySet}} —— 只包含键的视图
- {{Jref java.util.AbstractMap#values}} —— 只包含值的视图
- [`Map.Entry`](../../Map/Entry/index.md) —— 集合元素的类型
- [`AbstractMap`](../index.md) —— 这个类型的全部成员
