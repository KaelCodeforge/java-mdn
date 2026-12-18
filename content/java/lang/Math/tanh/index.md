---
title: tanh()
compat: java.lang.Math#tanh
---

# tanh()

```java
public static double tanh(double value)
```

## 描述

`Math.tanh(double)` 返回参数的双曲正切值。

双曲正切定义为

  (e<sup>x</sup> - e<sup>-x</sup>) / (e<sup>x</sup> + e<sup>-x</sup>)

也就是 `sinh(x) / cosh(x)`。精确结果的绝对值恒小于 1。

特殊情况：

| 输入 | 结果 |
|---|---|
| `NaN` | `NaN` |
| `0.0` 或 `-0.0` | 与输入同符号的零（`-0.0` 进来还是 `-0.0`） |
| 正无穷 | `+1.0` |
| 负无穷 | `-1.0` |

计算结果的误差必须在精确结果 2.5 ulp 以内；任何有限输入的结果绝对值都不超过 1。当精确结果与极限值 ±1 的距离小于半个 ulp 时，必须返回带正确符号的 ±`1.0`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要求双曲正切的数值 <code>x</code>。</dd>
</dl>

## 返回值

`x` 的双曲正切，类型 `double`，绝对值不超过 `1.0`。输入为零时返回同符号的零，输入 `NaN` 返回 `NaN`，输入正负无穷分别返回 `1.0`、`-1.0`。

## 示例

**基本计算**

<!-- doctest java/lang/Math/MathJob017.java#tanh-basic -->
```java
System.out.println("tanh(0.0)  = " + Math.tanh(0.0));
// => tanh(0.0)  = 0.0
System.out.println("tanh(-0.0) = " + Math.tanh(-0.0));
// => tanh(-0.0) = -0.0
System.out.println("tanh(1.0) 约 " + (Math.round(Math.tanh(1.0) * 10000) / 10000.0));
// => tanh(1.0) 约 0.7616
System.out.println("tanh(-1.0) == -tanh(1.0): " + (Math.tanh(-1.0) == -Math.tanh(1.0)));
// => tanh(-1.0) == -tanh(1.0): true
System.out.println("tanh(20.0) 饱和到 1.0: " + Math.tanh(20.0));
// => tanh(20.0) 饱和到 1.0: 1.0
System.out.println("|tanh(x)| <= 1: " + (Math.abs(Math.tanh(1.0)) <= 1.0));
// => |tanh(x)| <= 1: true
```
<!-- /doctest -->

**特殊情况**

<!-- doctest java/lang/Math/MathJob017.java#tanh-special -->
```java
System.out.println("tanh(NaN)  = " + Math.tanh(Double.NaN));
// => tanh(NaN)  = NaN
System.out.println("tanh(+Inf) = " + Math.tanh(Double.POSITIVE_INFINITY));
// => tanh(+Inf) = 1.0
System.out.println("tanh(-Inf) = " + Math.tanh(Double.NEGATIVE_INFINITY));
// => tanh(-Inf) = -1.0
System.out.println("tanh(-0.0) 保留负号: " + (Double.doubleToRawLongBits(Math.tanh(-0.0)) < 0));
// => tanh(-0.0) 保留负号: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#tanh}}

## 参见

- {{Jref java.lang.Math#sinh}} —— 双曲正弦，`tanh(x) = sinh(x) / cosh(x)` 的分子
- {{Jref java.lang.Math#cosh}} —— 双曲余弦，分母
- {{Jref java.lang.Math#exp}} —— 指数函数，双曲函数的定义就是它拼出来的
- [`Math`](../index.md) —— 这个类型的全部成员
