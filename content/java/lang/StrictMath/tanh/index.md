---
title: tanh()
compat: java.lang.StrictMath#tanh
---

# tanh()

```java
public static double tanh(double value)
```

## 描述

`StrictMath` 的 **`tanh(double)`** 返回一个 `double` 值的双曲正切，定义为 (e^x - e^-x) / (e^x + e^-x)，也就是 `sinh(x) / cosh(x)`。

精确的双曲正切绝对值永远小于 1，所以 `tanh` 的结果总落在 `(-1.0, 1.0)` 之间，正负无穷处分别趋近 `+1.0` 和 `-1.0`。`StrictMath` 按 `fdlibm` 算法计算，结果跨平台逐位一致。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要求双曲正切的数 <code>x</code>。</dd>
</dl>

## 返回值

返回 `value` 的双曲正切，类型为 `double`。特殊情况：

| `value` | 结果 |
|---|---|
| `NaN` | `NaN` |
| `+0.0` | `+0.0` |
| `-0.0` | `-0.0`（与参数同符号的零） |
| `Double.POSITIVE_INFINITY` | `1.0` |
| `Double.NEGATIVE_INFINITY` | `-1.0` |

## 示例

**基本用法**

<!-- doctest java/lang/StrictMath/StrictMathLogTrigDemo.java#tanh-basic -->
```java
System.out.println("StrictMath.tanh(0.0)  -> " + StrictMath.tanh(0.0));
// => StrictMath.tanh(0.0)  -> 0.0
System.out.println("StrictMath.tanh(1.0)  -> " + StrictMath.tanh(1.0));
// => StrictMath.tanh(1.0)  -> 0.7615941559557649
System.out.println("StrictMath.tanh(-1.0) -> " + StrictMath.tanh(-1.0));
// => StrictMath.tanh(-1.0) -> -0.7615941559557649
System.out.println("StrictMath.tanh(-0.0) -> " + StrictMath.tanh(-0.0));
// => StrictMath.tanh(-0.0) -> -0.0
```
<!-- /doctest -->

**特殊值**

<!-- doctest java/lang/StrictMath/StrictMathLogTrigDemo.java#tanh-special -->
```java
System.out.println("StrictMath.tanh(Double.NaN) -> " + StrictMath.tanh(Double.NaN));
// => StrictMath.tanh(Double.NaN) -> NaN
System.out.println("StrictMath.tanh(Double.POSITIVE_INFINITY) -> " + StrictMath.tanh(Double.POSITIVE_INFINITY));
// => StrictMath.tanh(Double.POSITIVE_INFINITY) -> 1.0
System.out.println("StrictMath.tanh(Double.NEGATIVE_INFINITY) -> " + StrictMath.tanh(Double.NEGATIVE_INFINITY));
// => StrictMath.tanh(Double.NEGATIVE_INFINITY) -> -1.0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StrictMath#tanh}}

## 参见

- {{Jref java.lang.StrictMath#sinh}} —— 双曲正弦
- {{Jref java.lang.StrictMath#cosh}} —— 双曲余弦
- {{Jref java.lang.StrictMath#tan}} —— 三角正切
- [`StrictMath`](../index.md) —— 这个类型的全部成员
