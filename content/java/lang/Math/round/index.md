---
title: round()
compat: java.lang.Math#round
---

# round()

```java
public static long round(double value)
public static int round(float value)
```

## 描述

`Math` 的 **`round`** 返回最接近参数的整数，平局（恰好 `.5`）时统一向正无穷方向取整。有 `double` 和 `float` 两个重载，分别返回 `long` 和 `int`。

返回值是整数类型：`double` 重载返回 `long`，`float` 重载返回 `int`。平局规则和 {{Jref java.lang.Math#rint}} 不同：`round(2.5)` 是 `3`、`round(-2.5)` 是 `-2`，而 `rint` 这两者都取偶数（`2.0` 和 `-2.0`）。另外对超出范围的输入不会抛异常，而是饱和到 `Long` / `Integer` 的最小或最大值，需要留意。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要取整的浮点数：<code>double</code> 重载取整为 <code>long</code>，<code>float</code> 重载取整为 <code>int</code>。</dd>
</dl>

## 返回值

返回与参数最接近的整数，平局时向正无穷取整。类型规则和特殊情况见下表：

| 情况 | 结果 |
|---|---|
| `double` 重载 | 返回 `long` |
| `float` 重载 | 返回 `int` |
| 参数是 `NaN` | `0` |
| 参数是负无穷，或小于等于 `Long.MIN_VALUE` / `Integer.MIN_VALUE` | `Long.MIN_VALUE` / `Integer.MIN_VALUE` |
| 参数是正无穷，或大于等于 `Long.MAX_VALUE` / `Integer.MAX_VALUE` | `Long.MAX_VALUE` / `Integer.MAX_VALUE` |

## 示例

**四舍五入（平局向正无穷）**

<!-- doctest java/lang/Math/MathFloatStepsDemo.java#round-basic -->
```java
System.out.println("Math.round(2.5)   -> " + Math.round(2.5));
// => Math.round(2.5)   -> 3
System.out.println("Math.round(-2.5)  -> " + Math.round(-2.5));
// => Math.round(-2.5)  -> -2
System.out.println("Math.round(2.4)   -> " + Math.round(2.4));
// => Math.round(2.4)   -> 2
System.out.println("Math.round(-2.6)  -> " + Math.round(-2.6));
// => Math.round(-2.6)  -> -3
System.out.println("Math.round(7.0)   -> " + Math.round(7.0));
// => Math.round(7.0)   -> 7
System.out.println("Math.round(2.5f)  -> " + Math.round(2.5f));
// => Math.round(2.5f)  -> 3
System.out.println("Math.round(-2.5f) -> " + Math.round(-2.5f));
// => Math.round(-2.5f) -> -2
System.out.println("Math.round(3.5f)  -> " + Math.round(3.5f));
// => Math.round(3.5f)  -> 4
```
<!-- /doctest -->

注意 `round(-2.5)` 得到 `-2` 而不是 `-3`：`.5` 一律向正无穷方向取整。

**NaN、无穷与溢出边界**

<!-- doctest java/lang/Math/MathFloatStepsDemo.java#round-special -->
```java
System.out.println("Math.round(Double.NaN)       -> " + Math.round(Double.NaN));
// => Math.round(Double.NaN)       -> 0
System.out.println("Math.round(Double.POSITIVE_INFINITY) -> " + Math.round(Double.POSITIVE_INFINITY));
// => Math.round(Double.POSITIVE_INFINITY) -> 9223372036854775807
System.out.println("Math.round(Double.NEGATIVE_INFINITY) -> " + Math.round(Double.NEGATIVE_INFINITY));
// => Math.round(Double.NEGATIVE_INFINITY) -> -9223372036854775808
System.out.println("Math.round(Float.NaN)        -> " + Math.round(Float.NaN));
// => Math.round(Float.NaN)        -> 0
System.out.println("Math.round(Float.POSITIVE_INFINITY)  -> " + Math.round(Float.POSITIVE_INFINITY));
// => Math.round(Float.POSITIVE_INFINITY)  -> 2147483647
System.out.println("Math.round(Float.NEGATIVE_INFINITY)  -> " + Math.round(Float.NEGATIVE_INFINITY));
// => Math.round(Float.NEGATIVE_INFINITY)  -> -2147483648
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#round-double, java.lang.Math#round-float}}

## 参见

- {{Jref java.lang.Math#rint}} —— 返回 `double`，平局取偶数
- {{Jref java.lang.Math#ceil}} —— 向上取整，返回 `double`
- {{Jref java.lang.Math#floor}} —— 向下取整，返回 `double`
- [`Math`](../index.md) —— 这个类型的全部成员
