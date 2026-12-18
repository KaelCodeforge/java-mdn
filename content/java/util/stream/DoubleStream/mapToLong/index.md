---
title: mapToLong()
compat: java.util.stream.DoubleStream#mapToLong
---

# mapToLong()

```java
public abstract LongStream mapToLong(java.util.function.DoubleToLongFunction mapper)
```

## 描述

`DoubleStream` 的 **`mapToLong`** 把流里的每个 `double` 通过给定的 `DoubleToLongFunction` 转成 `long`，返回一个新的 `LongStream`。

这是一个**中间操作**（intermediate operation）：调用时不会立即计算，只有终止操作执行时，`mapper` 才会作用在每个流过的元素上。`mapper` 必须是无干扰、无状态的函数。

## 参数

<dl class="api-list">
<dt><code>mapper</code></dt>
<dd>无干扰、无状态的函数，对流的每个元素求值，决定映射后的 <code>long</code> 值。</dd>
</dl>

## 返回值

返回一个由映射结果组成的新的 `LongStream`（不是 `DoubleStream`）。流是惰性的；空流映射后仍为空流。结果类型是 `long`，适合需要 64 位整数结果的场景。

## 示例

**转换与空流**

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob027.java#mapToLong-basic -->
```java
System.out.println("乘十亿: " + Arrays.toString(DoubleStream.of(1.5, 2.5).mapToLong(d -> (long) (d * 1_000_000_000L)).toArray()));
// => 乘十亿: [1500000000, 2500000000]
System.out.println("负数截断: " + Arrays.toString(DoubleStream.of(-1.9, 3.9).mapToLong(d -> (long) d).toArray()));
// => 负数截断: [-1, 3]
System.out.println("空流: " + Arrays.toString(DoubleStream.empty().mapToLong(d -> (long) d).toArray()));
// => 空流: []
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#mapToLong}}

## 参见

- {{Jref java.util.stream.DoubleStream#map}} —— 映射成 `double`，留在 `DoubleStream`
- {{Jref java.util.stream.DoubleStream#mapToInt}} —— 映射成 `int`
- {{Jref java.util.stream.DoubleStream#mapToObj}} —— 映射成对象，得到 `Stream<U>`
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
