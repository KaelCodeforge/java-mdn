---
title: counting()
compat: java.util.stream.Collectors#counting
---

# counting()

`Collectors` 的 **`counting()`** 返回一个统计输入元素个数的收集器，结果为 `Long`。没有元素时结果为 `0`。它常在分组或分区后作为下游收集器，统计每一组的元素数量。

```java
public static Collector<T, ?, Long> counting()
```

## 返回值

返回 `Collector<T, ?, Long>`，收集结果是输入元素的个数，类型是 `Long`（不是 `Integer`）；输入为空时返回 `0L`。

## 说明

这个收集器的效果等价于 `reducing(0L, e -> 1L, Long::sum)`。如果只是对一条普通流计数，直接用流的 `count()` 更省事；`counting()` 的价值在于作为 {{Jref java.util.stream.Collectors#groupingBy}} 或 {{Jref java.util.stream.Collectors#partitioningBy}} 的下游收集器使用。

## 示例

**基本用法与空流**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Basic.java#counting-basic -->
```java
Long count = Stream.of("a", "b", "a").collect(Collectors.counting());
System.out.println("counting 结果 = " + count + "，类型 = " + count.getClass().getSimpleName());
// => counting 结果 = 3，类型 = Long
System.out.println("空流 counting = " + Stream.<String>empty().collect(Collectors.counting()));
// => 空流 counting = 0
```
<!-- /doctest -->

**作为分组的下游收集器**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Basic.java#counting-downstream -->
```java
Map<Integer, Long> byLength = Stream.of("a", "bb", "cc", "ddd")
        .collect(Collectors.groupingBy(String::length, TreeMap::new, Collectors.counting()));
System.out.println("按长度分组计数 = " + byLength);
// => 按长度分组计数 = {1=1, 2=2, 3=1}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Collectors#counting}}

## 参见

- {{Jref java.util.stream.Collectors#summingInt}}：求和
- {{Jref java.util.stream.Collectors#reducing}}：自定义归约
- {{Jref java.util.stream.Collectors#groupingBy}}：按分类分组
- [`Collectors`](../index.md)：这个类型的全部成员
