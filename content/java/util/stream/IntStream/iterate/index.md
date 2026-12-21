---
title: iterate()
compat: java.util.stream.IntStream#iterate
---

# iterate()

```java
public static IntStream iterate(int seed, java.util.function.IntUnaryOperator function)
```

## 描述

`IntStream` 的静态方法 **`iterate`** 返回一个无限的顺序有序 `IntStream`：对初始元素 `seed` 反复应用函数 `function`，得到 `seed`、`function(seed)`、`function(function(seed))` 等元素。

流中位置 `0` 的元素就是传入的 `seed`；对于 `n > 0`，位置 `n` 的元素是 `function` 应用到位置 `n - 1` 的元素上的结果。

## 参数

<dl class="api-list">
<dt><code>seed</code></dt>
<dd>初始元素，也就是流中第一个元素。</dd>
<dt><code>function</code></dt>
<dd>应用到前一个元素上以产生新元素的一元运算函数（<code>IntUnaryOperator</code>）。不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回一个**新的**无限顺序有序 `IntStream`。流是无限的，通常要配合 `limit` 等方法截断。它是有序的，并且按迭代顺序产生元素，与 `generate` 的无序不同。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `function` 为 `null` | `NullPointerException` |

## 示例

**倍增序列**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#iterate-times-two -->
```java
int[] powers = IntStream.iterate(1, value -> value * 2).limit(6).toArray();
System.out.println("iterate 倍增: " + Arrays.toString(powers));
// => iterate 倍增: [1, 2, 4, 8, 16, 32]
```
<!-- /doctest -->

**递减序列**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#iterate-minus -->
```java
int[] countdown = IntStream.iterate(10, value -> value - 3).limit(4).toArray();
System.out.println("iterate 递减: " + Arrays.toString(countdown));
// => iterate 递减: [10, 7, 4, 1]
```
<!-- /doctest -->

函数可以把值往任意方向变换，例如每次减 3。

**第一个元素就是 seed**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#iterate-seed-first -->
```java
System.out.println("iterate 第一个元素就是 seed: " + IntStream.iterate(42, value -> value + 1).findFirst().getAsInt());
// => iterate 第一个元素就是 seed: 42
```
<!-- /doctest -->

位置 0 不经过函数变换，直接是传入的 `seed`。

**函数为 null**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#iterate-null -->
```java
try {
    IntStream.iterate(0, null);
} catch (NullPointerException e) {
    System.out.println("iterate(0, null): " + e.getClass().getSimpleName());
// => iterate(0, null): NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.IntStream#iterate}}

## 参见

- {{Jref java.util.stream.IntStream#generate}}：由 supplier 生成无限的、无序的流
- {{Jref java.util.stream.IntStream#range}}：生成有限整数范围（不含上界）
- {{Jref java.util.stream.IntStream#rangeClosed}}：生成有限整数范围（含上界）
- [`IntStream`](../index.md)：这个类型的全部成员
