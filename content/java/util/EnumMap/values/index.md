---
title: values()
compat: java.util.EnumMap#values
---

# values()

```java
public Collection<V> values()
```

## 描述

`EnumMap` 的 **`values`** 返回这张 map 中值的 `Collection` 视图，遵守 `Map.values` 的通用约定。

返回集合的迭代器按对应键的自然顺序（枚举常量声明的顺序）返回各个值，而不是按插入顺序。视图与 map 双向联动：从集合中删除某个值会删除第一个匹配的映射（按枚举顺序），清空集合等同于清空 map。同一个值可以出现在多个键上，集合也会包含重复元素。

## 返回值

返回一个 `Collection<V>` 视图，包含当前所有映射的值（包括 `null` 值）。

## 示例

<!-- doctest java/util/EnumMap/EnumMapBasics.java#values-basic -->
```java
EnumMap<Day, String> v = new EnumMap<Day, String>(Day.class);
v.put(Day.FRI, "发布");
v.put(Day.MON, "写代码");
v.put(Day.WED, "评审");
System.out.println("values = " + v.values());
// => values = [写代码, 评审, 发布]
v.values().remove("写代码");
System.out.println("从 values 删 写代码 后 containsKey(MON) = " + v.containsKey(Day.MON));
// => 从 values 删 写代码 后 containsKey(MON) = false
System.out.println("删后 values = " + v.values());
// => 删后 values = [评审, 发布]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.EnumMap#values}}

## 参见

- {{Jref java.util.EnumMap#keySet}} —— 键的视图
- {{Jref java.util.EnumMap#entrySet}} —— 键值对的视图
- [`EnumMap`](../index.md) —— 这个类型的全部成员
