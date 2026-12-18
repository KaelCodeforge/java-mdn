---
title: nextUp()
compat: java.lang.StrictMath#nextUp
---

# nextUp()

```java
public static double nextUp(double value)
public static float nextUp(float value)
```

## 描述

`StrictMath` 的 **`nextUp`** 返回朝正无穷方向、与参数相邻的下一个浮点数（即略大的那个）。

语义上等价于 `nextAfter(value, POSITIVE_INFINITY)`，但实现可能比等价的 `nextAfter` 调用更快。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>起始浮点值。</dd>
</dl>

## 返回值

返回朝正无穷方向与 `value` 相邻的浮点值，比 `value` 略大，类型与参数相同。特殊情况：

| 情况 | 结果 |
|---|---|
| 参数是 `NaN` | `NaN` |
| 参数是 `Double.POSITIVE_INFINITY` / `Float.POSITIVE_INFINITY` | 正无穷（不变） |
| 参数是 `0.0` 或 `-0.0` | `Double.MIN_VALUE` / `Float.MIN_VALUE` |

## 示例

**基本用法**

<!-- doctest java/lang/StrictMath/StrictMathFloatStepsDemo.java#nextUp-basic -->
```java
System.out.println("StrictMath.nextUp(1.0)  -> " + bits(StrictMath.nextUp(1.0)));
// => StrictMath.nextUp(1.0)  -> 0x1.0000000000001p0
System.out.println("StrictMath.nextUp(0.0)  -> " + bits(StrictMath.nextUp(0.0)));
// => StrictMath.nextUp(0.0)  -> 0x0.0000000000001p-1022
System.out.println("StrictMath.nextUp(0.5)  -> " + bits(StrictMath.nextUp(0.5)));
// => StrictMath.nextUp(0.5)  -> 0x1.0000000000001p-1
System.out.println("StrictMath.nextUp(1.0f) -> " + fbits(StrictMath.nextUp(1.0f)));
// => StrictMath.nextUp(1.0f) -> 0x1.000002p0
```
<!-- /doctest -->

**边界与特殊值**

<!-- doctest java/lang/StrictMath/StrictMathFloatStepsDemo.java#nextUp-special -->
```java
System.out.println("StrictMath.nextUp(Double.NaN) -> " + StrictMath.nextUp(Double.NaN));
// => StrictMath.nextUp(Double.NaN) -> NaN
System.out.println("StrictMath.nextUp(Double.POSITIVE_INFINITY) -> " + StrictMath.nextUp(Double.POSITIVE_INFINITY));
// => StrictMath.nextUp(Double.POSITIVE_INFINITY) -> Infinity
System.out.println("StrictMath.nextUp(-0.0) -> " + StrictMath.nextUp(-0.0));
// => StrictMath.nextUp(-0.0) -> 4.9E-324
System.out.println("StrictMath.nextUp(Double.MAX_VALUE) -> " + StrictMath.nextUp(Double.MAX_VALUE));
// => StrictMath.nextUp(Double.MAX_VALUE) -> Infinity
System.out.println("等价于 nextAfter(x, POSITIVE_INFINITY) -> " + (StrictMath.nextUp(1.0) == StrictMath.nextAfter(1.0, Double.POSITIVE_INFINITY)));
// => 等价于 nextAfter(x, POSITIVE_INFINITY) -> true
System.out.println("StrictMath.nextUp(Float.NaN) -> " + StrictMath.nextUp(Float.NaN));
// => StrictMath.nextUp(Float.NaN) -> NaN
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StrictMath#nextUp-double, java.lang.StrictMath#nextUp-float}}

## 参见

- {{Jref java.lang.StrictMath#nextDown-double}} —— 朝负无穷方向的相邻值
- {{Jref java.lang.StrictMath#nextAfter-double-double}} —— 指定方向的相邻值
- [`StrictMath`](../index.md) —— 这个类型的全部成员
