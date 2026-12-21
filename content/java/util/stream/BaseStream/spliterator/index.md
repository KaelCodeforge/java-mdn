---
title: spliterator()
compat: java.util.stream.BaseStream#spliterator
---

# spliterator()

```java
public abstract Spliterator<T> spliterator()
```

## 描述

`BaseStream` 的 **`spliterator()`** 返回一个遍历这条流元素的 `Spliterator`（可切分遍历器）。与 `iterator()` 一样，这是一项**终结操作**：调用后流被消费，不能再执行其他操作。

`Spliterator` 是流并行执行的底层基础：它能把元素序列切成多段（`trySplit()`），并报告自身特征（如 `SIZED`、`ORDERED`、`DISTINCT`）。流框架内部用它驱动并行管道；对普通调用者而言，常见用法是用 `forEachRemaining` 一次性消费，或把它交给只接受 `Spliterator` 的 API。

## 返回值

返回 `Spliterator<T>`，覆盖这条流的全部元素。调用本方法会把流标记为已消费，后续再对同一条流做终结操作会抛 `IllegalStateException`。遍历完后 `estimateSize()` 的剩余估计值会降为 0。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 对已经执行过终结操作或已关闭的流再次调用 | `IllegalStateException` |

## 示例

**查看特征并遍历流元素**

<!-- doctest java/util/stream/BaseStream/BaseStreamJob080.java#spliterator-basic -->
```java
Spliterator<String> sp = Stream.of("a", "b", "c").spliterator();
System.out.println("estimateSize = " + sp.estimateSize());
// => estimateSize = 3
System.out.println("SIZED = " + sp.hasCharacteristics(Spliterator.SIZED));
// => SIZED = true
List<String> seen = new ArrayList<String>();
sp.forEachRemaining(seen::add);
System.out.println("forEachRemaining = " + seen);
// => forEachRemaining = [a, b, c]
System.out.println("遍历后 estimateSize = " + sp.estimateSize());
// => 遍历后 estimateSize = 0
```
<!-- /doctest -->

`Stream.of("a", "b", "c")` 的切分遍历器报告 `SIZED` 特征、估计大小为 3；`forEachRemaining` 逐个消费完 `a`、`b`、`c` 后，估计大小变成 0。

## 版本兼容性

{{Compat java.util.stream.BaseStream#spliterator}}

## 参见

- {{Jref java.util.stream.BaseStream#iterator}} —— 返回更简单的 `Iterator`
- {{Jref java.util.stream.BaseStream#parallel}} —— 切分遍历器支撑并行执行
- [`BaseStream`](../index.md) —— 这个类型的全部成员
