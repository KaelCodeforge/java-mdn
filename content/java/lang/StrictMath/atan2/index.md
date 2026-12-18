---
title: atan2()
compat: java.lang.StrictMath#atan2
---

# atan2()

```java
public static double atan2(double value, double other)
```

## 描述

`StrictMath.atan2` 把直角坐标 `(x, y)` 转成极坐标 `(r, θ)`，返回相位角 `θ`，即 `y / x` 的反正切，但会结合两个参数的符号把结果落在 `-π` 到 `π` 之间。

第一个参数是纵坐标 `y`，第二个参数是横坐标 `x`，顺序不要写反。相比单参数的 {{Jref java.lang.StrictMath#atan}}，它能正确区分四个象限。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>纵坐标 <code>y</code>（ordinate）。</dd>
<dt><code>other</code></dt>
<dd>横坐标 <code>x</code>（abscissa）。</dd>
</dl>

## 返回值

返回 `double`，范围 `-π` 到 `π`，对应直角坐标点 `(x, y)` 的极角。特殊情况：

| 情况 | 结果 |
|---|---|
| 任一参数是 `NaN` | `NaN` |
| `y` 为正零，`x` 为正 | 正零 |
| `y` 为负零，`x` 为正 | 负零 |
| `y` 为零，`x` 为负 | `π` 或 `-π`（由 `y` 的零的符号决定） |
| `y` 非零，`x` 为零或无穷 | `±π/2`（由 `y` 的符号决定） |
| 两者同为正无穷 | `π/4` |
| `y` 正无穷、`x` 负无穷 | `3π/4` |
| 两者同为负无穷 | `-3π/4` |

## 示例

**四个象限**

<!-- doctest java/lang/StrictMath/StrictMathJob019.java#atan2-basic -->
```java
System.out.println("atan2(1.0, 1.0)   -> " + StrictMath.atan2(1.0, 1.0));
// => atan2(1.0, 1.0)   -> 0.7853981633974483
System.out.println("atan2(0.0, 1.0)   -> " + StrictMath.atan2(0.0, 1.0));
// => atan2(0.0, 1.0)   -> 0.0
System.out.println("atan2(1.0, 0.0)   -> " + StrictMath.atan2(1.0, 0.0));
// => atan2(1.0, 0.0)   -> 1.5707963267948966
System.out.println("atan2(-1.0, -1.0) -> " + StrictMath.atan2(-1.0, -1.0));
// => atan2(-1.0, -1.0) -> -2.356194490192345
```
<!-- /doctest -->

**特殊值**

<!-- doctest java/lang/StrictMath/StrictMathJob019.java#atan2-special -->
```java
System.out.println("atan2(Double.NaN, 1.0) -> " + StrictMath.atan2(Double.NaN, 1.0));
// => atan2(Double.NaN, 1.0) -> NaN
System.out.println("atan2(Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY) -> "
        + StrictMath.atan2(Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY));
// => atan2(Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY) -> 0.7853981633974483
System.out.println("atan2(-0.0, -1.0) -> " + StrictMath.atan2(-0.0, -1.0));
// => atan2(-0.0, -1.0) -> -3.141592653589793
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StrictMath#atan2}}

## 参见

- {{Jref java.lang.StrictMath#atan}} —— 单参数反正切
- {{Jref java.lang.StrictMath#hypot}} —— 由两直角边求斜边长度
- [`StrictMath`](../index.md) —— 这个类型的全部成员
