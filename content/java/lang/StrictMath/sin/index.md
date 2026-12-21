---
title: sin()
compat: java.lang.StrictMath#sin
---

# sin()

```java
public static double sin(double value)
```

## 描述

`StrictMath` 的 **`sin(double)`** 返回一个角的正弦值，角度以弧度为单位。

它按 `fdlibm` 算法计算，结果跨平台逐位一致。常见的 `90°`、`30°` 这样的角度在 `Double` 里无法精确表示，所以非平凡角度的结果通常会有末位误差；只有 `sin(0.0)`、`sin(±π/2)` 这类特殊点才有精确值。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>以弧度表示的角度。</dd>
</dl>

## 返回值

返回参数的三角正弦值，类型为 `double`。特殊情况：

| `value` | 结果 |
|---|---|
| `NaN` 或无穷 | `NaN` |
| `+0.0` | `+0.0` |
| `-0.0` | `-0.0`（与参数同符号的零） |

## 示例

**基本用法**

<!-- doctest java/lang/StrictMath/StrictMathLogTrigDemo.java#sin-basic -->
```java
System.out.println("StrictMath.sin(0.0)           -> " + StrictMath.sin(0.0));
// => StrictMath.sin(0.0)           -> 0.0
System.out.println("StrictMath.sin(StrictMath.PI / 2) -> " + StrictMath.sin(StrictMath.PI / 2));
// => StrictMath.sin(StrictMath.PI / 2) -> 1.0
System.out.println("StrictMath.sin(StrictMath.PI / 6) -> " + StrictMath.sin(StrictMath.PI / 6));
// => StrictMath.sin(StrictMath.PI / 6) -> 0.49999999999999994
```
<!-- /doctest -->

**特殊值**

<!-- doctest java/lang/StrictMath/StrictMathLogTrigDemo.java#sin-special -->
```java
System.out.println("StrictMath.sin(-0.0) -> " + StrictMath.sin(-0.0));
// => StrictMath.sin(-0.0) -> -0.0
System.out.println("StrictMath.sin(Double.NaN) -> " + StrictMath.sin(Double.NaN));
// => StrictMath.sin(Double.NaN) -> NaN
System.out.println("StrictMath.sin(Double.POSITIVE_INFINITY) -> " + StrictMath.sin(Double.POSITIVE_INFINITY));
// => StrictMath.sin(Double.POSITIVE_INFINITY) -> NaN
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StrictMath#sin}}

## 参见

- {{Jref java.lang.StrictMath#cos}} —— 余弦
- {{Jref java.lang.StrictMath#tan}} —— 正切
- {{Jref java.lang.StrictMath#asin}} —— 反正弦
- [`StrictMath`](../index.md) —— 这个类型的全部成员
