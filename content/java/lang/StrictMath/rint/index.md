---
title: rint()
compat: java.lang.StrictMath#rint
---

# rint()

```java
public static double rint(double value)
```

## 描述

`StrictMath` 的 **`rint(double)`** 返回与参数最接近、且等于某个数学整数的 `double` 值；如果两个整数同样接近，取**偶数**那个。

它采用 IEEE 754 的“四舍六入五成双”（银行家舍入）：`rint(2.5)` 是 `2.0`，`rint(3.5)` 是 `4.0`。返回值仍然是 `double`，不会像 `round` 那样转成 `long` 或 `int`，也不做溢出钳制。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要舍入到数学整数的 <code>double</code> 值。</dd>
</dl>

## 返回值

返回与 `value` 最接近、且等于数学整数的 `double` 值，恰好居中时取偶数整数。特殊情况：

| `value` | 结果 |
|---|---|
| 本身已等于数学整数 | 与参数相同 |
| `NaN` | `NaN` |
| 正无穷或负无穷 | 与参数相同 |
| `+0.0` 或 `-0.0` | 与参数相同（保留符号） |

## 示例

**基本用法**

<!-- doctest java/lang/StrictMath/StrictMathFloatStepsDemo.java#rint-basic -->
```java
System.out.println("StrictMath.rint(1.4)  -> " + StrictMath.rint(1.4));
// => StrictMath.rint(1.4)  -> 1.0
System.out.println("StrictMath.rint(1.6)  -> " + StrictMath.rint(1.6));
// => StrictMath.rint(1.6)  -> 2.0
System.out.println("StrictMath.rint(-1.5) -> " + StrictMath.rint(-1.5));
// => StrictMath.rint(-1.5) -> -2.0
System.out.println("StrictMath.rint(2.5)  -> " + StrictMath.rint(2.5));
// => StrictMath.rint(2.5)  -> 2.0
System.out.println("StrictMath.rint(3.5)  -> " + StrictMath.rint(3.5));
// => StrictMath.rint(3.5)  -> 4.0
System.out.println("StrictMath.rint(3.0)  -> " + StrictMath.rint(3.0));
// => StrictMath.rint(3.0)  -> 3.0
```
<!-- /doctest -->

**特殊值**

<!-- doctest java/lang/StrictMath/StrictMathFloatStepsDemo.java#rint-special -->
```java
System.out.println("StrictMath.rint(Double.NaN) -> " + StrictMath.rint(Double.NaN));
// => StrictMath.rint(Double.NaN) -> NaN
System.out.println("StrictMath.rint(Double.POSITIVE_INFINITY) -> " + StrictMath.rint(Double.POSITIVE_INFINITY));
// => StrictMath.rint(Double.POSITIVE_INFINITY) -> Infinity
System.out.println("StrictMath.rint(-0.4) -> " + StrictMath.rint(-0.4) + "，1.0 / 结果 = " + (1.0 / StrictMath.rint(-0.4)));
// => StrictMath.rint(-0.4) -> -0.0，1.0 / 结果 = -Infinity
System.out.println("StrictMath.rint(-0.0) -> " + StrictMath.rint(-0.0) + "，1.0 / 结果 = " + (1.0 / StrictMath.rint(-0.0)));
// => StrictMath.rint(-0.0) -> -0.0，1.0 / 结果 = -Infinity
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StrictMath#rint}}

## 参见

- {{Jref java.lang.StrictMath#round-double}} —— 四舍五入到 `long` / `int`，`.5` 向上取整
- {{Jref java.lang.StrictMath#ceil}} —— 向上取整到数学整数
- {{Jref java.lang.StrictMath#floor}} —— 向下取整到数学整数
- [`StrictMath`](../index.md) —— 这个类型的全部成员
