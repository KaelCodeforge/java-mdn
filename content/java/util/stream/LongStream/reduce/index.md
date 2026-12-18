---
title: reduce()
compat: java.util.stream.LongStream#reduce
---

# reduce()

```java
public abstract OptionalLong reduce(java.util.function.LongBinaryOperator operation)
public abstract long reduce(long identity, java.util.function.LongBinaryOperator operation)
```

## 描述

`reduce` 使用结合累积函数把流的元素规约为一个值，有两个重载。`reduce(LongBinaryOperator)` 不提供初始值：以流的第一个元素作为初始结果，再依次与后续元素累积，结果放进 `OptionalLong`，因此能区分空流。`reduce(long, LongBinaryOperator)` 以 `identity` 为初始值，直接返回 `long`，空流时返回 `identity`。两者都是终结操作，且不要求顺序执行，可以并行归约。

带种子的重载等价写法是 `long result = identity; for (long element : 此流) result = operation.applyAsLong(result, element); return result;`，但不限于顺序执行。

累积函数必须满足结合律；`identity` 必须是单位元，传入非单位元值时结果相当于把该值当作额外首元素参与累积。总和、最小值、最大值、平均值都是归约的特例，例如求和可写为 `reduce(0L, Long::sum)`。

## 参数

<dl class="api-list">
<dt><code>identity</code></dt>
<dd>累积函数的单位元，即对所有 <code>x</code> 都满足 <code>operation.applyAsLong(identity, x) == x</code> 的初始值；只用于带初始值的重载。</dd>
<dt><code>operation</code></dt>
<dd>满足结合律、无干扰、无状态的二元函数（<code>LongBinaryOperator</code>），用于合并两个部分结果。</dd>
</dl>

## 返回值

`reduce(LongBinaryOperator)` 返回 `OptionalLong`：流非空时包含所有元素按累积函数归约的结果，流为空时返回 `OptionalLong.empty()`。`reduce(long, LongBinaryOperator)` 返回 `long`：以 `identity` 为初值依次累积所有元素的结果，流为空时返回 `identity`。

## 示例

**没有初始值（返回 OptionalLong）**

<!-- doctest java/util/stream/LongStream/LongStreamJob026.java#reduce-optional -->
```java
System.out.println("求和: " + LongStream.of(1, 2, 3, 4).reduce(Long::sum));
// => 求和: OptionalLong[10]
System.out.println("求最大值: " + LongStream.of(3, 9, 2).reduce((a, b) -> a > b ? a : b));
// => 求最大值: OptionalLong[9]
System.out.println("空流: " + LongStream.empty().reduce(Long::sum));
// => 空流: OptionalLong.empty
```
<!-- /doctest -->

**带初始值（返回 long）**

<!-- doctest java/util/stream/LongStream/LongStreamJob026.java#reduce-identity -->
```java
System.out.println("identity 0 求和: " + LongStream.of(1, 2, 3, 4).reduce(0L, Long::sum));
// => identity 0 求和: 10
System.out.println("identity 1 求积: " + LongStream.of(1, 2, 3, 4).reduce(1L, (a, b) -> a * b));
// => identity 1 求积: 24
System.out.println("空流返回 identity: " + LongStream.empty().reduce(42L, Long::sum));
// => 空流返回 identity: 42
System.out.println("非单位元当起点: " + LongStream.of(1, 2).reduce(100L, Long::sum));
// => 非单位元当起点: 103
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.LongStream#reduce-LongBinaryOperator, java.util.stream.LongStream#reduce-long-LongBinaryOperator}}

## 参见

- {{Jref java.util.stream.LongStream#sum}}：求和的特例
- {{Jref java.util.stream.LongStream#min}} / {{Jref java.util.stream.LongStream#max}}：最值的特例
- {{Jref java.util.stream.LongStream#collect}}：可变归约，把元素收集进可变容器
- [`LongStream`](../index.md) —— 这个类型的全部成员
