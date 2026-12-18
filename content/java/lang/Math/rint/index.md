---
title: rint()
compat: java.lang.Math#rint
---

# rint()

```java
public static double rint(double value)
```

## 描述

`Math` 的 **`rint`** 返回与参数最接近、数值上等于某个数学整数的 `double`；两个整数同样接近时取偶数（俗称“四舍六入五成双”）。它和 {{Jref java.lang.Math#round-double}} 的区别是：返回类型仍是 `double`（不是整数类型），而且平局取偶数而不是总向正无穷。

内部通常对应一条“按当前舍入模式取整”的指令。常见用法是把浮点数规整到整数附近的 `double` 值，同时避免 `round` 的 `long` / `int` 范围限制。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要取整的 <code>double</code> 值。</dd>
</dl>

## 返回值

返回与 `value` 最接近的、等于数学整数的 `double` 值；结果类型是 `double`，所以 `rint(2.5)` 打印出来是 `2.0`。特殊情况：

| 情况 | 结果 |
|---|---|
| 两个整数同样接近（小数部分为 `.5`） | 取偶数，如 `2.5 -> 2.0`、`3.5 -> 4.0`、`-2.5 -> -2.0` |
| 参数本身已是数学整数 | 原样返回 |
| 参数是 `NaN`、正负无穷、`+0.0` 或 `-0.0` | 原样返回 |

## 示例

**就近取整，平局取偶数**

<!-- doctest java/lang/Math/MathFloatStepsDemo.java#rint-basic -->
```java
System.out.println("Math.rint(2.5)  -> " + Math.rint(2.5));
// => Math.rint(2.5)  -> 2.0
System.out.println("Math.rint(3.5)  -> " + Math.rint(3.5));
// => Math.rint(3.5)  -> 4.0
System.out.println("Math.rint(-2.5) -> " + Math.rint(-2.5));
// => Math.rint(-2.5) -> -2.0
System.out.println("Math.rint(2.7)  -> " + Math.rint(2.7));
// => Math.rint(2.7)  -> 3.0
System.out.println("Math.rint(-2.7) -> " + Math.rint(-2.7));
// => Math.rint(-2.7) -> -3.0
System.out.println("Math.rint(2.0)  -> " + Math.rint(2.0));
// => Math.rint(2.0)  -> 2.0
```
<!-- /doctest -->

**特殊值原样返回**

<!-- doctest java/lang/Math/MathFloatStepsDemo.java#rint-special -->
```java
System.out.println("Math.rint(Double.NaN) -> " + Math.rint(Double.NaN));
// => Math.rint(Double.NaN) -> NaN
System.out.println("Math.rint(Double.POSITIVE_INFINITY) -> " + Math.rint(Double.POSITIVE_INFINITY));
// => Math.rint(Double.POSITIVE_INFINITY) -> Infinity
System.out.println("Math.rint(-0.0) -> " + Math.rint(-0.0));
// => Math.rint(-0.0) -> -0.0
System.out.println("Math.rint(0.0)  -> " + Math.rint(0.0));
// => Math.rint(0.0)  -> 0.0
```
<!-- /doctest -->

`NaN`、无穷和负零都会原样返回；负零打印为 `-0.0`，符号位保持不变。

## 版本兼容性

{{Compat java.lang.Math#rint}}

## 参见

- {{Jref java.lang.Math#round-double}} —— 取整为 `long` / `int`，平局向正无穷
- {{Jref java.lang.Math#ceil}} —— 向上取整
- {{Jref java.lang.Math#floor}} —— 向下取整
- [`Math`](../index.md) —— 这个类型的全部成员
