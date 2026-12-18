---
title: of()
compat: java.util.stream.LongStream#of
---

# of()

```java
public static LongStream of(long value)
public static LongStream of(long[] values)
```

## 描述

`of` 是创建 `LongStream` 的静态工厂方法，有两个重载：`of(long value)` 返回只含一个元素的顺序流；`of(long... values)` 返回按给定顺序包含全部值的顺序有序流，可以传数组，也可以直接写零个或多个 `long` 实参。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>单个元素的值，对应 <code>of(long)</code> 重载。</dd>
<dt><code>values</code></dt>
<dd>新流的元素，对应可变参数重载；可以传 <code>long[]</code> 数组，也可以传若干个 <code>long</code> 实参。不传参数时得到空流。</dd>
</dl>

## 返回值

返回一个顺序的 `LongStream`：`of(long)` 恰好包含 `value` 一个元素；`of(long...)` 按 `values` 的顺序包含全部元素，传空参数时长度为 0。每个流都是新对象。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `values` 为 `null`（调用 `of((long[]) null)`） | `NullPointerException` |

传入数组时，流的元素来自该数组；流是惰性消费的，创建之后修改数组会影响流的元素。

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamJob026.java#of-basic -->
```java
System.out.println("单个元素: " + Arrays.toString(LongStream.of(42L).toArray()));
// => 单个元素: [42]
System.out.println("多个元素: " + Arrays.toString(LongStream.of(1L, 2L, 3L).toArray()));
// => 多个元素: [1, 2, 3]
System.out.println("传数组: " + Arrays.toString(LongStream.of(new long[]{7L, 8L}).toArray()));
// => 传数组: [7, 8]
System.out.println("不传参数的长度: " + LongStream.of().toArray().length);
// => 不传参数的长度: 0
```
<!-- /doctest -->

<!-- doctest java/util/stream/LongStream/LongStreamJob026.java#of-null -->
```java
try {
    LongStream.of((long[]) null);
} catch (NullPointerException ex) {
    System.out.println("of((long[]) null) -> " + ex.getClass().getSimpleName());
// => of((long[]) null) -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.LongStream#of-long, java.util.stream.LongStream#of-long-2}}

## 参见

- {{Jref java.util.stream.LongStream#empty}}：创建空流
- {{Jref java.util.stream.LongStream#range}} / {{Jref java.util.stream.LongStream#rangeClosed}}：按整数区间创建流
- {{Jref java.util.stream.LongStream#builder}}：逐个添加元素后再构建流
- [`LongStream`](../index.md) —— 这个类型的全部成员
