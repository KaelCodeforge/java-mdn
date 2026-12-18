---
title: size()
compat: java.util.AbstractMap#size
---

# size()

```java
public int size()
```

## 描述

返回 map 中**键值映射的数量**，即键不重复的条目个数。`AbstractMap` 的默认实现直接返回 `entrySet().size()`，子类如果自己维护了计数，重写它会更高效。

如果 map 包含的映射数量超过 `Integer.MAX_VALUE`，返回值是 `Integer.MAX_VALUE`（`Map.size` 的约定）。

## 返回值

返回 `int`：map 中键值映射的个数。空 map 返回 `0`；只要没有键值映射，无论底层以什么形式存储，都返回 `0`。

## 示例

`size()` 委托给 `entrySet().size()`，所以往底层条目列表里加一个条目，`size()` 立刻跟着变化：

<!-- doctest java/util/AbstractMap/AbstractMapBasics.java#size -->
```java
System.out.println("空 map size: " + new SimpleMap<String, Integer>().size());
// => 空 map size: 0
SimpleMap<String, Integer> two = new SimpleMap<String, Integer>();
two.entries.add(new AbstractMap.SimpleEntry<String, Integer>("a", 1));
two.entries.add(new AbstractMap.SimpleEntry<String, Integer>("b", 2));
System.out.println("两元素 size: " + two.size());
// => 两元素 size: 2
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractMap#size}}

## 参见

- {{Jref java.util.AbstractMap#isEmpty}} —— 判断 map 是否为空
- {{Jref java.util.AbstractMap#entrySet}} —— 默认实现统计的对象
- [`AbstractMap`](../index.md) —— 这个类型的全部成员
