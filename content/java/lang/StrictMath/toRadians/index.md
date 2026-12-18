---
title: toRadians()
compat: java.lang.StrictMath#toRadians
---

# toRadians()

```java
public static double toRadians(double angleDegrees)
```

## 描述

`StrictMath` 的 **`toRadians(double)`** 静态方法把以**度**为单位的角度换算成近似等价的**弧度**角度，常用于把用户习惯的度数传给 `sin`、`cos`、`atan2` 等按弧度计算的方法。

从度到弧度的换算**通常是不精确的**：因为 π 无法用二进制浮点数精确表示，大多数角度换算后只是近似值。

`StrictMath` 的算术是逐位可复现的：同样的参数在任意平台上得到完全相同的 `double` 结果，这一点与允许平台差异的 `Math` 对应方法不同。若需要反方向的换算，见 {{Jref java.lang.StrictMath#toDegrees}}。

## 参数

<dl class="api-list">
<dt><code>angleDegrees</code></dt>
<dd>以度为单位的角。</dd>
</dl>

## 返回值

换算后的弧度值，类型是 `double`，等于 `angleDegrees / 180.0 * π`。换算结果与参数的关系如下：

| 参数 `angleDegrees` | 返回值 |
|---|---|
| `0.0` | `0.0` |
| `-0.0` | `-0.0`（保留零的符号） |
| `180.0` | 等于 `StrictMath.PI` |
| `90.0` | 近似 `π/2`，即 `1.5707963267948966` |
| `NaN` | `NaN` |
| `±Infinity` | 同号的无穷大 |

## 示例

**常见角度的度到弧度换算**

<!-- doctest java/lang/StrictMath/StrictMathJob021.java#toRadians-basic -->
```java
System.out.println("StrictMath.toRadians(0)    -> " + StrictMath.toRadians(0.0));
// => StrictMath.toRadians(0)    -> 0.0
System.out.println("StrictMath.toRadians(90)   -> " + StrictMath.toRadians(90.0));
// => StrictMath.toRadians(90)   -> 1.5707963267948966
System.out.println("StrictMath.toRadians(180)  -> " + StrictMath.toRadians(180.0));
// => StrictMath.toRadians(180)  -> 3.141592653589793
System.out.println("StrictMath.toRadians(1)    -> " + StrictMath.toRadians(1.0));
// => StrictMath.toRadians(1)    -> 0.017453292519943295
System.out.println("StrictMath.toRadians(-45)  -> " + StrictMath.toRadians(-45.0));
// => StrictMath.toRadians(-45)  -> -0.7853981633974483
System.out.println("toRadians(180) == StrictMath.PI -> " + (StrictMath.toRadians(180.0) == StrictMath.PI));
// => toRadians(180) == StrictMath.PI -> true
System.out.println("toRadians(360) 等于 2 * PI -> " + (StrictMath.toRadians(360.0) == 2.0 * StrictMath.PI));
// => toRadians(360) 等于 2 * PI -> true
```
<!-- /doctest -->

**特殊值：NaN、无穷与带符号的零**

<!-- doctest java/lang/StrictMath/StrictMathJob021.java#toRadians-special -->
```java
System.out.println("toRadians(NaN)       -> " + StrictMath.toRadians(Double.NaN));
// => toRadians(NaN)       -> NaN
System.out.println("toRadians(+Infinity) -> " + StrictMath.toRadians(Double.POSITIVE_INFINITY));
// => toRadians(+Infinity) -> Infinity
System.out.println("toRadians(-Infinity) -> " + StrictMath.toRadians(Double.NEGATIVE_INFINITY));
// => toRadians(-Infinity) -> -Infinity
System.out.println("toRadians(0.0)       -> " + StrictMath.toRadians(0.0));
// => toRadians(0.0)       -> 0.0
System.out.println("toRadians(-0.0)      -> " + StrictMath.toRadians(-0.0));
// => toRadians(-0.0)      -> -0.0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StrictMath#toRadians}}

## 参见

- {{Jref java.lang.StrictMath#toDegrees}} —— 反方向：弧度换算成度
- {{Jref java.lang.StrictMath#PI}} —— 换算中使用的圆周率常量
- {{Jref java.lang.Math#toRadians}} —— `Math` 中的对应方法
- [`StrictMath`](../index.md) —— 这个类型的全部成员
