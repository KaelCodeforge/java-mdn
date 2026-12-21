---
title: copySign()
compat: java.lang.StrictMath#copySign
---

# copySign()

```java
public static double copySign(double magnitude, double sign)
public static float copySign(float magnitude, float sign)
```

## 描述

`StrictMath.copySign` 取第一个参数的绝对值（数量级），配上第二个参数的符号返回。

它对符号参数为 `NaN` 有特别约定：`NaN` 的符号一律按正号处理，所以 `copySign(2.5, NaN)` 得到正数 `2.5`。负零也算负号，`copySign(2.5, -0.0)` 得到 `-2.5`。

## 参数

<dl class="api-list">
<dt><code>magnitude</code></dt>
<dd>提供结果数量级（绝对值）的参数。</dd>
<dt><code>sign</code></dt>
<dd>提供结果符号的参数；为 <code>NaN</code> 时按正号处理。</dd>
</dl>

## 返回值

返回与 `magnitude` 同类型（`double` 或 `float`）的值：绝对值取自 `magnitude`，符号取自 `sign`。

## 示例

**基本用法与符号参数的特殊情况**

<!-- doctest java/lang/StrictMath/StrictMathJob019.java#copySign-basic -->
```java
System.out.println("copySign(2.5, -1.0)  -> " + StrictMath.copySign(2.5, -1.0));
// => copySign(2.5, -1.0)  -> -2.5
System.out.println("copySign(-2.5, 1.0)  -> " + StrictMath.copySign(-2.5, 1.0));
// => copySign(-2.5, 1.0)  -> 2.5
System.out.println("copySign(2.5f, -1.0f) -> " + StrictMath.copySign(2.5f, -1.0f));
// => copySign(2.5f, -1.0f) -> -2.5
System.out.println("copySign(2.5, Double.NaN) -> " + StrictMath.copySign(2.5, Double.NaN));
// => copySign(2.5, Double.NaN) -> 2.5
System.out.println("copySign(2.5, -0.0) -> " + StrictMath.copySign(2.5, -0.0));
// => copySign(2.5, -0.0) -> -2.5
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StrictMath#copySign-double-double, java.lang.StrictMath#copySign-float-float}}

## 参见

- {{Jref java.lang.StrictMath#abs}} —— 取绝对值
- {{Jref java.lang.StrictMath#signum}} —— 求符号函数
- [`StrictMath`](../index.md) —— 这个类型的全部成员
