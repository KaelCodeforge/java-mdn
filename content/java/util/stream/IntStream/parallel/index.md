---
title: parallel()
compat: java.util.stream.IntStream#parallel
---

# parallel()

```java
public abstract IntStream parallel()
```

## 描述

`IntStream` 的 **`parallel()`** 返回一个等价的、并行执行的流。它是**中间操作**：只改变流的执行方式，不改变元素及其顺序（除非后续操作本身不保证顺序，例如 `forEach`）。

并行只是把管道标记为可并行执行，是否真正拆分成多个任务由终端操作和库决定。并行操作的 lambda 必须无状态、不干扰，否则结果不可靠；`forEach` 在并行下不保证遇到顺序，需要顺序时用 `forEachOrdered`。可先 `sequential()` 切回串行。

## 返回值

返回一个并行流，它可能**就是当前对象本身**（流已经是并行的，或者底层状态被就地改成并行时）；也可能返回新对象，调用方不应依赖两者是否同一个引用。判断是否并行用 `isParallel()`。

## 示例

<!-- doctest java/util/stream/IntStream/IntStreamJob24.java#parallel-basic -->
```java
IntStream seq = IntStream.rangeClosed(1, 100);
System.out.println("seq.isParallel(): " + seq.isParallel());
// => seq.isParallel(): false
IntStream par = seq.parallel();
System.out.println("par.isParallel(): " + par.isParallel());
// => par.isParallel(): true
System.out.println("并行求和结果与串行一致: " + par.sum() + " / " + IntStream.rangeClosed(1, 100).sum());
// => 并行求和结果与串行一致: 5050 / 5050
System.out.println("并行平方和: " + IntStream.rangeClosed(1, 10).parallel().map(x -> x * x).reduce(0, Integer::sum));
// => 并行平方和: 385
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.IntStream#parallel}}

## 参见

- {{Jref java.util.stream.IntStream#sequential}}：切回串行流
- {{Jref java.util.stream.IntStream#forEachOrdered}}：并行下仍按遇到顺序处理
- [`IntStream`](../index.md)：这个类型的全部成员
