---
title: distinct()
compat: java.util.stream.IntStream#distinct
---

# distinct()

```java
public abstract IntStream distinct()
```

## 描述

`IntStream` 的 **`distinct`** 返回一个由当前流中**不重复**的元素组成的流。这是有状态的中间操作。

判断重复依据的是 `int` 的相等性（数值相同即为同一个元素）。去重之后再加 `sorted()` 可以得到升序的不重复元素。

## 返回值

返回一个**新的** `IntStream`，其中每个不同的值只保留一次。对有遇到顺序的流，保留下来的元素按**首次出现**的顺序排列；原流不会被修改，延迟执行；空流返回空流。

## 示例

**基本去重**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#distinct-basic -->
```java
int[] distinctArray = IntStream.of(1, 2, 2, 3, 1, 3).distinct().toArray();
System.out.println("distinct: " + Arrays.toString(distinctArray));
// => distinct: [1, 2, 3]
```
<!-- /doctest -->

**保留首次出现的顺序**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#distinct-order -->
```java
int[] distinctOrder = IntStream.of(3, 1, 3, 2, 1, 2).distinct().toArray();
System.out.println("保留首次出现顺序: " + Arrays.toString(distinctOrder));
// => 保留首次出现顺序: [3, 1, 2]
```
<!-- /doctest -->

输入中 `3`、`1`、`2` 的首次出现顺序是 `3, 1, 2`，去重后保持不变。

**空流**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#distinct-empty -->
```java
System.out.println("empty distinct: " + Arrays.toString(IntStream.empty().distinct().toArray()));
// => empty distinct: []
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.IntStream#distinct}}

## 参见

- {{Jref java.util.stream.IntStream#sorted}}：排序
- {{Jref java.util.stream.IntStream#filter}}：按条件过滤
- {{Jref java.util.stream.IntStream#boxed}}：装箱后可放入 `Set` 或使用 `Collectors`
- [`IntStream`](../index.md)：这个类型的全部成员
