---
title: empty()
compat: java.util.stream.IntStream#empty
---

# empty()

```java
public static IntStream empty()
```

## 描述

`IntStream` 的静态方法 **`empty()`** 返回一个空的顺序 `IntStream`。

空流可以安全地与其他流拼接或链式操作。对它求 `count()` 得到 `0`，`toArray()` 得到长度为 0 的数组，`sum()` 得到 `0`，`average()`、`findFirst()`、`findAny()` 等返回空的 optional 类型。需要「一个什么都没有的流」作为返回值时用它，比返回 `null` 让调用方安全得多。

## 返回值

返回一个**新的**空顺序 `IntStream`，其中没有任何元素。

## 示例

**基本用法**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#empty-basic -->
```java
System.out.println("count: " + IntStream.empty().count() + "，toArray: "
        + Arrays.toString(IntStream.empty().toArray()));
// => count: 0，toArray: []
```
<!-- /doctest -->

**聚合结果**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#empty-summary -->
```java
System.out.println("sum: " + IntStream.empty().sum() + "，average isPresent: "
        + IntStream.empty().average().isPresent());
// => sum: 0，average isPresent: false
```
<!-- /doctest -->

空流求和为 `0`，平均值不存在。

**查找返回空 optional**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#empty-optional -->
```java
OptionalInt firstOfEmpty = IntStream.empty().findFirst();
System.out.println("findFirst isPresent: " + firstOfEmpty.isPresent());
// => findFirst isPresent: false
```
<!-- /doctest -->

**与 concat 配合**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#empty-concat -->
```java
System.out.println("concat(empty, empty): " + Arrays.toString(IntStream.concat(IntStream.empty(), IntStream.empty()).toArray()));
// => concat(empty, empty): []
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.IntStream#empty}}

## 参见

- {{Jref java.util.stream.IntStream#of}}：用给定元素创建流
- {{Jref java.util.stream.IntStream#builder}}：通过构建器创建流
- {{Jref java.util.stream.IntStream#range}}：按整数范围创建流
- {{Jref java.util.stream.IntStream#concat}}：拼接两个流
- [`IntStream`](../index.md)：这个类型的全部成员
