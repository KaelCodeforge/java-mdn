---
title: skip()
compat: java.util.stream.DoubleStream#skip
---

# skip()

```java
public abstract DoubleStream skip(long count)
```

## 描述

`DoubleStream` 的 **`skip`** 返回丢弃原流前 `count` 个元素之后剩余元素组成的新流；如果原流元素不足 `count` 个，则返回空流。

这是一个**有状态的中间操作**（stateful intermediate operation）：为了知道该从哪里开始，它需要记住已经跳过了多少个元素。在顺序流水线上通常很廉价；在有序并行流水线上，尤其是 `count` 很大时可能相当昂贵，因为必须跳过的是遇到顺序中的**前 n 个**元素。如果不要求保持顺序，可以先去掉顺序约束。

## 参数

<dl class="api-list">
<dt><code>count</code></dt>
<dd>要丢弃的开头元素个数；不能为负数。</dd>
</dl>

## 返回值

返回一个丢弃了开头 `count` 个元素的新 `DoubleStream`，不是原流本身；`count` 为 0 时返回等价流，`count` 大于等于元素个数时返回空流。`count` 为负数时抛 `IllegalArgumentException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `count` 为负数 | `IllegalArgumentException` |

## 示例

**正常跳过、越过长度与负数**

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob027.java#skip-basic -->
```java
System.out.println("跳过 2 个: " + Arrays.toString(DoubleStream.of(1.0, 2.0, 3.0, 4.0).skip(2).toArray()));
// => 跳过 2 个: [3.0, 4.0]
System.out.println("跳过 0 个: " + Arrays.toString(DoubleStream.of(1.0, 2.0).skip(0).toArray()));
// => 跳过 0 个: [1.0, 2.0]
System.out.println("跳过超过长度: " + Arrays.toString(DoubleStream.of(1.0, 2.0).skip(5).toArray()));
// => 跳过超过长度: []
```
<!-- /doctest -->

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob027.java#skip-negative -->
```java
try {
    DoubleStream.of(1.0, 2.0).skip(-1).sum();
} catch (IllegalArgumentException e) {
    System.out.println("skip(-1): " + e.getClass().getSimpleName());
// => skip(-1): IllegalArgumentException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#skip}}

## 参见

- {{Jref java.util.stream.DoubleStream#limit}} —— 只保留前若干个元素
- {{Jref java.util.stream.DoubleStream#sequential}} —— 改回顺序执行
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
