---
title: cosh()
compat: java.lang.StrictMath#cosh
---

# cosh()

```java
public static double cosh(double value)
```

## 描述

`StrictMath.cosh` 返回一个 `double` 值的双曲余弦值，定义为 `(eˣ + e⁻ˣ) / 2`。

双曲余弦是偶函数，所以 `cosh(-x)` 与 `cosh(x)` 相等；它的最小值是 `1.0`，在 `x = 0` 时取得。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要求双曲余弦的值。</dd>
</dl>

## 返回值

返回 `double`，`value` 的双曲余弦。特殊情况：

| `value` | 结果 |
|---|---|
| `NaN` | `NaN` |
| 正无穷或负无穷 | 正无穷 |
| 零 | `1.0` |

## 示例

**基本用法与特殊值**

<!-- doctest java/lang/StrictMath/StrictMathJob019.java#cosh-basic -->
```java
System.out.println("cosh(0.0)  -> " + StrictMath.cosh(0.0));
// => cosh(0.0)  -> 1.0
System.out.println("cosh(1.0)  -> " + StrictMath.cosh(1.0));
// => cosh(1.0)  -> 1.543080634815244
System.out.println("cosh(-1.0) -> " + StrictMath.cosh(-1.0));
// => cosh(-1.0) -> 1.543080634815244
System.out.println("cosh(Double.POSITIVE_INFINITY) -> " + StrictMath.cosh(Double.POSITIVE_INFINITY));
// => cosh(Double.POSITIVE_INFINITY) -> Infinity
System.out.println("cosh(Double.NaN) -> " + StrictMath.cosh(Double.NaN));
// => cosh(Double.NaN) -> NaN
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StrictMath#cosh}}

## 参见

- {{Jref java.lang.StrictMath#sinh}} —— 双曲正弦
- {{Jref java.lang.StrictMath#tanh}} —— 双曲正切
- {{Jref java.lang.StrictMath#exp}} —— 指数函数
- [`StrictMath`](../index.md) —— 这个类型的全部成员
