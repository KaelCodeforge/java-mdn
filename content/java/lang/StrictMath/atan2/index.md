---
title: atan2()
compat: java.lang.StrictMath#atan2
---

# atan2()

```java
public static double atan2(double yCoordinate, double xCoordinate)
```

## 描述

`StrictMath.atan2` 把直角坐标 `(x, y)` 转成极坐标 `(r, θ)`，返回其中的角度分量 `θ`：计算 `y / x` 的反正切，结果范围是 `-π` 到 `π`。

第一个参数 `yCoordinate` 是纵坐标 `y`，第二个参数 `xCoordinate` 是横坐标 `x`，顺序不要写反。相比单参数的 {{Jref java.lang.StrictMath#atan}}，它能正确区分四个象限。

## 参数

<dl class="api-list">
<dt><code>yCoordinate</code></dt>
<dd>纵坐标 <code>y</code>（ordinate）。</dd>
<dt><code>xCoordinate</code></dt>
<dd>横坐标 <code>x</code>（abscissa）。</dd>
</dl>

## 返回值

返回 `double`，是笛卡尔坐标点 `(xCoordinate, yCoordinate)` 对应的极坐标点 `(r, θ)` 中的 `θ` 分量，范围 `-π` 到 `π`。特殊情况：

| 情况 | 结果 |
|---|---|
| 任一参数是 `NaN` | `NaN` |
| `yCoordinate` 为正零且 `xCoordinate` 为正，或 `yCoordinate` 为正有限值且 `xCoordinate` 为正无穷 | 正零 |
| `yCoordinate` 为负零且 `xCoordinate` 为正，或 `yCoordinate` 为负有限值且 `xCoordinate` 为正无穷 | 负零 |
| `yCoordinate` 为正零且 `xCoordinate` 为负，或 `yCoordinate` 为正有限值且 `xCoordinate` 为负无穷 | 最接近 `π` 的 `double` 值 |
| `yCoordinate` 为负零且 `xCoordinate` 为负，或 `yCoordinate` 为负有限值且 `xCoordinate` 为负无穷 | 最接近 `-π` 的 `double` 值 |
| `yCoordinate` 为正且 `xCoordinate` 为正零或负零，或 `yCoordinate` 为正无穷且 `xCoordinate` 为有限值 | 最接近 `π/2` 的 `double` 值 |
| `yCoordinate` 为负且 `xCoordinate` 为正零或负零，或 `yCoordinate` 为负无穷且 `xCoordinate` 为有限值 | 最接近 `-π/2` 的 `double` 值 |
| 两个参数都是正无穷 | 最接近 `π/4` 的 `double` 值 |
| `yCoordinate` 为正无穷、`xCoordinate` 为负无穷 | 最接近 `3π/4` 的 `double` 值 |
| `yCoordinate` 为负无穷、`xCoordinate` 为正无穷 | 最接近 `-π/4` 的 `double` 值 |
| 两个参数都是负无穷 | 最接近 `-3π/4` 的 `double` 值 |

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
