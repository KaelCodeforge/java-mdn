---
title: sinh()
compat: java.lang.StrictMath#sinh
---

# sinh()

```java
public static double sinh(double value)
```

## 描述

`StrictMath` 的 **`sinh(double)`** 返回一个 `double` 值的双曲正弦，定义为 (e^x - e^-x) / 2，其中 e 是自然对数的底。

和三角函数以弧度为单位不同，双曲函数的参数和返回值都是普通的实数；它是奇函数，`sinh(-x) == -sinh(x)`。`StrictMath` 按 `fdlibm` 算法计算，结果跨平台逐位一致。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要求双曲正弦的数 <code>x</code>。</dd>
</dl>

## 返回值

返回 `value` 的双曲正弦 (e^x - e^-x) / 2，类型为 `double`。特殊情况：

| `value` | 结果 |
|---|---|
| `NaN` | `NaN` |
| 无穷 | 与参数同符号的无穷 |
| 零（`+0.0` 或 `-0.0`） | 与参数同符号的零 |

## 示例

**基本用法**

<!-- doctest java/lang/StrictMath/StrictMathLogTrigDemo.java#sinh-basic -->
```java
System.out.println("StrictMath.sinh(0.0)  -> " + StrictMath.sinh(0.0));
// => StrictMath.sinh(0.0)  -> 0.0
System.out.println("StrictMath.sinh(1.0)  -> " + StrictMath.sinh(1.0));
// => StrictMath.sinh(1.0)  -> 1.1752011936438014
System.out.println("StrictMath.sinh(-1.0) -> " + StrictMath.sinh(-1.0));
// => StrictMath.sinh(-1.0) -> -1.1752011936438014
System.out.println("StrictMath.sinh(-0.0) -> " + StrictMath.sinh(-0.0));
// => StrictMath.sinh(-0.0) -> -0.0
```
<!-- /doctest -->

**特殊值**

<!-- doctest java/lang/StrictMath/StrictMathLogTrigDemo.java#sinh-special -->
```java
System.out.println("StrictMath.sinh(Double.NaN) -> " + StrictMath.sinh(Double.NaN));
// => StrictMath.sinh(Double.NaN) -> NaN
System.out.println("StrictMath.sinh(Double.POSITIVE_INFINITY) -> " + StrictMath.sinh(Double.POSITIVE_INFINITY));
// => StrictMath.sinh(Double.POSITIVE_INFINITY) -> Infinity
System.out.println("StrictMath.sinh(Double.NEGATIVE_INFINITY) -> " + StrictMath.sinh(Double.NEGATIVE_INFINITY));
// => StrictMath.sinh(Double.NEGATIVE_INFINITY) -> -Infinity
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StrictMath#sinh}}

## 参见

- {{Jref java.lang.StrictMath#cosh}} —— 双曲余弦
- {{Jref java.lang.StrictMath#tanh}} —— 双曲正切
- {{Jref java.lang.StrictMath#exp}} —— 自然指数 e^x
- [`StrictMath`](../index.md) —— 这个类型的全部成员
