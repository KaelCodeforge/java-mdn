---
title: ulp()
compat: java.lang.Math#ulp
---

# ulp()

```java
public static double ulp(double value)
public static float ulp(float value)
```

## 描述

`Math.ulp` 返回参数的 ulp 大小。ulp（unit in the last place，末位单位）是浮点值与该浮点值在数量级上相邻的下一个更大浮点值之间的正距离。

两个重载分别用于 `double` 和 `float`。对非 `NaN` 的 `x`，有 `ulp(-x) == ulp(x)`；也就是说 ulp 只看数值的绝对值大小，与符号无关。ulp 常用来表示浮点运算的固有误差量级，或用 `a - b <= k * Math.ulp(a)` 这类写法做近似比较。

特殊情况（`double` 与 `float` 两个重载规则相同，只是零值和最大值的常量不同）：

| 输入 | 结果 |
|---|---|
| `NaN` | `NaN` |
| 正无穷或负无穷 | 正无穷 |
| 正零或负零 | `Double.MIN_VALUE`（`double` 重载）/ `Float.MIN_VALUE`（`float` 重载） |
| `Double.MAX_VALUE` | 2<sup>971</sup> |
| `Float.MAX_VALUE` | 2<sup>104</sup> |

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要求 ulp 的浮点值。<code>ulp(double)</code> 的参数是 <code>double</code>，<code>ulp(float)</code> 的参数是 <code>float</code>。</dd>
</dl>

## 返回值

参数的 ulp 大小：`ulp(double)` 返回 `double`，`ulp(float)` 返回 `float`。结果总是正数（`NaN` 除外），且与参数符号无关；零值对应的结果是相应类型的最小正值，无穷大对应正无穷。

## 示例

**double 重载**

<!-- doctest java/lang/Math/MathJob017.java#ulp-double-basic -->
```java
System.out.println("ulp(1.0)  = " + Math.ulp(1.0));
// => ulp(1.0)  = 2.220446049250313E-16
System.out.println("ulp(-1.0) == ulp(1.0): " + (Math.ulp(-1.0) == Math.ulp(1.0)));
// => ulp(-1.0) == ulp(1.0): true
System.out.println("ulp(2.0) == 2 * ulp(1.0): " + (Math.ulp(2.0) == 2 * Math.ulp(1.0)));
// => ulp(2.0) == 2 * ulp(1.0): true
System.out.println("nextUp(1.0) - 1.0 == ulp(1.0): " + (Math.nextUp(1.0) - 1.0 == Math.ulp(1.0)));
// => nextUp(1.0) - 1.0 == ulp(1.0): true
System.out.println("ulp(1024.0) = " + Math.ulp(1024.0));
// => ulp(1024.0) = 2.2737367544323206E-13
```
<!-- /doctest -->

**double 的特殊情况**

<!-- doctest java/lang/Math/MathJob017.java#ulp-double-special -->
```java
System.out.println("ulp(NaN)  = " + Math.ulp(Double.NaN));
// => ulp(NaN)  = NaN
System.out.println("ulp(+Inf) = " + Math.ulp(Double.POSITIVE_INFINITY));
// => ulp(+Inf) = Infinity
System.out.println("ulp(-Inf) = " + Math.ulp(Double.NEGATIVE_INFINITY));
// => ulp(-Inf) = Infinity
System.out.println("ulp(0.0)  = " + Math.ulp(0.0));
// => ulp(0.0)  = 4.9E-324
System.out.println("ulp(-0.0) = " + Math.ulp(-0.0));
// => ulp(-0.0) = 4.9E-324
System.out.println("ulp(MAX_VALUE) == 2^971: " + (Math.ulp(Double.MAX_VALUE) == Math.pow(2.0, 971)));
// => ulp(MAX_VALUE) == 2^971: true
```
<!-- /doctest -->

**float 重载**

<!-- doctest java/lang/Math/MathJob017.java#ulp-float-basic -->
```java
System.out.println("ulp(1.0f)  = " + Math.ulp(1.0f));
// => ulp(1.0f)  = 1.1920929E-7
System.out.println("ulp(-1.0f) == ulp(1.0f): " + (Math.ulp(-1.0f) == Math.ulp(1.0f)));
// => ulp(-1.0f) == ulp(1.0f): true
System.out.println("ulp(2.0f) == 2 * ulp(1.0f): " + (Math.ulp(2.0f) == 2 * Math.ulp(1.0f)));
// => ulp(2.0f) == 2 * ulp(1.0f): true
System.out.println("nextUp(1.0f) - 1.0f == ulp(1.0f): " + (Math.nextUp(1.0f) - 1.0f == Math.ulp(1.0f)));
// => nextUp(1.0f) - 1.0f == ulp(1.0f): true
```
<!-- /doctest -->

**float 的特殊情况**

<!-- doctest java/lang/Math/MathJob017.java#ulp-float-special -->
```java
System.out.println("ulp(NaN)  = " + Math.ulp(Float.NaN));
// => ulp(NaN)  = NaN
System.out.println("ulp(+Inf) = " + Math.ulp(Float.POSITIVE_INFINITY));
// => ulp(+Inf) = Infinity
System.out.println("ulp(-Inf) = " + Math.ulp(Float.NEGATIVE_INFINITY));
// => ulp(-Inf) = Infinity
System.out.println("ulp(0.0f) = " + Math.ulp(0.0f));
// => ulp(0.0f) = 1.4E-45
System.out.println("ulp(-0.0f) = " + Math.ulp(-0.0f));
// => ulp(-0.0f) = 1.4E-45
System.out.println("ulp(Float.MAX_VALUE) == 2^104: " + (Math.ulp(Float.MAX_VALUE) == (float) Math.pow(2.0, 104)));
// => ulp(Float.MAX_VALUE) == 2^104: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#ulp-double, java.lang.Math#ulp-float}}

## 参见

- {{Jref java.lang.Math#nextUp}} —— 沿正方向的下一个相邻浮点值，相邻两数之差就是 ulp
- {{Jref java.lang.Math#nextAfter}} —— 朝指定方向的下一个相邻浮点值
- {{Jref java.lang.Math#getExponent}} —— 取浮点数的指数部分
- [`Math`](../index.md) —— 这个类型的全部成员
