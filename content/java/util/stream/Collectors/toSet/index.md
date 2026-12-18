---
title: toSet()
compat: java.util.stream.Collectors#toSet
---

# toSet()

```java
public static Collector<T, ?, Set<T>> toSet()
```

## 描述

`Collectors` 的静态方法 **`toSet()`** 返回一个收集器，把输入元素累积进一个新的 `Set`，自动去除重复元素。

收集器不保证结果 `Set` 的具体实现类型、可变性、可序列化性或线程安全性；如果需要控制这些属性，改用 `toCollection(Supplier)`。这是一个无序（`UNORDERED`）收集器，不保留输入元素的相遇顺序，也不保证对相同输入每次得到相同的遍历顺序。

## 返回值

返回 `Collector<T, ?, Set<T>>`：收集结果是包含全部输入元素的 `Set`。

## 示例

<!-- doctest java/util/stream/Collectors/CollectorsJob046.java#toSet-basic -->
```java
List<String> list = Arrays.asList("b", "a", "b", "c", "a");
Set<String> set = list.stream().collect(Collectors.toSet());
System.out.println("元素个数 = " + set.size());
// => 元素个数 = 3
System.out.println("按字典序输出 = " + new TreeSet<>(set));
// => 按字典序输出 = [a, b, c]
System.out.println("包含 a = " + set.contains("a"));
// => 包含 a = true
System.out.println("包含 z = " + set.contains("z"));
// => 包含 z = false
```
<!-- /doctest -->

**无序特征**

<!-- doctest java/util/stream/Collectors/CollectorsJob046.java#toSet-unordered -->
```java
System.out.println("toSet 带 UNORDERED 特征: "
        + Collectors.toSet().characteristics().contains(Collector.Characteristics.UNORDERED));
// => toSet 带 UNORDERED 特征: true
System.out.println("toSet 带 CONCURRENT 特征: "
        + Collectors.toSet().characteristics().contains(Collector.Characteristics.CONCURRENT));
// => toSet 带 CONCURRENT 特征: false
System.out.println("toSet 带 IDENTITY_FINISH 特征: "
        + Collectors.toSet().characteristics().contains(Collector.Characteristics.IDENTITY_FINISH));
// => toSet 带 IDENTITY_FINISH 特征: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Collectors#toSet}}

## 参见

- {{Jref java.util.stream.Collectors#toList}} —— 保留顺序与重复元素
- {{Jref java.util.stream.Collectors#toCollection}} —— 自己指定结果集合类型
- {{Jref java.util.stream.Collectors#toMap}} —— 收集到 `Map`
- [`Collectors`](../index.md) —— 这个类型的全部成员
