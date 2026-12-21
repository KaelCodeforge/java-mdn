---
title: doubles()
compat: java.util.SplittableRandom#doubles
---

# doubles()

```java
public DoubleStream doubles()
public DoubleStream doubles(double randomNumberOrigin, double randomNumberBound)
public DoubleStream doubles(long streamSize)
public DoubleStream doubles(long streamSize, double randomNumberOrigin, double randomNumberBound)
```

## 描述

`SplittableRandom` 的 **`doubles()`** 返回由本生成器（和/或由此拆分出的生成器）产生的伪随机 `double` 值流：无参形式无限流，各值在 `[0.0, 1.0)` 内；带 `origin`/`bound` 的形式限定在 `[origin, bound)` 内；带 `streamSize` 的形式只产生指定数量的值。

在流的 `parallel()` 模式下，流的各个分段会从本生成器或其拆分出的生成器取值。

## 参数

<dl class="api-list">
<dt><code>streamSize</code></dt>
<dd>要生成的值的个数，不能为负。</dd>
<dt><code>randomNumberOrigin</code></dt>
<dd>每个随机值的下界（包含）。</dd>
<dt><code>randomNumberBound</code></dt>
<dd>每个随机值的上界（不包含）。</dd>
</dl>

## 返回值

返回一个 `DoubleStream`：

- `doubles()`：一个实际上无限的伪随机 `double` 值流，每个值介于 `0.0`（包含）与 `1.0`（不包含）之间；实现上等价于 `doubles(Long.MAX_VALUE)`。
- `doubles(long streamSize)`：产生 `streamSize` 个伪随机 `double` 值，每个值在 `[0.0, 1.0)` 内。
- `doubles(double randomNumberOrigin, double randomNumberBound)`：一个实际上无限的流，每个值满足 `randomNumberOrigin <= v < randomNumberBound`。
- `doubles(long streamSize, double randomNumberOrigin, double randomNumberBound)`：产生 `streamSize` 个满足上述范围约束的值。

`streamSize` 为 0 时得到空流。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `streamSize` 小于零（带 `streamSize` 的重载） | `IllegalArgumentException` |
| `randomNumberOrigin` 大于或等于 `randomNumberBound`（或者为 `NaN`，因为 `origin < bound` 不成立；带两个边界参数的重载） | `IllegalArgumentException` |

## 示例

**固定种子产生确定的值流**

<!-- doctest java/util/SplittableRandom/SplittableRandomJob077.java#doubles-basic -->
```java
SplittableRandom rngDoubles = new SplittableRandom(42L);
System.out.println("doubles(4) -> " + rngDoubles.doubles(4)
        .mapToObj(d -> String.format("%.6f", d))
        .collect(Collectors.joining(", ")));
// => doubles(4) -> 0.741565, 0.159910, 0.278601, 0.344191
System.out.println("doubles(3).count() -> " + new SplittableRandom(42L).doubles(3).count());
// => doubles(3).count() -> 3
```
<!-- /doctest -->

**指定上下界**

<!-- doctest java/util/SplittableRandom/SplittableRandomJob077.java#doubles-bounded -->
```java
SplittableRandom rngBounded = new SplittableRandom(42L);
double[] doubleArr = rngBounded.doubles(4, 1.0, 2.0).toArray();
boolean doubleInRange = true;
for (double d : doubleArr) {
    if (d < 1.0 || d >= 2.0) doubleInRange = false;
}
System.out.println("doubles(4, 1.0, 2.0) 全落在 [1.0, 2.0) -> " + doubleInRange);
// => doubles(4, 1.0, 2.0) 全落在 [1.0, 2.0) -> true
System.out.println("首个值（保留 6 位小数）-> " + String.format("%.6f", doubleArr[0]));
// => 首个值（保留 6 位小数）-> 1.741565
```
<!-- /doctest -->

**非法参数抛 IllegalArgumentException**

<!-- doctest java/util/SplittableRandom/SplittableRandomJob077.java#doubles-invalid -->
```java
try {
    new SplittableRandom(42L).doubles(-1);
} catch (IllegalArgumentException e) {
    System.out.println("doubles(-1) 抛 -> " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => doubles(-1) 抛 -> IllegalArgumentException，消息: size must be non-negative
}
try {
    new SplittableRandom(42L).doubles(2.0, 1.0);
} catch (IllegalArgumentException e) {
    System.out.println("doubles(2.0, 1.0) 抛 -> " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => doubles(2.0, 1.0) 抛 -> IllegalArgumentException，消息: bound must be greater than origin
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SplittableRandom#doubles, java.util.SplittableRandom#doubles-double-double, java.util.SplittableRandom#doubles-long, java.util.SplittableRandom#doubles-long-double-double}}

## 参见

- {{Jref java.util.SplittableRandom#nextDouble}} ：一次取一个随机小数
- {{Jref java.util.SplittableRandom#ints}} ：`int` 值流
- {{Jref java.util.SplittableRandom#longs}} ：`long` 值流
- [`SplittableRandom`](../index.md) ：这个类型的全部成员
