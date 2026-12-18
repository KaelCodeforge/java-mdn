---
title: sequential()
compat: java.util.stream.LongStream#sequential
---

# sequential()

```java
public abstract LongStream sequential()
```

## 描述

`sequential` 返回一个等价的顺序流。它可能返回自身：当流本来已经是顺序流时，或底层流状态被直接改为顺序时。它是一个中间操作，只改变后续终结操作的执行方式，不改变元素。

## 返回值

返回一个等价的顺序 `LongStream`，其 `isParallel()` 为 `false`。当流原本就是顺序流时，返回的可能就是原对象本身。

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamJob026.java#sequential-basic -->
```java
LongStream parallelAgain = LongStream.range(1, 6).parallel();
System.out.println("parallel 时 isParallel: " + parallelAgain.isParallel());
// => parallel 时 isParallel: true
System.out.println("sequential 后 isParallel: " + parallelAgain.sequential().isParallel());
// => sequential 后 isParallel: false
System.out.println("顺序求和: " + LongStream.range(1, 6).parallel().sequential().sum());
// => 顺序求和: 15
System.out.println("原本就是顺序流: " + LongStream.of(1, 2, 3).sequential().isParallel());
// => 原本就是顺序流: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.LongStream#sequential}}

## 参见

- {{Jref java.util.stream.LongStream#parallel}}：切换为并行流
- {{Jref java.util.stream.LongStream#forEach}}：顺序流上按遇到顺序执行动作
- {{Jref java.util.stream.LongStream#sorted}}：对有序流水线排序
- [`LongStream`](../index.md) —— 这个类型的全部成员
