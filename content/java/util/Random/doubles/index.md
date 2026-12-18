---
title: doubles()
compat: java.util.Random#doubles
---

# doubles()

```java
public DoubleStream doubles()
public DoubleStream doubles(double randomNumberOrigin, double randomNumberBound)
public DoubleStream doubles(long streamSize)
public DoubleStream doubles(long streamSize, double randomNumberOrigin, double randomNumberBound)
```

## 描述

`Random` 的 **`doubles`** 返回伪随机 `double` 值的流：四个重载分别指定流的长度，以及每个值所在的范围 `[origin, bound)`。

- 无参重载返回**实际无限**的流，每个值在 `0.0`（含）到 `1.0`（不含）之间，相当于调用 `nextDouble()` 的结果。
- 带 `streamSize` 的重载返回正好 `streamSize` 个值，范围同样是 `[0.0, 1.0)`。
- 带 `origin` 与 `bound` 的重载返回范围 `[randomNumberOrigin, randomNumberBound)` 内的值，生成方式等价于 `nextDouble()` 线性映射到该区间，并对舍入越界做修正。
- 无限流的实现等价于传入 `Long.MAX_VALUE` 作为长度，使用时需要 `limit` 之类的短路操作截取所需数量。
- 范围要求 `randomNumberOrigin < randomNumberBound`；不满足时（包括 `origin` 为 `NaN`）抛 `IllegalArgumentException`。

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

返回 `DoubleStream`：无 `streamSize` 的重载返回实际无限的流，有 `streamSize` 的重载返回恰好 `streamSize` 个值；不带范围的流每个值在 `[0.0, 1.0)` 内，带范围的流每个值在 `[randomNumberOrigin, randomNumberBound)` 内。

## 异常

| 情况 | 抛出的异常 | 消息 |
|---|---|---|
| `streamSize` 小于 0 | `IllegalArgumentException` | `size must be non-negative` |
| `randomNumberOrigin` 大于或等于 `randomNumberBound`（含 `NaN` 边界） | `IllegalArgumentException` | `bound must be greater than origin` |

## 示例

**固定长度**

<!-- doctest java/util/Random/RandomJob065.java#doubles-streamSize -->
```java
double[] doublesFixed = new Random(42L).doubles(3).toArray();
System.out.println("doubles(3) -> " + Arrays.toString(doublesFixed));
// => doubles(3) -> [0.7275636800328681, 0.6832234717598454, 0.30871945533265976]
```
<!-- /doctest -->

**指定范围**

<!-- doctest java/util/Random/RandomJob065.java#doubles-range -->
```java
double[] doublesBounded = new Random(42L).doubles(4, 1.0, 2.0).toArray();
boolean doublesInRange = true;
for (double v : doublesBounded) {
    if (!(v >= 1.0 && v < 2.0)) doublesInRange = false;
}
System.out.println("doubles(4, 1.0, 2.0) -> " + Arrays.toString(doublesBounded));
// => doubles(4, 1.0, 2.0) -> [1.7275636800328682, 1.6832234717598453, 1.3087194553326598, 1.2770784900741368]
System.out.println("全部落在 [1.0, 2.0) -> " + doublesInRange);
// => 全部落在 [1.0, 2.0) -> true
double[] doublesUnboundedRange = new Random(42L).doubles(-1.0, 1.0).limit(3).toArray();
System.out.println("doubles(-1.0, 1.0).limit(3) -> " + Arrays.toString(doublesUnboundedRange));
// => doubles(-1.0, 1.0).limit(3) -> [0.4551273600657362, 0.36644694351969087, -0.38256108933468047]
```
<!-- /doctest -->

带两个参数的重载是无限流，示例用 `limit` 截取了前三个值；所有值都严格落在 `[origin, bound)` 内。

**无参无限流**

<!-- doctest java/util/Random/RandomJob065.java#doubles-unbounded -->
```java
double[] doublesPrefix = new Random(42L).doubles().limit(3).toArray();
System.out.println("doubles().limit(3) -> " + Arrays.toString(doublesPrefix));
// => doubles().limit(3) -> [0.7275636800328681, 0.6832234717598454, 0.30871945533265976]
```
<!-- /doctest -->

**非法参数**

<!-- doctest java/util/Random/RandomJob065.java#doubles-invalid -->
```java
try {
    new Random(42L).doubles(-1);
} catch (IllegalArgumentException e) {
    System.out.println("streamSize=-1 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => streamSize=-1 抛: IllegalArgumentException，消息 size must be non-negative
}
try {
    new Random(42L).doubles(2.0, 2.0);
} catch (IllegalArgumentException e) {
    System.out.println("origin>=bound 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => origin>=bound 抛: IllegalArgumentException，消息 bound must be greater than origin
}
try {
    new Random(42L).doubles(1, 3.0, 2.0);
} catch (IllegalArgumentException e) {
    System.out.println("带 size 的非法范围抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => 带 size 的非法范围抛: IllegalArgumentException，消息 bound must be greater than origin
}
try {
    new Random(42L).doubles(Double.NaN, 1.0);
} catch (IllegalArgumentException e) {
    System.out.println("origin 为 NaN 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => origin 为 NaN 抛: IllegalArgumentException，消息 bound must be greater than origin
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Random#doubles, java.util.Random#doubles-double-double, java.util.Random#doubles-long, java.util.Random#doubles-long-double-double}}

## 参见

- {{Jref java.util.Random#nextDouble}} —— 单个 `[0.0, 1.0)` 随机小数
- {{Jref java.util.Random#ints}} —— 对应的 `int` 流
- {{Jref java.util.Random#longs}} —— 对应的 `long` 流
- [`Random`](../index.md) —— 这个类型的全部成员
