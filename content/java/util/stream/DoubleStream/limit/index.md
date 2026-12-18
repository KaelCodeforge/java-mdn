---
title: limit()
compat: java.util.stream.DoubleStream#limit
---

# limit()

```java
public abstract DoubleStream limit(long maximumSize)
```

## 描述

`limit` 返回由本流元素组成、长度被截断为不超过 `maximumSize` 的流。它是一个短路的有状态中间操作：遇到足够多的元素后就不再向上游要元素，因此可以用于截断无限流。

## 参数

<dl class="api-list">
<dt><code>maximumSize</code></dt>
<dd>流最多允许保留的元素个数。</dd>
</dl>

## 返回值

返回一个新的 `DoubleStream`，最多包含原流的前 `maximumSize` 个元素；原流元素不足时包含全部元素；`maximumSize` 为 0 时返回空流。原流不会被修改。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `maximumSize < 0` | `IllegalArgumentException` |

在顺序流水线上 `limit` 通常很廉价；在有序并行流水线上可能很昂贵，尤其 `maximumSize` 较大时，因为 `limit(n)` 被约束为返回遇到顺序中的前 n 个元素。若语义允许，对无序流（如 `generate` 产生的流）使用 `limit`，或去掉排序约束，可能显著加速；若必须保持顺序且并行下性能不佳，可以切回 `sequential()`。

## 示例

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob026.java#limit-basic -->
```java
System.out.println("limit(3): " + Arrays.toString(DoubleStream.iterate(1.0, x -> x + 1).limit(3).toArray()));
// => limit(3): [1.0, 2.0, 3.0]
System.out.println("limit 超过元素个数: " + Arrays.toString(DoubleStream.of(1.5, 2.5).limit(5).toArray()));
// => limit 超过元素个数: [1.5, 2.5]
System.out.println("limit(0): " + Arrays.toString(DoubleStream.of(1.5, 2.5).limit(0).toArray()));
// => limit(0): []
```
<!-- /doctest -->

**负数参数**

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob026.java#limit-negative -->
```java
try {
    DoubleStream.of(1.5).limit(-1).toArray();
} catch (IllegalArgumentException ex) {
    System.out.println("limit(-1) -> " + ex.getClass().getName());
// => limit(-1) -> java.lang.IllegalArgumentException
    System.out.println("message: " + ex.getMessage());
// => message: -1
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#limit}}

## 参见

- {{Jref java.util.stream.DoubleStream#skip}}：跳过开头的若干个元素
- {{Jref java.util.stream.DoubleStream#generate}} / {{Jref java.util.stream.DoubleStream#iterate}}：常与 <code>limit</code> 配合的无限流
- {{Jref java.util.stream.DoubleStream#peek}}：调试时查看被消费的元素
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
