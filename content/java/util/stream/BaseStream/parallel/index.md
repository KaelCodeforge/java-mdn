---
title: parallel()
compat: java.util.stream.BaseStream#parallel
---

# parallel()

```java
public abstract S parallel()
```

## 描述

`BaseStream` 的 **`parallel()`** 返回一条等价的并行流；若执行终结操作，处理会按并行方式进行。

这是**中间操作**，只改变流后续的执行模式，不会立刻开始计算。规范允许它返回流自身：可能因为流本来就是并行的，也可能因为底层流的状态被直接改成了并行。并行并不保证一定拆分出多个线程，是否真正并行取决于数据源、管道中的操作以及运行时环境；数据量小或每个元素的任务很轻时，并行的调度开销反而可能得不偿失。

## 返回值

返回 `S`（具体流类型），一条等价的并行流。它可能就是这个流对象本身，因此不要依赖身份判断。返回后 [`isParallel()`](../isParallel/index.md) 为 `true`；元素与顺序流一致，只是执行方式不同。

## 示例

**把顺序流切换为并行流**

<!-- doctest java/util/stream/BaseStream/BaseStreamJob080.java#parallel-basic -->
```java
Stream<Integer> plain = Stream.of(1, 2, 3);
System.out.println("parallel() 前 isParallel = " + plain.isParallel());
// => parallel() 前 isParallel = false
Stream<Integer> par = plain.parallel();
System.out.println("parallel() 后 isParallel = " + par.isParallel());
// => parallel() 后 isParallel = true
System.out.println("求和 = " + par.mapToInt(Integer::intValue).sum());
// => 求和 = 6
```
<!-- /doctest -->

`Stream.of` 创建的顺序流 `isParallel()` 是 `false`，调用 `parallel()` 之后变成 `true`，后续的 `mapToInt` 与 `sum` 就是个并行管道，结果与顺序执行相同。

## 版本兼容性

{{Compat java.util.stream.BaseStream#parallel}}

## 参见

- {{Jref java.util.stream.BaseStream#isParallel}} —— 查询当前是否并行
- {{Jref java.util.stream.BaseStream#sequential}} —— 切回顺序流
- [`BaseStream`](../index.md) —— 这个类型的全部成员
