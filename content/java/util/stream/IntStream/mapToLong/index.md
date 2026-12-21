---
title: mapToLong()
compat: java.util.stream.IntStream#mapToLong
---

# mapToLong()

```java
public abstract LongStream mapToLong(java.util.function.IntToLongFunction mapper)
```

## 描述

`IntStream` 的 **`mapToLong(IntToLongFunction)`** 把每个 `int` 元素映射成一个 `long`，得到 `LongStream`。它是**无状态的中间操作**，个数保持不变。

## 参数

<dl class="api-list">
<dt><code>mapper</code></dt>
<dd>应用到每个元素上的函数（<code>IntToLongFunction</code>，<code>int -&gt; long</code>），应当无状态、不干扰。</dd>
</dl>

## 返回值

返回元素为 `mapper` 结果的新 `LongStream`。延迟执行。需要做不会在 32 位上溢出的累加或乘法时，这是最直接的转换渠道。

## 示例

<!-- doctest java/util/stream/IntStream/IntStreamJob24.java#mapToLong-basic -->
```java
System.out.println("乘十亿: " + Arrays.toString(IntStream.of(1, 2, 3).mapToLong(x -> x * 1_000_000_000L).toArray()));
// => 乘十亿: [1000000000, 2000000000, 3000000000]
System.out.println("Integer.MAX_VALUE + 1 用 long 不溢出: " + Arrays.toString(IntStream.of(Integer.MAX_VALUE).mapToLong(x -> (long) x + 1).toArray()));
// => Integer.MAX_VALUE + 1 用 long 不溢出: [2147483648]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.IntStream#mapToLong}}

## 参见

- {{Jref java.util.stream.IntStream#asLongStream}}：把每个元素直接扩宽为 `long`
- {{Jref java.util.stream.IntStream#mapToDouble}}：转成 `DoubleStream`
- {{Jref java.util.stream.IntStream#mapToObj}}：转成对象流
- [`IntStream`](../index.md)：这个类型的全部成员
