---
title: cos()
compat: java.lang.StrictMath#cos
---

# cos()

```java
public static double cos(double value)
```

## 描述

`StrictMath.cos` 返回一个角度的余弦值，角度以弧度为单位。

结果在 `-1.0` 到 `1.0` 之间。要把角度转成弧度，用 `Math.toRadians` 或相应的换算方法。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>角度，单位为弧度。</dd>
</dl>

## 返回值

返回 `double`，参数角度的余弦值。特殊情况：参数为 `NaN` 或无穷时返回 `NaN`。

## 示例

**基本用法与特殊值**

<!-- doctest java/lang/StrictMath/StrictMathJob019.java#cos-basic -->
```java
System.out.println("cos(0.0)  -> " + StrictMath.cos(0.0));
// => cos(0.0)  -> 1.0
System.out.println("cos(StrictMath.PI) -> " + StrictMath.cos(StrictMath.PI));
// => cos(StrictMath.PI) -> -1.0
System.out.println("cos(Double.NaN) -> " + StrictMath.cos(Double.NaN));
// => cos(Double.NaN) -> NaN
System.out.println("cos(Double.POSITIVE_INFINITY) -> " + StrictMath.cos(Double.POSITIVE_INFINITY));
// => cos(Double.POSITIVE_INFINITY) -> NaN
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StrictMath#cos}}

## 参见

- {{Jref java.lang.StrictMath#sin}} —— 正弦函数
- {{Jref java.lang.StrictMath#tan}} —— 正切函数
- {{Jref java.lang.StrictMath#acos}} —— 反余弦函数
- [`StrictMath`](../index.md) —— 这个类型的全部成员
