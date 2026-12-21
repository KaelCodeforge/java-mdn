---
title: nextDouble()
compat: java.util.SplittableRandom#nextDouble
---

# nextDouble()

```java
public double nextDouble()
public double nextDouble(double bound)
public double nextDouble(double origin, double bound)
```

## 描述

`SplittableRandom` 的 **`nextDouble()`** 返回一个伪随机的 `double` 值：无参形式在 `[0.0, 1.0)` 内，单参数形式在 `[0.0, bound)` 内，双参数形式在 `[origin, bound)` 内。

## 参数

<dl class="api-list">
<dt><code>bound</code></dt>
<dd>上界（不包含），必须为正数（对于双参数重载，是与 <code>origin</code> 一起给出的上界）。</dd>
<dt><code>origin</code></dt>
<dd>返回值的下界（包含），是可能返回的最小值。</dd>
</dl>

## 返回值

- `nextDouble()`：返回一个介于 `0.0`（包含）与 `1.0`（不包含）之间的伪随机 `double` 值。
- `nextDouble(double bound)`：返回一个介于 `0.0`（包含）与 `bound`（不包含）之间的伪随机 `double` 值。
- `nextDouble(double origin, double bound)`：返回一个介于 `origin`（包含）与 `bound`（不包含）之间的伪随机 `double` 值。

下界包含在上界之内，上界永远取不到；当浮点舍入使结果可能碰到 `bound` 时，实现会把它调整为紧邻 `bound` 下方可表示的数。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `bound` 不大于 0（为 0、负数或 `NaN`），单参数重载 | `IllegalArgumentException` |
| `origin` 大于或等于 `bound`（或其中任一为 `NaN`），双参数重载 | `IllegalArgumentException` |

## 示例

**三种重载各取一个值**

<!-- doctest java/util/SplittableRandom/SplittableRandomJob077.java#nextDouble-basic -->
```java
SplittableRandom rngNextDouble = new SplittableRandom(42L);
System.out.println("nextDouble() -> " + String.format("%.6f", rngNextDouble.nextDouble()));
// => nextDouble() -> 0.741565
System.out.println("nextDouble(10.0) -> " + String.format("%.6f", rngNextDouble.nextDouble(10.0)));
// => nextDouble(10.0) -> 1.599104
System.out.println("nextDouble(5.0, 6.0) -> " + String.format("%.6f", rngNextDouble.nextDouble(5.0, 6.0)));
// => nextDouble(5.0, 6.0) -> 5.278601
```
<!-- /doctest -->

**范围内的取值检查**

<!-- doctest java/util/SplittableRandom/SplittableRandomJob077.java#nextDouble-range -->
```java
SplittableRandom rngDoubleRange = new SplittableRandom(42L);
boolean inUnit = true;
for (int i = 0; i < 50; i++) {
    double unit = rngDoubleRange.nextDouble();
    if (unit < 0.0 || unit >= 1.0) inUnit = false;
}
System.out.println("nextDouble() 全落在 [0.0, 1.0) -> " + inUnit);
// => nextDouble() 全落在 [0.0, 1.0) -> true
boolean inBounds = true;
for (int i = 0; i < 50; i++) {
    double bounded = rngDoubleRange.nextDouble(-2.0, 3.0);
    if (bounded < -2.0 || bounded >= 3.0) inBounds = false;
}
System.out.println("nextDouble(-2.0, 3.0) 全落在 [-2.0, 3.0) -> " + inBounds);
// => nextDouble(-2.0, 3.0) 全落在 [-2.0, 3.0) -> true
```
<!-- /doctest -->

**非法边界抛 IllegalArgumentException**

<!-- doctest java/util/SplittableRandom/SplittableRandomJob077.java#nextDouble-invalid -->
```java
try {
    new SplittableRandom(42L).nextDouble(0.0);
} catch (IllegalArgumentException e) {
    System.out.println("nextDouble(0.0) 抛 -> " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => nextDouble(0.0) 抛 -> IllegalArgumentException，消息: bound must be positive
}
try {
    new SplittableRandom(42L).nextDouble(2.0, 2.0);
} catch (IllegalArgumentException e) {
    System.out.println("nextDouble(2.0, 2.0) 抛 -> " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => nextDouble(2.0, 2.0) 抛 -> IllegalArgumentException，消息: bound must be greater than origin
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SplittableRandom#nextDouble, java.util.SplittableRandom#nextDouble-double, java.util.SplittableRandom#nextDouble-double-double}}

## 参见

- {{Jref java.util.SplittableRandom#doubles}} ：批量生成 `double` 值流
- {{Jref java.util.SplittableRandom#nextInt}} ：取伪随机 `int` 值
- [`SplittableRandom`](../index.md) ：这个类型的全部成员
