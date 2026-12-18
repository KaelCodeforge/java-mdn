---
title: ints()
compat: java.util.Random#ints
---

# ints()

```java
public IntStream ints()
public IntStream ints(int randomNumberOrigin, int randomNumberBound)
public IntStream ints(long streamSize)
public IntStream ints(long streamSize, int randomNumberOrigin, int randomNumberBound)
```

## 描述

`Random` 的 **`ints`** 返回伪随机 `int` 值的流：四个重载分别指定流的长度，以及每个值所在的范围 `[origin, bound)`。

- 无参重载返回**实际无限**的流，每个值相当于调用 `nextInt()` 的结果。
- 带 `streamSize` 的重载返回正好 `streamSize` 个值，每个值相当于 `nextInt()` 的结果。
- 带 `origin` 与 `bound` 的重载返回范围 `[randomNumberOrigin, randomNumberBound)` 内的值，生成方式先尝试 `nextInt(bound - origin) + origin`，区间无法用 `int` 表示时改用拒绝采样。
- 无限流的实现等价于传入 `Long.MAX_VALUE` 作为长度，使用时需要 `limit` 之类的短路操作截取所需数量。
- 范围要求 `randomNumberOrigin < randomNumberBound`；不满足时抛 `IllegalArgumentException`。

## 参数

<dl class="api-list">
<dt><code>randomNumberOrigin</code></dt>
<dd>每个随机值的下界（包含）。</dd>
<dt><code>randomNumberBound</code></dt>
<dd>每个随机值的上界（不包含）。</dd>
<dt><code>streamSize</code></dt>
<dd>要生成的值的个数，不能为负。</dd>
</dl>

## 返回值

返回 `IntStream`：无 `streamSize` 的重载返回实际无限的流，有 `streamSize` 的重载返回恰好 `streamSize` 个值；带范围的流每个值都落在 `[randomNumberOrigin, randomNumberBound)` 内，否则每个值相当于一次 `nextInt()`。

## 异常

| 情况 | 抛出的异常 | 消息 |
|---|---|---|
| `streamSize` 小于 0 | `IllegalArgumentException` | `size must be non-negative` |
| `randomNumberOrigin` 大于或等于 `randomNumberBound` | `IllegalArgumentException` | `bound must be greater than origin` |

## 示例

**固定长度**

<!-- doctest java/util/Random/RandomJob065.java#ints-streamSize -->
```java
int[] intsFixed = new Random(42L).ints(5).toArray();
System.out.println("ints(5) -> " + Arrays.toString(intsFixed));
// => ints(5) -> [-1170105035, 234785527, -1360544799, 205897768, 1325939940]
```
<!-- /doctest -->

**指定范围**

<!-- doctest java/util/Random/RandomJob065.java#ints-range -->
```java
int[] intsBounded = new Random(42L).ints(5, 10, 20).toArray();
boolean intsInRange = true;
for (int v : intsBounded) {
    if (v < 10 || v >= 20) intsInRange = false;
}
System.out.println("ints(5, 10, 20) -> " + Arrays.toString(intsBounded));
// => ints(5, 10, 20) -> [10, 13, 18, 14, 10]
System.out.println("全部落在 [10, 20) -> " + intsInRange);
// => 全部落在 [10, 20) -> true
int[] intsUnboundedRange = new Random(42L).ints(10, 20).limit(4).toArray();
System.out.println("ints(10, 20).limit(4) -> " + Arrays.toString(intsUnboundedRange));
// => ints(10, 20).limit(4) -> [10, 13, 18, 14]
```
<!-- /doctest -->

带两个参数的重载是无限流，示例用 `limit` 截取了前四个值；所有值都落在 `[origin, bound)` 内。

**无参无限流**

<!-- doctest java/util/Random/RandomJob065.java#ints-unbounded -->
```java
int[] intsPrefix = new Random(42L).ints().limit(4).toArray();
System.out.println("ints().limit(4) -> " + Arrays.toString(intsPrefix));
// => ints().limit(4) -> [-1170105035, 234785527, -1360544799, 205897768]
```
<!-- /doctest -->

**非法参数**

<!-- doctest java/util/Random/RandomJob065.java#ints-invalid -->
```java
try {
    new Random(42L).ints(-1);
} catch (IllegalArgumentException e) {
    System.out.println("streamSize=-1 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => streamSize=-1 抛: IllegalArgumentException，消息 size must be non-negative
}
try {
    new Random(42L).ints(10, 10);
} catch (IllegalArgumentException e) {
    System.out.println("origin>=bound 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => origin>=bound 抛: IllegalArgumentException，消息 bound must be greater than origin
}
try {
    new Random(42L).ints(1, 10, 5);
} catch (IllegalArgumentException e) {
    System.out.println("带 size 的非法范围抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => 带 size 的非法范围抛: IllegalArgumentException，消息 bound must be greater than origin
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Random#ints, java.util.Random#ints-int-int, java.util.Random#ints-long, java.util.Random#ints-long-int-int}}

## 参见

- {{Jref java.util.Random#nextInt}} —— 单个随机 `int`
- {{Jref java.util.Random#longs}} —— 对应的 `long` 流
- {{Jref java.util.Random#doubles}} —— 对应的 `double` 流
- [`Random`](../index.md) —— 这个类型的全部成员
