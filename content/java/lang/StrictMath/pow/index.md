---
title: pow()
compat: java.lang.StrictMath#pow
---

# pow()

```java
public static double pow(double value, double exponent)
```

## 描述

`StrictMath` 的 **`pow`** 返回第一个参数的第二个参数次幂，即 `value` 的 `exponent` 次方（a^b）。

两个参数都是 `double`，返回值也是 `double`。它按 `fdlibm` 算法计算，结果跨平台逐位一致。`pow` 的边界情况很多，尤其是负数底数与 `NaN`、无穷、零的组合，返回值一节列出了完整的规则。这里所说的“整数”指有限且为 `ceil` 方法不动点的值（等价于 `floor` 的不动点）。另一个容易忽略的点：两个参数都是整数且结果能精确表示为 `double` 时，结果与数学上的精确幂完全相等。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>底数 a。</dd>
<dt><code>exponent</code></dt>
<dd>指数 b。</dd>
</dl>

## 返回值

返回 `value` 的 `exponent` 次幂 a^b，类型为 `double`。特殊情况：

| 情况 | 结果 |
|---|---|
| `exponent` 为 `+0.0` 或 `-0.0` | 恒为 `1.0`（包括 `pow(0.0, 0.0)`） |
| `exponent` 为 `1.0` | 等于 `value` |
| `exponent` 为 `NaN` | `NaN` |
| `value` 为 `NaN` 且 `exponent` 非零 | `NaN` |
| `value` 的绝对值大于 1 且 `exponent` 为正无穷，或绝对值小于 1 且 `exponent` 为负无穷 | `+Infinity` |
| `value` 的绝对值大于 1 且 `exponent` 为负无穷，或绝对值小于 1 且 `exponent` 为正无穷 | `+0.0` |
| `value` 的绝对值为 1 且 `exponent` 为无穷 | `NaN` |
| `value` 为正零且 `exponent` 大于 0，或 `value` 为正无穷且 `exponent` 小于 0 | `+0.0` |
| `value` 为正零且 `exponent` 小于 0，或 `value` 为正无穷且 `exponent` 大于 0 | `+Infinity` |
| `value` 为负零，`exponent` 大于 0 但不是有限奇整数 | `+0.0` |
| `value` 为负零，`exponent` 是正有限奇整数 | `-0.0` |
| `value` 为负零，`exponent` 小于 0 但不是有限奇整数 | `+Infinity` |
| `value` 为负零，`exponent` 是负有限奇整数 | `-Infinity` |
| `value` 为负无穷，`exponent` 小于 0 但不是有限奇整数 | `+0.0` |
| `value` 为负无穷，`exponent` 是负有限奇整数 | `-0.0` |
| `value` 为负无穷，`exponent` 大于 0 但不是有限奇整数 | `+Infinity` |
| `value` 为负无穷，`exponent` 是正有限奇整数 | `-Infinity` |
| 负数底数 `value` 有限且小于 0，指数为有限偶数整数 | 等于 `pow(-value, exponent)`，即绝对值的该次幂 |
| 负数底数 `value` 有限且小于 0，指数为有限奇数整数 | 等于负的 `pow(-value, exponent)` |
| 负数底数 `value` 有限且小于 0，指数为有限非整数 | `NaN` |

## 示例

**基本用法**

<!-- doctest java/lang/StrictMath/StrictMathLogTrigDemo.java#pow-basic -->
```java
System.out.println("StrictMath.pow(2.0, 10.0) -> " + StrictMath.pow(2.0, 10.0));
// => StrictMath.pow(2.0, 10.0) -> 1024.0
System.out.println("StrictMath.pow(9.0, 0.5)  -> " + StrictMath.pow(9.0, 0.5));
// => StrictMath.pow(9.0, 0.5)  -> 3.0
System.out.println("StrictMath.pow(2.0, -2.0) -> " + StrictMath.pow(2.0, -2.0));
// => StrictMath.pow(2.0, -2.0) -> 0.25
System.out.println("StrictMath.pow(10.0, 3.0) -> " + StrictMath.pow(10.0, 3.0));
// => StrictMath.pow(10.0, 3.0) -> 1000.0
```
<!-- /doctest -->

**特殊值与边界**

<!-- doctest java/lang/StrictMath/StrictMathLogTrigDemo.java#pow-special -->
```java
System.out.println("StrictMath.pow(2.0, 0.0)  -> " + StrictMath.pow(2.0, 0.0));
// => StrictMath.pow(2.0, 0.0)  -> 1.0
System.out.println("StrictMath.pow(0.0, 0.0)  -> " + StrictMath.pow(0.0, 0.0));
// => StrictMath.pow(0.0, 0.0)  -> 1.0
System.out.println("StrictMath.pow(-2.0, 3.0) -> " + StrictMath.pow(-2.0, 3.0));
// => StrictMath.pow(-2.0, 3.0) -> -8.0
System.out.println("StrictMath.pow(-2.0, 2.0) -> " + StrictMath.pow(-2.0, 2.0));
// => StrictMath.pow(-2.0, 2.0) -> 4.0
System.out.println("StrictMath.pow(-2.0, 0.5) -> " + StrictMath.pow(-2.0, 0.5));
// => StrictMath.pow(-2.0, 0.5) -> NaN
System.out.println("StrictMath.pow(1.0, Double.POSITIVE_INFINITY) -> " + StrictMath.pow(1.0, Double.POSITIVE_INFINITY));
// => StrictMath.pow(1.0, Double.POSITIVE_INFINITY) -> NaN
System.out.println("StrictMath.pow(2.0, Double.POSITIVE_INFINITY) -> " + StrictMath.pow(2.0, Double.POSITIVE_INFINITY));
// => StrictMath.pow(2.0, Double.POSITIVE_INFINITY) -> Infinity
System.out.println("StrictMath.pow(0.5, Double.POSITIVE_INFINITY) -> " + StrictMath.pow(0.5, Double.POSITIVE_INFINITY));
// => StrictMath.pow(0.5, Double.POSITIVE_INFINITY) -> 0.0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StrictMath#pow}}

## 参见

- {{Jref java.lang.StrictMath#exp}} —— 以 e 为底的指数
- {{Jref java.lang.StrictMath#sqrt}} —— 平方根，等价于指数为 `0.5` 的幂（非负底数）
- {{Jref java.lang.StrictMath#log}} —— 对数，与 `pow` 互为逆运算
- [`StrictMath`](../index.md) —— 这个类型的全部成员
