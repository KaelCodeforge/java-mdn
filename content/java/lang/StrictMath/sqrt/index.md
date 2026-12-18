---
title: sqrt()
compat: java.lang.StrictMath#sqrt
---

# sqrt()

```java
public static double sqrt(double value)
```

## 描述

`StrictMath` 的 **`sqrt(double)`** 返回 `double` 值的正平方根，结果正确舍入。

按 IEEE 754 规定，它返回与真实数学平方根最接近的 `double` 值。负数没有实数平方根，返回 `NaN`；`sqrt(-0.0)` 按 IEEE 规则返回 `-0.0`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要取平方根的值。</dd>
</dl>

## 返回值

返回 `value` 的正平方根，类型为 `double`，正确舍入到最接近的 `double`。特殊情况：

| `value` | 结果 |
|---|---|
| `NaN` 或小于 `0`（包括 `-Infinity`） | `NaN` |
| `Double.POSITIVE_INFINITY` | `Double.POSITIVE_INFINITY` |
| `+0.0` | `+0.0` |
| `-0.0` | `-0.0`（保留符号） |
| 正有限值 | 与真实数学平方根最接近的 `double` |

## 示例

**基本用法**

<!-- doctest java/lang/StrictMath/StrictMathLogTrigDemo.java#sqrt-basic -->
```java
System.out.println("StrictMath.sqrt(16.0) -> " + StrictMath.sqrt(16.0));
// => StrictMath.sqrt(16.0) -> 4.0
System.out.println("StrictMath.sqrt(2.0)  -> " + StrictMath.sqrt(2.0));
// => StrictMath.sqrt(2.0)  -> 1.4142135623730951
System.out.println("StrictMath.sqrt(0.0)  -> " + StrictMath.sqrt(0.0));
// => StrictMath.sqrt(0.0)  -> 0.0
System.out.println("StrictMath.sqrt(-0.0) -> " + StrictMath.sqrt(-0.0));
// => StrictMath.sqrt(-0.0) -> -0.0
```
<!-- /doctest -->

**特殊值**

<!-- doctest java/lang/StrictMath/StrictMathLogTrigDemo.java#sqrt-special -->
```java
System.out.println("StrictMath.sqrt(-4.0) -> " + StrictMath.sqrt(-4.0));
// => StrictMath.sqrt(-4.0) -> NaN
System.out.println("StrictMath.sqrt(Double.NaN) -> " + StrictMath.sqrt(Double.NaN));
// => StrictMath.sqrt(Double.NaN) -> NaN
System.out.println("StrictMath.sqrt(Double.POSITIVE_INFINITY) -> " + StrictMath.sqrt(Double.POSITIVE_INFINITY));
// => StrictMath.sqrt(Double.POSITIVE_INFINITY) -> Infinity
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StrictMath#sqrt}}

## 参见

- {{Jref java.lang.StrictMath#pow}} —— 幂运算，`pow(x, 0.5)` 与平方根相关
- {{Jref java.lang.StrictMath#cbrt}} —— 立方根，支持负数
- {{Jref java.lang.StrictMath#hypot}} —— 计算 sqrt(x^2 + y^2) 且不溢出
- [`StrictMath`](../index.md) —— 这个类型的全部成员
