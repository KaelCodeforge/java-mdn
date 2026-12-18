---
title: min()
compat: java.lang.Double#min
---

# min()

```java
public static double min(double value, double other)
```

## 描述

`Double.min(double, double)` 返回两个 `double` 参数中较小的那个，行为与调用 `Math.min` 完全一致，适合写方法引用（如 `Double::min`）或作为 `BinaryOperator<Double>` 的实现。

与 `max` 对称，它的边界规则是：

- **任一参数为 `NaN`，结果都是 `NaN`**。
- `0.0` 与 `-0.0` 比较时，`min` 返回的是 **`-0.0`**，因为带符号零中 `-0.0` 被视为更小。
- 正负无穷按正常大小参与比较：`min(Infinity, -Infinity)` 返回 `-Infinity`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>参与比较的第一个 <code>double</code> 值。</dd>
<dt><code>other</code></dt>
<dd>参与比较的第二个 <code>double</code> 值。</dd>
</dl>

## 返回值

返回 `double`：`value` 与 `other` 中数值较小的一个；任一参数是 `NaN` 时返回 `NaN`；`min(0.0, -0.0)` 返回 `-0.0`。

## 示例

<!-- doctest java/lang/Double/DoubleJob32.java#min-basic -->
```java
System.out.println("Double.min(1.5, 2.5) = " + Double.min(1.5, 2.5));
// => Double.min(1.5, 2.5) = 1.5
System.out.println("Double.min(-1.5, -2.5) = " + Double.min(-1.5, -2.5));
// => Double.min(-1.5, -2.5) = -2.5
System.out.println("Double.min(0.0, -0.0) 的位 = 0x"
        + Long.toHexString(Double.doubleToLongBits(Double.min(0.0, -0.0))));
// => Double.min(0.0, -0.0) 的位 = 0x8000000000000000
System.out.println("Double.min(1.0, NaN) isNaN = " + Double.isNaN(Double.min(1.0, Double.NaN)));
// => Double.min(1.0, NaN) isNaN = true
System.out.println("Double.min(Infinity, -Infinity) = " + Double.min(Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY));
// => Double.min(Infinity, -Infinity) = -Infinity
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Double#min}}

## 参见

- {{Jref java.lang.Double#max}}：取两个值中较大的一个
- {{Jref java.lang.Double#compare}}：返回 -1 / 0 / 1 的比较方法
- {{Jref java.lang.Math#min}}：原始 `double` 版本的同名工具方法
- [`Double`](../index.md) —— 这个类型的全部成员
