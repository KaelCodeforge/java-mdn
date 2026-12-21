---
title: tan()
compat: java.lang.StrictMath#tan
---

# tan()

```java
public static double tan(double value)
```

## 描述

`StrictMath` 的 **`tan(double)`** 返回一个角的正切值，角度以弧度为单位。

它按 `fdlibm` 算法计算，结果跨平台逐位一致。正切在 π/2 的奇数倍附近没有定义，浮点数无法精确表示这些奇异点，所以实际传入任何能表示的 `double` 都不会返回无穷，而是得到一个很大的有限值或邻域内的值。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>以弧度表示的角度。</dd>
</dl>

## 返回值

返回参数的正切值，类型为 `double`。特殊情况：

| `value` | 结果 |
|---|---|
| `NaN` 或无穷 | `NaN` |
| `+0.0` | `+0.0` |
| `-0.0` | `-0.0`（与参数同符号的零） |

## 示例

**基本用法**

<!-- doctest java/lang/StrictMath/StrictMathLogTrigDemo.java#tan-basic -->
```java
System.out.println("StrictMath.tan(0.0)           -> " + StrictMath.tan(0.0));
// => StrictMath.tan(0.0)           -> 0.0
System.out.println("StrictMath.tan(StrictMath.PI / 4) -> " + StrictMath.tan(StrictMath.PI / 4));
// => StrictMath.tan(StrictMath.PI / 4) -> 0.9999999999999999
System.out.println("StrictMath.tan(-0.0)          -> " + StrictMath.tan(-0.0));
// => StrictMath.tan(-0.0)          -> -0.0
```
<!-- /doctest -->

**特殊值**

<!-- doctest java/lang/StrictMath/StrictMathLogTrigDemo.java#tan-special -->
```java
System.out.println("StrictMath.tan(Double.NaN) -> " + StrictMath.tan(Double.NaN));
// => StrictMath.tan(Double.NaN) -> NaN
System.out.println("StrictMath.tan(Double.POSITIVE_INFINITY) -> " + StrictMath.tan(Double.POSITIVE_INFINITY));
// => StrictMath.tan(Double.POSITIVE_INFINITY) -> NaN
System.out.println("StrictMath.tan(Double.NEGATIVE_INFINITY) -> " + StrictMath.tan(Double.NEGATIVE_INFINITY));
// => StrictMath.tan(Double.NEGATIVE_INFINITY) -> NaN
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StrictMath#tan}}

## 参见

- {{Jref java.lang.StrictMath#sin}} —— 正弦
- {{Jref java.lang.StrictMath#cos}} —— 余弦
- {{Jref java.lang.StrictMath#atan}} —— 反正切
- [`StrictMath`](../index.md) —— 这个类型的全部成员
