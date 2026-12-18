---
title: sum()
compat: java.lang.Double#sum
---

# sum()

```java
public static double sum(double value, double other)
```

## 描述

`Double.sum(double, double)` 返回两个 `double` 参数的和，效果与直接使用 `+` 运算符完全一致（`return a + b`）。它存在的意义是提供一个符合 `BinaryOperator<Double>` 形状的函数，方便在流或 `Map.merge` 等处写方法引用，例如 `Double::sum`。

因为就是 `+`，所以继承了浮点加法的全部规则：

- `0.1 + 0.2` 并不精确等于 `0.3`，二进制浮点表示决定了这类舍入误差。
- 与 `NaN` 相加得到 `NaN`；`Infinity + (-Infinity)` 也得到 `NaN`。
- 两个同号零相加保持该符号；`-0.0 + 0.0` 得到 `+0.0`；`-0.0 + -0.0` 得到 `-0.0`。
- 结果超出最大有限值时会溢出为 `Infinity` 或 `-Infinity`。

如果需要更精确的十进制求和，应使用 `BigDecimal`；需要做带误差补偿的浮点求和时，可用 `DoubleStream.sum()` 等流式汇总。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>第一个加数。</dd>
<dt><code>other</code></dt>
<dd>第二个加数。</dd>
</dl>

## 返回值

返回 `double`：`value + other` 的结果，规则与 `+` 运算符一致。

## 示例

<!-- doctest java/lang/Double/DoubleJob32.java#sum-basic -->
```java
System.out.println("Double.sum(1.5, 2.5) = " + Double.sum(1.5, 2.5));
// => Double.sum(1.5, 2.5) = 4.0
System.out.println("Double.sum(0.1, 0.2) = " + Double.sum(0.1, 0.2));
// => Double.sum(0.1, 0.2) = 0.30000000000000004
System.out.println("Double.sum(1.0, Infinity) = " + Double.sum(1.0, Double.POSITIVE_INFINITY));
// => Double.sum(1.0, Infinity) = Infinity
System.out.println("Double.sum(Infinity, -Infinity) isNaN = "
        + Double.isNaN(Double.sum(Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY)));
// => Double.sum(Infinity, -Infinity) isNaN = true
System.out.println("Double.sum(MAX_VALUE, MAX_VALUE) = " + Double.sum(Double.MAX_VALUE, Double.MAX_VALUE));
// => Double.sum(MAX_VALUE, MAX_VALUE) = Infinity
System.out.println("Double.sum(-0.0, -0.0) 的位 = 0x"
        + Long.toHexString(Double.doubleToLongBits(Double.sum(-0.0, -0.0))));
// => Double.sum(-0.0, -0.0) 的位 = 0x8000000000000000
System.out.println("Double.sum(-0.0, 0.0) 的位 = 0x"
        + Long.toHexString(Double.doubleToLongBits(Double.sum(-0.0, 0.0))));
// => Double.sum(-0.0, 0.0) 的位 = 0x0
System.out.println("与 + 运算符一致: " + (Double.sum(0.1, 0.2) == (0.1 + 0.2)));
// => 与 + 运算符一致: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Double#sum}}

## 参见

- {{Jref java.lang.Double#max}}：取两个值中较大的一个
- {{Jref java.lang.Double#min}}：取两个值中较小的一个
- {{Jref java.util.function.BinaryOperator}}：本方法适配的函数式接口
- [`Double`](../index.md) —— 这个类型的全部成员
