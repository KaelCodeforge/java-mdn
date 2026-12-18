---
title: findFirst()
compat: java.util.stream.DoubleStream#findFirst
---

# findFirst()

```java
public abstract OptionalDouble findFirst()
```

## 描述

`findFirst` 返回描述本流第一个元素的 `OptionalDouble`，如果流为空则返回空的 `OptionalDouble`。如果流没有遇到顺序，则可能返回任意元素。它是短路终结操作。

与 `findAny` 不同，`findFirst` 在并行流上也保证返回遇到顺序中的第一个元素。

## 返回值

返回 `OptionalDouble`：流非空时包含遇到顺序中的第一个元素，流为空时返回 `OptionalDouble.empty()`。

## 示例

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob026.java#findFirst-basic -->
```java
System.out.println("首个: " + DoubleStream.of(1.5, 2.5, 3.5).findFirst());
// => 首个: OptionalDouble[1.5]
System.out.println("首个满足条件的: " + DoubleStream.of(1.5, 2.5, 3.5).filter(x -> x > 2).findFirst());
// => 首个满足条件的: OptionalDouble[2.5]
System.out.println("空流: " + DoubleStream.empty().findFirst());
// => 空流: OptionalDouble.empty
System.out.println("filter 后为空: " + DoubleStream.of(1.5).filter(x -> x > 9).findFirst());
// => filter 后为空: OptionalDouble.empty
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#findFirst}}

## 参见

- {{Jref java.util.stream.DoubleStream#findAny}}：允许任意选取元素的查找
- {{Jref java.util.stream.DoubleStream#filter}}：先筛选再查找
- {{Jref java.util.stream.DoubleStream#iterator}}：逐个遍历元素
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
