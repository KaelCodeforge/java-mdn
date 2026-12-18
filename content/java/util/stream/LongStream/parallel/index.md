---
title: parallel()
compat: java.util.stream.LongStream#parallel
---

# parallel()

```java
public abstract LongStream parallel()
```

## 描述

`parallel` 返回一个等价的并行流。它可能返回自身：当流本来就是并行流时，或底层流状态被直接改为并行时。它是一个中间操作，只改变后续终结操作的执行方式，不改变元素。

元素内容和顺序语义与顺序流相同，但并行流上的 `forEach` 等操作不保证按遇到顺序执行；需要稳定顺序时用 `forEachOrdered` 或 `sequential`。

并行是否真的带来加速取决于数据源的可拆分性和元素数量，官方建议在确认语义允许、并且顺序依赖不强时再用。

## 返回值

返回一个等价的并行 `LongStream`，其 `isParallel()` 为 `true`。

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamJob026.java#parallel-basic -->
```java
LongStream parallelStream = LongStream.range(1, 6).parallel();
System.out.println("parallel 后 isParallel: " + parallelStream.isParallel());
// => parallel 后 isParallel: true
System.out.println("并行求和: " + parallelStream.sum());
// => 并行求和: 15
System.out.println("再 sequential 后 isParallel: " + LongStream.range(1, 6).parallel().sequential().isParallel());
// => 再 sequential 后 isParallel: false
System.out.println("默认是顺序流: " + LongStream.range(1, 6).isParallel());
// => 默认是顺序流: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.LongStream#parallel}}

## 参见

- {{Jref java.util.stream.LongStream#sequential}}：切换回顺序流
- {{Jref java.util.stream.LongStream#reduce}}：并行规约，累积函数需满足结合律
- {{Jref java.util.stream.LongStream#forEachOrdered}}：并行流中按遇到顺序执行动作
- [`LongStream`](../index.md) —— 这个类型的全部成员
