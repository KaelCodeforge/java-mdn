---
title: round()
compat: java.lang.StrictMath#round
---

# round()

```java
public static long round(double value)
public static int round(float value)
```

## 描述

`StrictMath` 的 **`round`** 返回与参数最接近的 `long` 或 `int`，恰好居中（`.5`）时向正无穷方向取整。

和 `rint` 的“五成双”不同，`round` 对半值一律向上：`round(2.5)` 是 `3`，`round(-1.5)` 是 `-1`。它返回整数类型，真正给浮点数做四舍五入。`StrictMath.round` 直接委托给 `Math.round`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要舍入的浮点值；<code>double</code> 重载舍入为 <code>long</code>，<code>float</code> 重载舍入为 <code>int</code>。</dd>
</dl>

## 返回值

返回 `value` 舍入到最近整数后的值，`double` 输入返回 `long`，`float` 输入返回 `int`；半值向正无穷方向取整。特殊情况：

| `value` | 结果 |
|---|---|
| `NaN` | `0` |
| 负无穷，或小于等于 `Long.MIN_VALUE` / `Integer.MIN_VALUE` 的值 | `Long.MIN_VALUE` / `Integer.MIN_VALUE` |
| 正无穷，或大于等于 `Long.MAX_VALUE` / `Integer.MAX_VALUE` 的值 | `Long.MAX_VALUE` / `Integer.MAX_VALUE` |

也就是说结果永远不会溢出回绕，而是钳制在目标整数类型的上下界。

## 示例

**基本用法**

<!-- doctest java/lang/StrictMath/StrictMathFloatStepsDemo.java#round-basic -->
```java
System.out.println("StrictMath.round(1.4)   -> " + StrictMath.round(1.4));
// => StrictMath.round(1.4)   -> 1
System.out.println("StrictMath.round(1.5)   -> " + StrictMath.round(1.5));
// => StrictMath.round(1.5)   -> 2
System.out.println("StrictMath.round(2.5)   -> " + StrictMath.round(2.5));
// => StrictMath.round(2.5)   -> 3
System.out.println("StrictMath.round(-1.5)  -> " + StrictMath.round(-1.5));
// => StrictMath.round(-1.5)  -> -1
System.out.println("StrictMath.round(-1.6)  -> " + StrictMath.round(-1.6));
// => StrictMath.round(-1.6)  -> -2
System.out.println("StrictMath.round(2.5f)  -> " + StrictMath.round(2.5f));
// => StrictMath.round(2.5f)  -> 3
```
<!-- /doctest -->

**特殊值与溢出钳制**

<!-- doctest java/lang/StrictMath/StrictMathFloatStepsDemo.java#round-special -->
```java
System.out.println("StrictMath.round(Double.NaN) -> " + StrictMath.round(Double.NaN));
// => StrictMath.round(Double.NaN) -> 0
System.out.println("StrictMath.round(Float.NaN)  -> " + StrictMath.round(Float.NaN));
// => StrictMath.round(Float.NaN)  -> 0
System.out.println("StrictMath.round(Double.POSITIVE_INFINITY) -> " + StrictMath.round(Double.POSITIVE_INFINITY));
// => StrictMath.round(Double.POSITIVE_INFINITY) -> 9223372036854775807
System.out.println("StrictMath.round(Double.NEGATIVE_INFINITY) -> " + StrictMath.round(Double.NEGATIVE_INFINITY));
// => StrictMath.round(Double.NEGATIVE_INFINITY) -> -9223372036854775808
System.out.println("StrictMath.round(Float.MAX_VALUE) -> " + StrictMath.round(Float.MAX_VALUE));
// => StrictMath.round(Float.MAX_VALUE) -> 2147483647
System.out.println("StrictMath.round(Double.MAX_VALUE) -> " + StrictMath.round(Double.MAX_VALUE));
// => StrictMath.round(Double.MAX_VALUE) -> 9223372036854775807
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StrictMath#round-double, java.lang.StrictMath#round-float}}

## 参见

- {{Jref java.lang.StrictMath#rint}} —— 取整到 `double`，半值取偶
- {{Jref java.lang.StrictMath#floor}} —— 向下取整
- {{Jref java.lang.StrictMath#ceil}} —— 向上取整
- [`StrictMath`](../index.md) —— 这个类型的全部成员
