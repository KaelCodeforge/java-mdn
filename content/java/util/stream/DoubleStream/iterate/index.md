---
title: iterate()
compat: java.util.stream.DoubleStream#iterate
---

# iterate()

```java
public static DoubleStream iterate(double seed, java.util.function.DoubleUnaryOperator function)
```

## 描述

`iterate` 返回一个无限的顺序有序流，由对初始元素 `seed` 反复应用函数 `function` 产生，元素序列为 `seed`、`f(seed)`、`f(f(seed))` 等。流中位置 0 的元素就是给定的 `seed`；对于 `n > 0`，位置 `n` 的元素是把函数 `f` 应用到位置 `n - 1` 的元素上的结果。

## 参数

<dl class="api-list">
<dt><code>seed</code></dt>
<dd>初始元素，也就是流中第一个元素。</dd>
<dt><code>function</code></dt>
<dd>应用到前一个元素上以产生新元素的一元函数（<code>DoubleUnaryOperator</code>）。</dd>
</dl>

## 返回值

返回一个新的无限顺序 `DoubleStream`；必须配合 `limit` 等操作截断后才能作为有限集合使用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `function` 为 `null` | `NullPointerException` |

它是延迟求值的：函数只会在元素被消费时被调用。需要无序的生成方式时用 `generate`。

## 示例

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob026.java#iterate-basic -->
```java
System.out.println("翻倍: " + Arrays.toString(DoubleStream.iterate(1.0, x -> x * 2).limit(5).toArray()));
// => 翻倍: [1.0, 2.0, 4.0, 8.0, 16.0]
System.out.println("递减: " + Arrays.toString(DoubleStream.iterate(1.0, x -> x / 2).limit(4).toArray()));
// => 递减: [1.0, 0.5, 0.25, 0.125]
System.out.println("第一个元素是 seed: " + DoubleStream.iterate(7.5, x -> x + 1).findFirst().getAsDouble());
// => 第一个元素是 seed: 7.5
```
<!-- /doctest -->

**传入 null 函数**

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob026.java#iterate-null -->
```java
try {
    DoubleStream.iterate(1.0, null);
} catch (NullPointerException ex) {
    System.out.println("iterate(1.0, null) -> " + ex.getClass().getSimpleName());
// => iterate(1.0, null) -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#iterate}}

## 参见

- {{Jref java.util.stream.DoubleStream#generate}}：由无参供应函数生成无限流
- {{Jref java.util.stream.DoubleStream#limit}}：截断无限流
- {{Jref java.util.stream.LongStream#range}}：按区间创建有限流
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
