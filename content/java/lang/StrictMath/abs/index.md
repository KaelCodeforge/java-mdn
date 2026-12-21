---
title: abs()
compat: java.lang.StrictMath#abs
---

# abs()

```java
public static double abs(double value)
public static float abs(float value)
public static int abs(int value)
public static long abs(long value)
```

## 描述

`StrictMath.abs` 返回参数的绝对值：参数非负时原样返回，为负时返回它的相反数。

对 `float` 和 `double` 来说，效果等价于把符号位清零：`Float.intBitsToFloat(0x7fffffff & Float.floatToIntBits(a))`（浮点数版本对应 `Double.longBitsToDouble((Double.doubleToLongBits(a) << 1) >>> 1)`）。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要求绝对值的参数，可以是 <code>int</code>、<code>long</code>、<code>float</code> 或 <code>double</code>。</dd>
</dl>

## 返回值

返回与参数同类型的绝对值。各类型的特殊情况不同：

| 参数 | 行为 |
|---|---|
| `int` / `long` 的 `MIN_VALUE` | 返回同一个值，仍然是负数（最小负数的相反数溢出） |
| `float` / `double` 的正零或负零 | 返回正零 `0.0` |
| 无穷 | 返回正无穷 |
| `NaN` | 返回 `NaN` |

## 示例

**各重载的基本用法**

<!-- doctest java/lang/StrictMath/StrictMathJob019.java#abs-basic -->
```java
System.out.println("abs(-5)     -> " + StrictMath.abs(-5));
// => abs(-5)     -> 5
System.out.println("abs(5L)     -> " + StrictMath.abs(5L));
// => abs(5L)     -> 5
System.out.println("abs(-2.5f)  -> " + StrictMath.abs(-2.5f));
// => abs(-2.5f)  -> 2.5
System.out.println("abs(-3.25)  -> " + StrictMath.abs(-3.25));
// => abs(-3.25)  -> 3.25
```
<!-- /doctest -->

**特殊值与最小负数**

<!-- doctest java/lang/StrictMath/StrictMathJob019.java#abs-special -->
```java
System.out.println("abs(-0.0)   -> " + StrictMath.abs(-0.0));
// => abs(-0.0)   -> 0.0
System.out.println("abs(Double.NaN) -> " + StrictMath.abs(Double.NaN));
// => abs(Double.NaN) -> NaN
System.out.println("abs(Double.NEGATIVE_INFINITY) -> " + StrictMath.abs(Double.NEGATIVE_INFINITY));
// => abs(Double.NEGATIVE_INFINITY) -> Infinity
System.out.println("abs(Integer.MIN_VALUE) -> " + StrictMath.abs(Integer.MIN_VALUE));
// => abs(Integer.MIN_VALUE) -> -2147483648
```
<!-- /doctest -->

注意最后一行 `abs(Integer.MIN_VALUE)` 仍是 `-2147483648`：`int` 能表示的正数最大到 `2147483647`，装不下它的相反数，所以不会抛异常而是原样返回负数。

## 版本兼容性

{{Compat java.lang.StrictMath#abs-double, java.lang.StrictMath#abs-float, java.lang.StrictMath#abs-int, java.lang.StrictMath#abs-long}}

## 参见

- {{Jref java.lang.StrictMath#max}} —— 取两个数的较大者
- {{Jref java.lang.StrictMath#min}} —— 取两个数的较小者
- {{Jref java.lang.StrictMath#copySign}} —— 只取符号位
- [`StrictMath`](../index.md) —— 这个类型的全部成员
