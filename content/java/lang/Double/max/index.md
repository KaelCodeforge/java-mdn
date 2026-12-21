---
title: max()
compat: java.lang.Double#max
---

# max()

```java
public static double max(double value, double other)
```

## 描述

`Double.max(double, double)` 返回两个 `double` 参数中较大的那个，行为与调用 `Math.max` 完全一致。它常用于把 `double` 上的取最大值写成方法引用（如 `Double::max`），配合 `Stream.reduce` 或 `BinaryOperator`。

它的比较规则继承了 `Math.max` 的几个边界约定：

- **任一参数为 `NaN`，结果都是 `NaN`**（`NaN` 不会被另一个正常数「压过去」）。
- `0.0` 与 `-0.0` 比较时，`max` 返回的是 **`+0.0`**，即使两个零在 `==` 意义下相等。
- 正负无穷按正常大小参与比较：`max(-Infinity, Infinity)` 返回 `Infinity`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>参与比较的第一个 <code>double</code> 值。</dd>
<dt><code>other</code></dt>
<dd>参与比较的第二个 <code>double</code> 值。</dd>
</dl>

## 返回值

返回 `double`：`value` 与 `other` 中数值较大的一个；任一参数是 `NaN` 时返回 `NaN`；`max(-0.0, 0.0)` 返回 `+0.0`。

## 示例

<!-- doctest java/lang/Double/DoubleJob32.java#max-basic -->
```java
System.out.println("Double.max(1.5, 2.5) = " + Double.max(1.5, 2.5));
// => Double.max(1.5, 2.5) = 2.5
System.out.println("Double.max(-1.5, -2.5) = " + Double.max(-1.5, -2.5));
// => Double.max(-1.5, -2.5) = -1.5
System.out.println("Double.max(3.0, 3.0) = " + Double.max(3.0, 3.0));
// => Double.max(3.0, 3.0) = 3.0
System.out.println("Double.max(1.0, NaN) isNaN = " + Double.isNaN(Double.max(1.0, Double.NaN)));
// => Double.max(1.0, NaN) isNaN = true
System.out.println("Double.max(NaN, 1.0) isNaN = " + Double.isNaN(Double.max(Double.NaN, 1.0)));
// => Double.max(NaN, 1.0) isNaN = true
System.out.println("Double.max(-0.0, 0.0) 的位 = 0x"
        + Long.toHexString(Double.doubleToLongBits(Double.max(-0.0, 0.0))));
// => Double.max(-0.0, 0.0) 的位 = 0x0
System.out.println("Double.max(-Infinity, Infinity) = " + Double.max(Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY));
// => Double.max(-Infinity, Infinity) = Infinity
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Double#max}}

## 参见

- {{Jref java.lang.Double#min}}：取两个值中较小的一个
- {{Jref java.lang.Double#compare}}：返回 -1 / 0 / 1 的比较方法
- {{Jref java.lang.Math#max}}：原始 `double` 版本的同名工具方法
- [`Double`](../index.md) —— 这个类型的全部成员
