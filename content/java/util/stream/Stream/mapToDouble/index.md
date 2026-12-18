---
title: mapToDouble()
compat: java.util.stream.Stream#mapToDouble
---

# mapToDouble()

```java
public abstract DoubleStream mapToDouble(java.util.function.ToDoubleFunction<? super T> mapper)
```

## 描述

`Stream` 的 **`mapToDouble`** 把每个元素经给定函数映射成一个 `double`，得到一条 `DoubleStream`。用原始类型流承接结果，后续的 `sum`、`average`、`max` 等聚合不必把 `double` 装箱成 `Double`。

这是**中间操作**：调用时不会立刻执行 `mapper`，只有遇到终结操作时元素才逐个流过并转换；它返回一条新的流，原流不变，消费后不能再复用。

要映射成其他类型，见 {{Jref java.util.stream.Stream#mapToInt}}、{{Jref java.util.stream.Stream#mapToLong}}，或者装箱版的 {{Jref java.util.stream.Stream#map}}。

## 参数

<dl class="api-list">
<dt><code>mapper</code></dt>
<dd>对每个元素应用、产生 <code>double</code> 结果的函数（<code>ToDoubleFunction&lt;? super T&gt;</code>）。它应当非干扰（不改动流的数据源）且无状态（结果只依赖入参），否则在并行流下结果不可预测。</dd>
</dl>

## 返回值

返回一条新的 `DoubleStream`，按原流顺序依次包含每个元素经 `mapper` 转换后的结果。原流未被消费，也没有被修改；新流与当前流共用同一条管道，延迟执行。原流为空时得到空的 `DoubleStream`。

## 示例

<!-- doctest java/util/stream/Stream/StreamJob034.java#mapToDouble-basic -->
```java
DoubleStream doubles = Stream.of("a", "bb", "ccc").mapToDouble(String::length);
System.out.println("toArray -> " + Arrays.toString(doubles.toArray()));
// => toArray -> [1.0, 2.0, 3.0]
System.out.println("sum     -> " + Stream.of("1.5", "2.5").mapToDouble(Double::parseDouble).sum());
// => sum     -> 4.0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Stream#mapToDouble}}

## 参见

- {{Jref java.util.stream.Stream#mapToInt}}：映射成 `int` 流
- {{Jref java.util.stream.Stream#mapToLong}}：映射成 `long` 流
- {{Jref java.util.stream.Stream#map}}：映射成任意对象流
- [`DoubleStream`](../../DoubleStream/)：`double` 原始类型流
- [`Stream`](../index.md)：这个类型的全部成员
