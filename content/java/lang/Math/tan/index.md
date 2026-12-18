---
title: tan()
compat: java.lang.Math#tan
---

# tan()

```java
public static double tan(double value)
```

## 描述

`Math` 的 **`tan`** 返回角度的三角函数正切值，参数以弧度为单位。

角度值要先换成弧度（见 {{Jref java.lang.Math#toRadians}}）。计算结果在精确结果的 1 ulp 以内，并且半单调；在 π/2 的奇数倍附近，正切的理论值趋向无穷，`tan` 的有限精度输入会得到很大的有限值或负值，这是浮点输入近似导致的正常现象。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>以弧度表示的角度值。</dd>
</dl>

## 返回值

返回该角度的正切值，类型为 `double`。特殊情况：

| `value` | 结果 |
|---|---|
| `NaN` 或正负无穷 | `NaN` |
| `+0.0` 或 `-0.0` | 与参数同号的零（`-0.0` 返回 `-0.0`） |
| 其余有限值 | 该角度的正切近似值，如 `tan(Math.PI / 4)` 接近 `1.0` |

## 示例

**基本用法**

<!-- doctest java/lang/Math/MathLogTrigDemo.java#tan-basic -->
```java
System.out.println("Math.tan(0.0)      -> " + Math.tan(0.0));
// => Math.tan(0.0)      -> 0.0
System.out.println("Math.tan(Math.PI / 4) -> " + Math.tan(Math.PI / 4));
// => Math.tan(Math.PI / 4) -> 0.9999999999999999
System.out.println("Math.tan(-0.0) -> " + Math.tan(-0.0));
// => Math.tan(-0.0) -> -0.0
```
<!-- /doctest -->

`Math.tan(Math.PI / 4)` 打印为 `0.9999999999999999`，因为 `Math.PI / 4` 只是 π/4 的近似值。

**特殊值**

<!-- doctest java/lang/Math/MathLogTrigDemo.java#tan-special -->
```java
System.out.println("Math.tan(Double.NaN) -> " + Math.tan(Double.NaN));
// => Math.tan(Double.NaN) -> NaN
System.out.println("Math.tan(Double.POSITIVE_INFINITY) -> " + Math.tan(Double.POSITIVE_INFINITY));
// => Math.tan(Double.POSITIVE_INFINITY) -> NaN
System.out.println("Math.tan(Double.NEGATIVE_INFINITY) -> " + Math.tan(Double.NEGATIVE_INFINITY));
// => Math.tan(Double.NEGATIVE_INFINITY) -> NaN
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#tan}}

## 参见

- {{Jref java.lang.Math#sin}} —— 正弦
- {{Jref java.lang.Math#cos}} —— 余弦
- {{Jref java.lang.Math#tanh}} —— 双曲正切
- {{Jref java.lang.Math#atan}} —— 反正切
- [`Math`](../index.md) —— 这个类型的全部成员
