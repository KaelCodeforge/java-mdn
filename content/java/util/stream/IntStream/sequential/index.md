---
title: sequential()
compat: java.util.stream.IntStream#sequential
---

# sequential()

```java
public abstract IntStream sequential()
```

## 描述

`IntStream` 的 **`sequential()`** 返回一个等价的串行流。它是**中间操作**：只影响执行方式，不影响元素。

串行是流的默认模式。对已经是串行的流调用它基本没有开销；对来自并行管道中间的结果调用它，可以避免后续操作继续并行拆分。

## 返回值

返回一个串行执行的流，它可能**就是当前对象本身**（流已经是串行的，或底层状态被就地改为串行），也可能是新对象，调用方不应依赖两者的引用是否相等。用 `isParallel()` 可以确认结果流的执行模式。

## 示例

<!-- doctest java/util/stream/IntStream/IntStreamJob24.java#sequential-basic -->
```java
IntStream parallelStream = IntStream.rangeClosed(1, 5).parallel();
System.out.println("parallel().isParallel(): " + parallelStream.isParallel());
// => parallel().isParallel(): true
IntStream sequentialStream = parallelStream.sequential();
System.out.println("sequential().isParallel(): " + sequentialStream.isParallel());
// => sequential().isParallel(): false
System.out.println("切换后结果不变: " + Arrays.toString(sequentialStream.toArray()));
// => 切换后结果不变: [1, 2, 3, 4, 5]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.IntStream#sequential}}

## 参见

- {{Jref java.util.stream.IntStream#parallel}}：切为并行流
- [`IntStream`](../index.md)：这个类型的全部成员
