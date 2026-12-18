---
title: nextDown()
compat: java.lang.StrictMath#nextDown
---

# nextDown()

```java
public static double nextDown(double value)
public static float nextDown(float value)
```

## 描述

`StrictMath` 的 **`nextDown`** 返回朝负无穷方向、与参数相邻的下一个浮点数（即略小的那个）。

语义上等价于 `nextAfter(value, NEGATIVE_INFINITY)`，但实现可能比等价的 `nextAfter` 调用更快。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>起始浮点值。</dd>
</dl>

## 返回值

返回朝负无穷方向与 `value` 相邻的浮点值，比 `value` 略小，类型与参数相同。特殊情况：

| 情况 | 结果 |
|---|---|
| 参数是 `NaN` | `NaN` |
| 参数是 `Double.NEGATIVE_INFINITY` / `Float.NEGATIVE_INFINITY` | 负无穷（不变） |
| 参数是 `0.0` 或 `-0.0` | `-Double.MIN_VALUE` / `-Float.MIN_VALUE` |

## 示例

**基本用法**

<!-- doctest java/lang/StrictMath/StrictMathFloatStepsDemo.java#nextDown-basic -->
```java
System.out.println("StrictMath.nextDown(1.0)  -> " + bits(StrictMath.nextDown(1.0)));
// => StrictMath.nextDown(1.0)  -> 0x1.fffffffffffffp-1
System.out.println("StrictMath.nextDown(0.0)  -> " + bits(StrictMath.nextDown(0.0)));
// => StrictMath.nextDown(0.0)  -> -0x0.0000000000001p-1022
System.out.println("StrictMath.nextDown(0.5)  -> " + bits(StrictMath.nextDown(0.5)));
// => StrictMath.nextDown(0.5)  -> 0x1.fffffffffffffp-2
System.out.println("StrictMath.nextDown(1.0f) -> " + fbits(StrictMath.nextDown(1.0f)));
// => StrictMath.nextDown(1.0f) -> 0x1.fffffep-1
```
<!-- /doctest -->

**边界与特殊值**

<!-- doctest java/lang/StrictMath/StrictMathFloatStepsDemo.java#nextDown-special -->
```java
System.out.println("StrictMath.nextDown(Double.NaN) -> " + StrictMath.nextDown(Double.NaN));
// => StrictMath.nextDown(Double.NaN) -> NaN
System.out.println("StrictMath.nextDown(Double.NEGATIVE_INFINITY) -> " + StrictMath.nextDown(Double.NEGATIVE_INFINITY));
// => StrictMath.nextDown(Double.NEGATIVE_INFINITY) -> -Infinity
System.out.println("StrictMath.nextDown(Double.MIN_VALUE) -> " + bits(StrictMath.nextDown(Double.MIN_VALUE)) + "，1.0 / 结果 = " + (1.0 / StrictMath.nextDown(Double.MIN_VALUE)));
// => StrictMath.nextDown(Double.MIN_VALUE) -> 0x0.0p0，1.0 / 结果 = Infinity
System.out.println("StrictMath.nextDown(-0.0) -> " + bits(StrictMath.nextDown(-0.0)));
// => StrictMath.nextDown(-0.0) -> -0x0.0000000000001p-1022
System.out.println("等价于 nextAfter(x, NEGATIVE_INFINITY) -> " + (StrictMath.nextDown(1.0) == StrictMath.nextAfter(1.0, Double.NEGATIVE_INFINITY)));
// => 等价于 nextAfter(x, NEGATIVE_INFINITY) -> true
System.out.println("StrictMath.nextDown(Float.NaN) -> " + StrictMath.nextDown(Float.NaN));
// => StrictMath.nextDown(Float.NaN) -> NaN
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StrictMath#nextDown-double, java.lang.StrictMath#nextDown-float}}

## 参见

- {{Jref java.lang.StrictMath#nextUp-double}} —— 朝正无穷方向的相邻值
- {{Jref java.lang.StrictMath#nextAfter-double-double}} —— 指定方向的相邻值
- [`StrictMath`](../index.md) —— 这个类型的全部成员
