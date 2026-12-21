---
title: mapToLong()
compat: java.util.stream.Stream#mapToLong
---

# mapToLong()

```java
public abstract LongStream mapToLong(java.util.function.ToLongFunction<? super T> mapper)
```

## 描述

`Stream` 的 **`mapToLong`** 把每个元素经给定函数映射成一个 `long`，得到一条 `LongStream`，适合把计数、时间戳、大整数等 `long` 值收集到原始类型流里做 `sum`、`max`、`average` 等统计。

这是**中间操作**：`mapper` 在终结操作执行时才被逐个调用，调用本方法本身只负责把操作挂到管道上。返回的是新流，原流不被修改或消费。

对象流映射见 {{Jref java.util.stream.Stream#map}}，其他原始类型见 {{Jref java.util.stream.Stream#mapToInt}}、{{Jref java.util.stream.Stream#mapToDouble}}。

## 参数

<dl class="api-list">
<dt><code>mapper</code></dt>
<dd>对每个元素应用、产生 <code>long</code> 结果的函数（<code>ToLongFunction&lt;? super T&gt;</code>）。应当非干扰且无状态，例如 <code>Long::longValue</code> 或 <code>e -&gt; 1L</code>。</dd>
</dl>

## 返回值

返回一条新的 `LongStream`，按原流顺序包含每个元素映射后的 `long` 结果。原流保持不变，新流延迟执行；原流为空时得到空的 `LongStream`。

## 示例

<!-- doctest java/util/stream/Stream/StreamJob034.java#mapToLong-basic -->
```java
LongStream longs = Stream.of(1, 2, 3).mapToLong(Integer::longValue);
System.out.println("toArray -> " + Arrays.toString(longs.toArray()));
// => toArray -> [1, 2, 3]
System.out.println("sum     -> " + Stream.of(1_000_000_000L, 2_000_000_000L).mapToLong(Long::longValue).sum());
// => sum     -> 3000000000
System.out.println("空流 max -> " + Stream.<Integer>empty().mapToLong(Integer::longValue).max());
// => 空流 max -> OptionalLong.empty
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Stream#mapToLong}}

## 参见

- {{Jref java.util.stream.Stream#mapToInt}}：映射成 `int` 流
- {{Jref java.util.stream.Stream#mapToDouble}}：映射成 `double` 流
- {{Jref java.util.stream.Stream#map}}：映射成任意对象流
- [`LongStream`](../../LongStream/)：`long` 原始类型流
- [`Stream`](../index.md)：这个类型的全部成员
