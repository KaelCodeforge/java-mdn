---
title: toList()
compat: java.util.stream.Collectors#toList
---

# toList()

```java
public static Collector<T, ?, List<T>> toList()
```

## 描述

`Collectors` 的 **`toList()`** 返回一个把输入元素按遇到顺序累积到新 `List` 的收集器。它是最常用的下游收集器之一，也常和 `map` 搭配把流加工后收集成列表。

对返回列表的具体类型、可变性、可序列化性或线程安全性**不作保证**；如果对这些有要求，改用 {{Jref java.util.stream.Collectors#toCollection}} 传入自己的集合工厂。

## 返回值

返回 `Collector<T, ?, List<T>>`，收集结果是按遇到顺序包含全部元素的 `List`；输入为空时返回空列表。

## 示例

**基本用法与空流**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Basic.java#toList-basic -->
```java
List<String> list = Stream.of("a", "b", "c").collect(Collectors.toList());
System.out.println("toList 结果 = " + list);
// => toList 结果 = [a, b, c]
List<String> empty = Stream.<String>empty().collect(Collectors.toList());
System.out.println("空流 toList = " + empty + "，isEmpty = " + empty.isEmpty());
// => 空流 toList = []，isEmpty = true
```
<!-- /doctest -->

**保留遇到顺序与重复元素**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Basic.java#toList-order-and-duplicates -->
```java
List<String> dup = Stream.of("b", "a", "b").collect(Collectors.toList());
System.out.println("保留遇到顺序与重复 = " + dup);
// => 保留遇到顺序与重复 = [b, a, b]
List<Integer> lengths = Stream.of("apple", "kiwi").map(String::length).collect(Collectors.toList());
System.out.println("配合 map 使用 = " + lengths);
// => 配合 map 使用 = [5, 4]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Collectors#toList}}

## 参见

- {{Jref java.util.stream.Collectors#toCollection}}：指定结果集合的类型
- {{Jref java.util.stream.Collectors#joining}}：把字符串拼成一个结果
- {{Jref java.util.stream.Collectors#groupingBy}}：按组收集为列表
- {{Jref java.util.stream.Collectors#mapping}}：先映射再收集
- [`Collectors`](../index.md)：这个类型的全部成员
