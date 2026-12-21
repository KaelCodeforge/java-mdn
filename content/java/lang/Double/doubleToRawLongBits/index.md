---
title: doubleToRawLongBits()
compat: java.lang.Double#doubleToRawLongBits
---

# doubleToRawLongBits()

```java
public static long doubleToRawLongBits(double value)
```

## 描述

按照 IEEE 754 浮点「double 格式」位布局，给出指定浮点值（`double` 参数）的位表示，**保留 `NaN` 的原始位模式**。它是 `doubleToLongBits` 的「不规范化」版本。

位布局与 `doubleToLongBits` 相同：第 63 位是符号，62-52 位是指数（掩码 `0x7ff0000000000000L`），51-0 位是有效数字（掩码 `0x000fffffffffffffL`）。

各特殊值的结果：

- 正无穷：`0x7ff0000000000000L`
- 负无穷：`0xfff0000000000000L`
- `NaN`：返回表示**实际 `NaN` 值**的 `long` 整数。与 `doubleToLongBits` 不同，本方法不会把所有编码 `NaN` 的位模式折叠成单个规范的 `NaN` 值。

任何情况下，把结果交给 `longBitsToDouble` 都能还原出与参数相同的浮点值。Java 提供的浮点运算无法区分位模式不同的两个 `NaN`，只有当需要用 `Double.doubleToRawLongBits` 时才能区分；一般比较相等、算哈希请用会规范化的 `doubleToLongBits`，否则同一个 `NaN` 因位模式不同会得到不同结果。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要获取位表示的双精度浮点数。</dd>
</dl>

## 返回值

返回表示该浮点数 IEEE 754 位模式的 `long`；对 `NaN` 返回其实际位模式，不做规范化。

## 示例

<!-- doctest java/lang/Double/DoubleJob31.java#doubleToRawLongBits-basic -->
```java
System.out.println("1.0 raw -> 0x" + Long.toHexString(Double.doubleToRawLongBits(1.0)));
// => 1.0 raw -> 0x3ff0000000000000
System.out.println("与 doubleToLongBits(1.0) 相同: "
        + (Double.doubleToRawLongBits(1.0) == Double.doubleToLongBits(1.0)));
// => 与 doubleToLongBits(1.0) 相同: true
System.out.println("-0.75 raw -> 0x" + Long.toHexString(Double.doubleToRawLongBits(-0.75)));
// => -0.75 raw -> 0xbfe8000000000000
System.out.println("roundtrip: " + Double.longBitsToDouble(Double.doubleToRawLongBits(-0.75)));
// => roundtrip: -0.75
```
<!-- /doctest -->

无穷与 `NaN`：

<!-- doctest java/lang/Double/DoubleJob31.java#doubleToRawLongBits-special -->
```java
System.out.println("POSITIVE_INFINITY raw -> 0x" + Long.toHexString(Double.doubleToRawLongBits(Double.POSITIVE_INFINITY)));
// => POSITIVE_INFINITY raw -> 0x7ff0000000000000
System.out.println("NEGATIVE_INFINITY raw -> 0x" + Long.toHexString(Double.doubleToRawLongBits(Double.NEGATIVE_INFINITY)));
// => NEGATIVE_INFINITY raw -> 0xfff0000000000000
System.out.println("NaN raw -> 0x" + Long.toHexString(Double.doubleToRawLongBits(Double.NaN)));
// => NaN raw -> 0x7ff8000000000000
System.out.println("0.0d / 0.0 raw -> 0x" + Long.toHexString(Double.doubleToRawLongBits(0.0d / 0.0)));
// => 0.0d / 0.0 raw -> 0x7ff8000000000000
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Double#doubleToRawLongBits}}

## 参见

- {{Jref java.lang.Double#doubleToLongBits}}：把 `NaN` 规范化的版本
- {{Jref java.lang.Double#longBitsToDouble}}：从位模式还原 `double`
- [`Double`](../index.md) —— 这个类型的全部成员
