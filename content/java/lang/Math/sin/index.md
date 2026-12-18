---
title: sin()
compat: java.lang.Math#sin
---

# sin()

```java
public static double sin(double value)
```

## 描述

`Math` 的 **`sin`** 返回角度的三角函数正弦值，参数以弧度为单位。

计算用的是弧度而不是角度：如果是角度值，先用 {{Jref java.lang.Math#toRadians}} 转换，或者直接用 `Math.toRadians(deg)` 传进来。计算结果在精确结果的 1 ulp 以内，并且半单调。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>以弧度表示的角度值。</dd>
</dl>

## 返回值

返回该角度的正弦值，类型为 `double`。特殊情况：

| `value` | 结果 |
|---|---|
| `NaN` 或正负无穷 | `NaN` |
| `+0.0` 或 `-0.0` | 与参数同号的零（`-0.0` 返回 `-0.0`） |
| `Math.PI / 2` 等特殊角度 | 按浮点近似的精确结果，如 `sin(Math.PI / 2)` 为 `1.0` |

## 示例

**常见角度的正弦值**

<!-- doctest java/lang/Math/MathLogTrigDemo.java#sin-basic -->
```java
System.out.println("Math.sin(0.0)      -> " + Math.sin(0.0));
// => Math.sin(0.0)      -> 0.0
System.out.println("Math.sin(Math.PI / 2) -> " + Math.sin(Math.PI / 2));
// => Math.sin(Math.PI / 2) -> 1.0
System.out.println("Math.sin(Math.PI / 6) -> " + Math.sin(Math.PI / 6));
// => Math.sin(Math.PI / 6) -> 0.49999999999999994
```
<!-- /doctest -->

`Math.sin(Math.PI / 6)` 打印为 `0.49999999999999994` 而不是 `0.5`：`Math.PI / 6` 本身只是 π/6 的近似值，正弦结果也随之是近似值。

**特殊值**

<!-- doctest java/lang/Math/MathLogTrigDemo.java#sin-special -->
```java
System.out.println("Math.sin(-0.0) -> " + Math.sin(-0.0));
// => Math.sin(-0.0) -> -0.0
System.out.println("Math.sin(Double.NaN) -> " + Math.sin(Double.NaN));
// => Math.sin(Double.NaN) -> NaN
System.out.println("Math.sin(Double.POSITIVE_INFINITY) -> " + Math.sin(Double.POSITIVE_INFINITY));
// => Math.sin(Double.POSITIVE_INFINITY) -> NaN
```
<!-- /doctest -->

无穷输入返回 `NaN`；`-0.0` 输入保留负号。

## 版本兼容性

{{Compat java.lang.Math#sin}}

## 参见

- {{Jref java.lang.Math#cos}} —— 余弦
- {{Jref java.lang.Math#tan}} —— 正切
- {{Jref java.lang.Math#sinh}} —— 双曲正弦
- {{Jref java.lang.Math#toRadians}} —— 角度转弧度
- [`Math`](../index.md) —— 这个类型的全部成员
