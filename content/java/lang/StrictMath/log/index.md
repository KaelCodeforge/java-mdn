---
title: log()
compat: java.lang.StrictMath#log
---

# log()

```java
public static double log(double value)
```

## 描述

`StrictMath.log` 返回 `double` 值的自然对数（以 *e* 为底），即 ln(value)。

它只对正数给出实数结果；零、负数或 `NaN` 按特殊值规则返回负无穷或 `NaN`，不会抛异常。要算其他底的对数可以用换底公式，以 10 为底时直接用 {{Jref java.lang.StrictMath#log10}} 更准确。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要取自然对数的 <code>double</code> 值：正数得实数结果，小于等于零或 <code>NaN</code> 按特殊值规则返回。</dd>
</dl>

## 返回值

返回 `double`，`value` 的自然对数。特殊情况：

| `value` | 结果 |
|---|---|
| `NaN` 或小于零 | `NaN` |
| 正无穷 | 正无穷 |
| 正零或负零 | 负无穷 |
| `1.0` | `0.0` |

## 示例

**基本用法与特殊值**

<!-- doctest java/lang/StrictMath/StrictMathJob019.java#log-basic -->
```java
System.out.println("log(1.0)  -> " + StrictMath.log(1.0));
// => log(1.0)  -> 0.0
System.out.println("log(StrictMath.E) -> " + StrictMath.log(StrictMath.E));
// => log(StrictMath.E) -> 1.0
System.out.println("log(0.0)  -> " + StrictMath.log(0.0));
// => log(0.0)  -> -Infinity
System.out.println("log(-1.0) -> " + StrictMath.log(-1.0));
// => log(-1.0) -> NaN
System.out.println("log(Double.POSITIVE_INFINITY) -> " + StrictMath.log(Double.POSITIVE_INFINITY));
// => log(Double.POSITIVE_INFINITY) -> Infinity
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StrictMath#log}}

## 参见

- {{Jref java.lang.StrictMath#log10}} —— 以 10 为底的对数
- {{Jref java.lang.StrictMath#log1p}} —— 计算 ln(1 + x)，小 `x` 时更精确
- {{Jref java.lang.StrictMath#exp}} —— 自然对数的逆运算
- {{Jref java.lang.StrictMath#pow}} —— 一般幂运算
- [`StrictMath`](../index.md) —— 这个类型的全部成员
