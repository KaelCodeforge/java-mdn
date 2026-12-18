---
title: sinh()
compat: java.lang.Math#sinh
---

# sinh()

```java
public static double sinh(double value)
```

## 描述

`Math` 的 **`sinh`** 返回 `double` 值的双曲正弦，定义为 `(e^x - e^-x) / 2`，其中 `e` 是自然对数的底。

双曲正弦与三角函数 {{Jref java.lang.Math#sin}} 形式相似但语义不同：没有周期性，随 `x` 增大迅速发散到无穷。计算结果必须在精确结果的 2.5 ulp 以内。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要计算双曲正弦的 <code>double</code> 值 <code>x</code>。</dd>
</dl>

## 返回值

返回 `x` 的双曲正弦 `(e^x - e^-x) / 2`，类型为 `double`。特殊情况：

| `value` | 结果 |
|---|---|
| `NaN` | `NaN` |
| 正无穷 | 正无穷 |
| 负无穷 | 负无穷 |
| `+0.0` 或 `-0.0` | 与参数同号的零（`-0.0` 返回 `-0.0`） |

## 示例

**基本用法**

<!-- doctest java/lang/Math/MathLogTrigDemo.java#sinh-basic -->
```java
System.out.println("Math.sinh(0.0)  -> " + Math.sinh(0.0));
// => Math.sinh(0.0)  -> 0.0
System.out.println("Math.sinh(1.0)  -> " + Math.sinh(1.0));
// => Math.sinh(1.0)  -> 1.1752011936438014
System.out.println("Math.sinh(-0.0) -> " + Math.sinh(-0.0));
// => Math.sinh(-0.0) -> -0.0
```
<!-- /doctest -->

**特殊值**

<!-- doctest java/lang/Math/MathLogTrigDemo.java#sinh-special -->
```java
System.out.println("Math.sinh(Double.NaN) -> " + Math.sinh(Double.NaN));
// => Math.sinh(Double.NaN) -> NaN
System.out.println("Math.sinh(Double.POSITIVE_INFINITY) -> " + Math.sinh(Double.POSITIVE_INFINITY));
// => Math.sinh(Double.POSITIVE_INFINITY) -> Infinity
System.out.println("Math.sinh(Double.NEGATIVE_INFINITY) -> " + Math.sinh(Double.NEGATIVE_INFINITY));
// => Math.sinh(Double.NEGATIVE_INFINITY) -> -Infinity
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#sinh}}

## 参见

- {{Jref java.lang.Math#cosh}} —— 双曲余弦
- {{Jref java.lang.Math#tanh}} —— 双曲正切
- {{Jref java.lang.Math#sin}} —— 三角函数正弦
- {{Jref java.lang.Math#exp}} —— e 的幂，`sinh` 的定义依赖它
- [`Math`](../index.md) —— 这个类型的全部成员
