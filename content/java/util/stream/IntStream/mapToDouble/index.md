---
title: mapToDouble()
compat: java.util.stream.IntStream#mapToDouble
---

# mapToDouble()

```java
public abstract DoubleStream mapToDouble(java.util.function.IntToDoubleFunction mapper)
```

## 描述

`IntStream` 的 **`mapToDouble(IntToDoubleFunction)`** 把每个 `int` 元素映射成一个 `double`，得到的是 `DoubleStream`。它是**无状态的中间操作**，个数保持不变。

从整数流切到小数流用这个方法，不需要先 `boxed()` 再 `map`。

## 参数

<dl class="api-list">
<dt><code>mapper</code></dt>
<dd>应用到每个元素上的函数（<code>IntToDoubleFunction</code>，<code>int -&gt; double</code>），应当无状态、不干扰。</dd>
</dl>

## 返回值

返回元素为 `mapper` 结果的新 `DoubleStream`。延迟执行，可在后面继续接 `DoubleStream` 的操作（如 `average`、`sum`、`boxed`）。

## 示例

<!-- doctest java/util/stream/IntStream/IntStreamJob24.java#mapToDouble-basic -->
```java
System.out.println("int 除以 2.0: " + Arrays.toString(IntStream.of(1, 2, 3).mapToDouble(x -> x / 2.0).toArray()));
// => int 除以 2.0: [0.5, 1.0, 1.5]
System.out.println("含负数: " + Arrays.toString(IntStream.of(-2, 0, 5).mapToDouble(x -> x * 0.5).toArray()));
// => 含负数: [-1.0, 0.0, 2.5]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.IntStream#mapToDouble}}

## 参见

- {{Jref java.util.stream.IntStream#asDoubleStream}}：把每个元素直接扩宽为 `double`
- {{Jref java.util.stream.IntStream#mapToLong}}：转成 `LongStream`
- {{Jref java.util.stream.IntStream#mapToObj}}：转成对象流
- [`IntStream`](../index.md)：这个类型的全部成员
