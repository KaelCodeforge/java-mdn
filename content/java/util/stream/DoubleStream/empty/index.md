---
title: empty()
compat: java.util.stream.DoubleStream#empty
---

# empty()

```java
public static DoubleStream empty()
```

## 描述

`empty` 返回一个空的顺序 `DoubleStream`，不含任何元素。

## 返回值

返回一个不包含任何元素的顺序 `DoubleStream`，对其调用 `count()` 得到 0、`sum()` 得到 0.0、`average()` 得到空的 `OptionalDouble`。

## 示例

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob026.java#empty-basic -->
```java
DoubleStream empty = DoubleStream.empty();
System.out.println("count: " + empty.count());
// => count: 0
System.out.println("toArray 长度: " + DoubleStream.empty().toArray().length);
// => toArray 长度: 0
System.out.println("sum: " + DoubleStream.empty().sum());
// => sum: 0.0
System.out.println("average: " + DoubleStream.empty().average());
// => average: OptionalDouble.empty
System.out.println("findFirst: " + DoubleStream.empty().findFirst());
// => findFirst: OptionalDouble.empty
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#empty}}

## 参见

- {{Jref java.util.stream.DoubleStream#of}}：创建包含给定元素的流
- {{Jref java.util.stream.DoubleStream#builder}}：从空构建器开始逐步添加元素
- {{Jref java.util.stream.DoubleStream#iterate}} / {{Jref java.util.stream.DoubleStream#generate}}：创建无限流
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
