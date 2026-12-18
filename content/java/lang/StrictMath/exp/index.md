---
title: exp()
compat: java.lang.StrictMath#exp
---

# exp()

```java
public static double exp(double value)
```

## 描述

`StrictMath.exp` 返回欧拉数 *e* 的 `double` 次幂。

它是 {{Jref java.lang.StrictMath#log}} 的逆运算：对正数 `x`，`exp(log(x))` 约等于 `x`。计算 eˣ − 1 且 `x` 接近 0 时，用 {{Jref java.lang.StrictMath#expm1}} 精度更好。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要作为 <i>e</i> 的指数的值。</dd>
</dl>

## 返回值

返回 `double`，即 e 的 `value` 次幂。特殊情况：

| `value` | 结果 |
|---|---|
| `NaN` | `NaN` |
| 正无穷 | 正无穷 |
| 负无穷 | 正零 `0.0` |

## 示例

**基本用法与特殊值**

<!-- doctest java/lang/StrictMath/StrictMathJob019.java#exp-basic -->
```java
System.out.println("exp(0.0)  -> " + StrictMath.exp(0.0));
// => exp(0.0)  -> 1.0
System.out.println("exp(1.0)  -> " + StrictMath.exp(1.0));
// => exp(1.0)  -> 2.7182818284590455
System.out.println("exp(Double.NEGATIVE_INFINITY) -> " + StrictMath.exp(Double.NEGATIVE_INFINITY));
// => exp(Double.NEGATIVE_INFINITY) -> 0.0
System.out.println("exp(Double.NaN) -> " + StrictMath.exp(Double.NaN));
// => exp(Double.NaN) -> NaN
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StrictMath#exp}}

## 参见

- {{Jref java.lang.StrictMath#log}} —— 自然对数
- {{Jref java.lang.StrictMath#expm1}} —— 计算 eˣ − 1，小参数更精确
- {{Jref java.lang.StrictMath#pow}} —— 一般幂运算
- [`StrictMath`](../index.md) —— 这个类型的全部成员
