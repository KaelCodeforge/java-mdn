---
title: findFirst()
compat: java.util.stream.IntStream#findFirst
---

# findFirst()

```java
public abstract OptionalInt findFirst()
```

## 描述

`IntStream` 的 **`findFirst`** 返回一个 `OptionalInt`，描述当前流的第一个元素；流为空时返回空的 `OptionalInt`。这是短路终端操作。如果流没有遇到顺序，则可能返回任意元素。

## 返回值

返回 `OptionalInt`：流非空时包含第一个元素，流为空时是 `OptionalInt.empty()`。结果稳定，适合在有序流或并行流上取「第一个」；因为短路，找到第一个元素后就不再消费剩余元素。流为空时 `isPresent()` 为 `false`，`orElse(-1)` 之类的方法可以给出兜底值。

## 示例

**取第一个元素**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#findFirst-basic -->
```java
System.out.println("findFirst: " + IntStream.of(3, 1, 2).findFirst().getAsInt());
// => findFirst: 3
```
<!-- /doctest -->

**空流**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#findFirst-empty -->
```java
OptionalInt firstEmpty = IntStream.empty().findFirst();
System.out.println("empty isPresent: " + firstEmpty.isPresent() + "，orElse(-1): " + firstEmpty.orElse(-1));
// => empty isPresent: false，orElse(-1): -1
```
<!-- /doctest -->

**过滤后取第一个**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#findFirst-filter -->
```java
System.out.println("第一个偶数: " + IntStream.rangeClosed(1, 10).filter(value -> value % 2 == 0).findFirst().getAsInt());
// => 第一个偶数: 2
```
<!-- /doctest -->

**排序后取第一个**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#findFirst-sorted -->
```java
System.out.println("sorted 后第一个: " + IntStream.of(3, 1, 2).sorted().findFirst().getAsInt());
// => sorted 后第一个: 1
```
<!-- /doctest -->

先 `sorted()` 再 `findFirst()` 得到最小值。

## 版本兼容性

{{Compat java.util.stream.IntStream#findFirst}}

## 参见

- {{Jref java.util.stream.IntStream#findAny}}：任取一个元素，并行时更灵活
- {{Jref java.util.stream.IntStream#filter}}：先筛选再取第一个
- {{Jref java.util.stream.IntStream#sorted}}：排序
- {{Jref java.util.stream.IntStream#min}}：直接求最小值
- [`IntStream`](../index.md)：这个类型的全部成员
