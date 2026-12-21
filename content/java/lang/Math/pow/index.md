---
title: pow()
compat: java.lang.Math#pow
---

# pow()

```java
public static double pow(double value, double exponent)
```

## 描述

`Math` 的 **`pow`** 返回第一个参数的第二次幂，即 `value` 的 `exponent` 次方（a^b）。

两个参数都是 `double`，返回值也是 `double`。`pow` 的边界情况很多，尤其是负数底数与 `NaN`、无穷、零的组合，下表列出了完整的规则。另一个容易忽略的点：两个参数都是整数且结果能精确表示为 `double` 时，结果与数学上的精确幂完全相等。

下表中的“整数”指有限且为 `ceil` 方法不动点的值（等价地，是 `floor` 方法的不动点）；一个值是单参数方法的不动点，当且仅当把该方法作用于它所得的结果等于它本身。`-0.0` 与无穷作为底数时的符号规则同样遵循 IEEE 754，细节与返回值表一致。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>底数 a。</dd>
<dt><code>exponent</code></dt>
<dd>指数 b。</dd>
</dl>

## 返回值

返回 `value` 的 `exponent` 次幂 a^b，类型为 `double`。计算结果必须在精确结果的 1 ulp 以内，并且半单调。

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
| `value` 为负零且 `exponent` 大于 0 但不是有限奇数整数，或 `value` 为负无穷且 `exponent` 小于 0 但不是有限奇数整数 | `+0.0` |
| `value` 为负零且 `exponent` 是正有限奇数整数，或 `value` 为负无穷且 `exponent` 是负有限奇数整数 | `-0.0` |
| `value` 为负零且 `exponent` 小于 0 但不是有限奇数整数，或 `value` 为负无穷且 `exponent` 大于 0 但不是有限奇数整数 | `+Infinity` |
| `value` 为负零且 `exponent` 是负有限奇数整数，或 `value` 为负无穷且 `exponent` 是正有限奇数整数 | `-Infinity` |
| 负数底数 `value` 有限且小于 0，指数为有限偶数整数 | 等于 `Math.pow(-value, exponent)`，即绝对值的该次幂 |
| 负数底数 `value` 有限且小于 0，指数为有限奇数整数 | 等于负的 `Math.pow(-value, exponent)` |
| 负数底数 `value` 有限且小于 0，指数为有限非整数 | `NaN` |

## 示例

**基本用法**

<!-- doctest java/lang/Math/MathLogTrigDemo.java#pow-basic -->
```java
System.out.println("Math.pow(2.0, 10.0)  -> " + Math.pow(2.0, 10.0));
// => Math.pow(2.0, 10.0)  -> 1024.0
System.out.println("Math.pow(9.0, 0.5)   -> " + Math.pow(9.0, 0.5));
// => Math.pow(9.0, 0.5)   -> 3.0
System.out.println("Math.pow(2.0, -2.0)  -> " + Math.pow(2.0, -2.0));
// => Math.pow(2.0, -2.0)  -> 0.25
System.out.println("Math.pow(10.0, 3.0)  -> " + Math.pow(10.0, 3.0));
// => Math.pow(10.0, 3.0)  -> 1000.0
```
<!-- /doctest -->

**特殊值与边界**

<!-- doctest java/lang/Math/MathLogTrigDemo.java#pow-special -->
```java
System.out.println("Math.pow(2.0, 0.0) -> " + Math.pow(2.0, 0.0));
// => Math.pow(2.0, 0.0) -> 1.0
System.out.println("Math.pow(0.0, 0.0) -> " + Math.pow(0.0, 0.0));
// => Math.pow(0.0, 0.0) -> 1.0
System.out.println("Math.pow(-2.0, 3.0) -> " + Math.pow(-2.0, 3.0));
// => Math.pow(-2.0, 3.0) -> -8.0
System.out.println("Math.pow(-2.0, 0.5) -> " + Math.pow(-2.0, 0.5));
// => Math.pow(-2.0, 0.5) -> NaN
System.out.println("Math.pow(1.0, Double.POSITIVE_INFINITY) -> " + Math.pow(1.0, Double.POSITIVE_INFINITY));
// => Math.pow(1.0, Double.POSITIVE_INFINITY) -> NaN
System.out.println("Math.pow(2.0, Double.POSITIVE_INFINITY) -> " + Math.pow(2.0, Double.POSITIVE_INFINITY));
// => Math.pow(2.0, Double.POSITIVE_INFINITY) -> Infinity
System.out.println("Math.pow(0.5, Double.POSITIVE_INFINITY) -> " + Math.pow(0.5, Double.POSITIVE_INFINITY));
// => Math.pow(0.5, Double.POSITIVE_INFINITY) -> 0.0
```
<!-- /doctest -->

负数底数配整数指数得到实数（`pow(-2.0, 3.0)` 是 `-8.0`），配非整数指数得到 `NaN`（`pow(-2.0, 0.5)`）。

## 版本兼容性

{{Compat java.lang.Math#pow}}

## 参见

- {{Jref java.lang.Math#sqrt}} —— 平方根，等价于指数 `0.5` 的特例
- {{Jref java.lang.Math#exp}} —— e 的幂
- {{Jref java.lang.Math#log}} —— 幂运算的对数形式
- {{Jref java.lang.Math#scalb}} —— 以 2 为底的快速缩放
- [`Math`](../index.md) —— 这个类型的全部成员
