---
title: clone()
compat: java.util.EnumMap#clone
---

# clone()

```java
public EnumMap<K, V> clone()
```

## 描述

`EnumMap` 的 **`clone`** 返回这张 enum map 的浅拷贝：新的 map 对象有自己独立的数组，增删条目互不影响，但值对象本身不会被克隆。

拷贝与原表使用相同的键类型，并复制调用那一刻的全部映射（包括映射到 `null` 的键）。由于是浅拷贝，若值是可变的引用类型，原表和副本指向的是同一个值对象，修改值对象的内容会同时反映在两边。

## 返回值

返回一张新的 `EnumMap<K, V>`，内容与原表相同，但不是同一个对象（`copy == original` 为 `false`）。之后对副本做 `put`、`remove`、`clear` 不会影响原表，反之亦然。

## 示例

<!-- doctest java/util/EnumMap/EnumMapBasics.java#clone -->
```java
EnumMap<Day, StringBuilder> original = new EnumMap<Day, StringBuilder>(Day.class);
StringBuilder note = new StringBuilder("初稿");
original.put(Day.MON, note);
EnumMap<Day, StringBuilder> copy = original.clone();
System.out.println("内容相等 = " + copy.equals(original) + ", 是不是同一个对象 = " + (copy == original));
// => 内容相等 = true, 是不是同一个对象 = false
System.out.println("值对象共享同一实例 = " + (copy.get(Day.MON) == note));
// => 值对象共享同一实例 = true
copy.put(Day.TUE, new StringBuilder("新增"));
System.out.println("改副本后 original.size = " + original.size() + ", copy.size = " + copy.size());
// => 改副本后 original.size = 1, copy.size = 2
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.EnumMap#clone}}

## 参见

- {{Jref java.util.EnumMap#EnumMap-Class}} —— 用拷贝构造器复制另一张 `EnumMap`
- {{Jref java.util.EnumMap#putAll}} —— 批量复制条目到已有 map
- [`EnumMap`](../index.md) —— 这个类型的全部成员
