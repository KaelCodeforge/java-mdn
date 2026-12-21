---
title: IEEEremainder()
compat: java.lang.StrictMath#IEEEremainder
---

# IEEEremainder()

```java
public static double IEEEremainder(double value, double other)
```

## 描述

`StrictMath.IEEEremainder` 按 IEEE 754 标准计算两个参数相除的余数，结果满足 `f1 - f2 × n`，其中 `n` 是离精确商 `f1 / f2` 最近的整数；两个整数同样近时取偶数。

它和取模运算符 `%` 不同：`%` 相当于把商向零截断，而这里把商舍入到**最近的整数**（所以结果可能是负数，即便两个参数都是正数）。余数为零时，零的符号与被除数 `value` 相同。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>被除数（除以 <code>other</code> 的数）。</dd>
<dt><code>other</code></dt>
<dd>除数。</dd>
</dl>

## 返回值

返回 `double`，等于 `value - other × n`，其中 `n` 是离 `value / other` 最近的整数（平局取偶数）。特殊情况：

| 情况 | 结果 |
|---|---|
| 任一参数是 `NaN`，或 `value` 是无穷，或 `other` 是正零 / 负零 | `NaN` |
| `value` 有限而 `other` 是无穷 | 返回 `value` 本身 |

## 示例

**基本用法：商舍入到最近整数**

<!-- doctest java/lang/StrictMath/StrictMathJob019.java#IEEEremainder-basic -->
```java
System.out.println("IEEEremainder(5.0, 3.0)  -> " + StrictMath.IEEEremainder(5.0, 3.0));
// => IEEEremainder(5.0, 3.0)  -> -1.0
System.out.println("IEEEremainder(7.0, 2.0)  -> " + StrictMath.IEEEremainder(7.0, 2.0));
// => IEEEremainder(7.0, 2.0)  -> -1.0
System.out.println("IEEEremainder(-5.0, 3.0) -> " + StrictMath.IEEEremainder(-5.0, 3.0));
// => IEEEremainder(-5.0, 3.0) -> 1.0
System.out.println("-5.0 - 3.0 * round(-5.0/3.0) -> " + (-5.0 - 3.0 * Math.rint(-5.0 / 3.0)));
// => -5.0 - 3.0 * round(-5.0/3.0) -> 1.0
```
<!-- /doctest -->

`5.0 / 3.0` 约等于 1.667，最近的整数是 2，所以余数为 `5.0 - 3.0 × 2 = -1.0`；`7.0 / 2.0 = 3.5` 是平局，`n` 取偶数 4，余数为 `-1.0`。

**特殊值**

<!-- doctest java/lang/StrictMath/StrictMathJob019.java#IEEEremainder-special -->
```java
System.out.println("IEEEremainder(1.0, 0.0) -> " + StrictMath.IEEEremainder(1.0, 0.0));
// => IEEEremainder(1.0, 0.0) -> NaN
System.out.println("IEEEremainder(Double.NaN, 1.0) -> " + StrictMath.IEEEremainder(Double.NaN, 1.0));
// => IEEEremainder(Double.NaN, 1.0) -> NaN
System.out.println("IEEEremainder(1.0, Double.POSITIVE_INFINITY) -> "
        + StrictMath.IEEEremainder(1.0, Double.POSITIVE_INFINITY));
// => IEEEremainder(1.0, Double.POSITIVE_INFINITY) -> 1.0
```
<!-- /doctest -->

除数是零时不会抛异常，而是返回 `NaN`；除数为无穷时结果就是被除数。

## 版本兼容性

{{Compat java.lang.StrictMath#IEEEremainder}}

## 参见

- {{Jref java.lang.StrictMath#floorMod}} —— 整数版的取模，符号跟随除数
- {{Jref java.lang.StrictMath#floor}} —— 向下取整
- [`StrictMath`](../index.md) —— 这个类型的全部成员
