---
title: map()
compat: java.util.stream.DoubleStream#map
---

# map()

```java
public abstract DoubleStream map(java.util.function.DoubleUnaryOperator mapper)
```

## 描述

`map` 返回一个新的流，其元素是把给定函数 `mapper` 应用到当前流每个元素后的结果。这是一个中间操作：调用时不会立即执行，遇到终结操作时才会沿流水线消费元素。

## 参数

<dl class="api-list">
<dt><code>mapper</code></dt>
<dd>无干扰、无状态的一元函数（<code>DoubleUnaryOperator</code>），接收一个 <code>double</code> 元素并返回映射后的 <code>double</code> 值。</dd>
</dl>

## 返回值

返回一个新的 `DoubleStream`，元素个数和顺序与原流一致，类型仍是 `double`。原流不会被修改。若映射结果不是 `double`，用 `mapToInt`、`mapToLong` 或 `mapToObj`。

## 示例

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob026.java#map-basic -->
```java
System.out.println("翻倍: " + Arrays.toString(DoubleStream.of(1.5, 2.5, 3.5).map(x -> x * 2).toArray()));
// => 翻倍: [3.0, 5.0, 7.0]
System.out.println("平方: " + Arrays.toString(DoubleStream.of(-2.0, 3.0).map(x -> x * x).toArray()));
// => 平方: [4.0, 9.0]
System.out.println("空流: " + Arrays.toString(DoubleStream.empty().map(x -> x + 1).toArray()));
// => 空流: []
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#map}}

## 参见

- {{Jref java.util.stream.DoubleStream#flatMap}}：把每个元素展开成多个元素
- {{Jref java.util.stream.DoubleStream#filter}}：只保留满足条件的元素
- {{Jref java.util.stream.DoubleStream#boxed}}：把每个元素装箱为 <code>Double</code>
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
