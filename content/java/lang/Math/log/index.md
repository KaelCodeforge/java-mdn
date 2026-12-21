---
title: log()
compat: java.lang.Math#log
---

# log()

```java
public static double log(double value)
```

## 描述

`Math` 的 **`log`** 返回 `double` 值的自然对数（以 e 为底），即 ln(value)。

它只对正数给出实数结果；输入为零、负数或 `NaN` 时按特殊值规则返回负无穷或 `NaN`，不会抛异常。要算其他底的对数，可以用换底公式 `log(x) / log(base)`，但以 10 为底时直接用 {{Jref java.lang.Math#log10}} 更准。

计算结果必须在精确结果的 1 ulp 以内，并且半单调。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要取自然对数的 <code>double</code> 值：正数得实数结果，小于等于 0 或 <code>NaN</code> 按下方特殊值规则返回。</dd>
</dl>

## 返回值

返回 `value` 的自然对数 ln(value)，类型是 `double`。特殊情况：

| `value` | 结果 |
|---|---|
| `NaN` 或小于 `0` | `NaN` |
| `Double.POSITIVE_INFINITY` | `Double.POSITIVE_INFINITY` |
| `+0.0` 或 `-0.0` | `Double.NEGATIVE_INFINITY` |
| `1.0` | `0.0`（精确值） |

## 示例

**基本用法**

<!-- doctest java/lang/Math/MathLogTrigDemo.java#log-basic -->
```java
System.out.println("Math.log(1.0) -> " + Math.log(1.0));
// => Math.log(1.0) -> 0.0
System.out.println("Math.log(Math.E) -> " + Math.log(Math.E));
// => Math.log(Math.E) -> 1.0
System.out.println("Math.log(10.0) -> " + Math.log(10.0));
// => Math.log(10.0) -> 2.302585092994046
```
<!-- /doctest -->

**特殊值**

<!-- doctest java/lang/Math/MathLogTrigDemo.java#log-special -->
```java
System.out.println("Math.log(0.0) -> " + Math.log(0.0));
// => Math.log(0.0) -> -Infinity
System.out.println("Math.log(-0.0) -> " + Math.log(-0.0));
// => Math.log(-0.0) -> -Infinity
System.out.println("Math.log(-1.0) -> " + Math.log(-1.0));
// => Math.log(-1.0) -> NaN
System.out.println("Math.log(Double.NaN) -> " + Math.log(Double.NaN));
// => Math.log(Double.NaN) -> NaN
System.out.println("Math.log(Double.POSITIVE_INFINITY) -> " + Math.log(Double.POSITIVE_INFINITY));
// => Math.log(Double.POSITIVE_INFINITY) -> Infinity
```
<!-- /doctest -->

零无论正负都得到负无穷，负数返回 `NaN`。

## 版本兼容性

{{Compat java.lang.Math#log}}

## 参见

- {{Jref java.lang.Math#log10}} —— 以 10 为底的对数
- {{Jref java.lang.Math#log1p}} —— 计算 ln(1 + x)，小 `x` 时更精确
- {{Jref java.lang.Math#exp}} —— 自然对数函数的逆运算
- {{Jref java.lang.Math#pow}} —— 一般幂运算
- [`Math`](../index.md) —— 这个类型的全部成员
