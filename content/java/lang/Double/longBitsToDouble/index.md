---
title: longBitsToDouble()
compat: java.lang.Double#longBitsToDouble
---

# longBitsToDouble()

```java
public static double longBitsToDouble(long bits)
```

## 描述

`Double.longBitsToDouble(long)` 把 `long` 参数的 64 位按 IEEE 754「double format」位布局解释成一个 `double` 值。它是 `doubleToLongBits` / `doubleToRawLongBits` 的反向操作，用于从二进制协议、字节缓冲或位运算里还原浮点数。

位布局分三段：

| 位 | 掩码 | 含义 |
|---|---|---|
| 第 63 位（最高位） | `0x8000000000000000L` | 符号位：0 为正，1 为负 |
| 第 62–52 位 | `0x7ff0000000000000L` | 指数位 |
| 第 51–0 位 | `0x000fffffffffffffL` | 尾数（significand） |

特殊值的映射：

- `0x7ff0000000000000L` 得到正无穷 `Infinity`，`0xfff0000000000000L` 得到负无穷 `-Infinity`。
- 在 `0x7ff0000000000001L` 到 `0x7fffffffffffffffL` 之间，或在 `0xfff0000000000001L` 到 `0xffffffffffffffffL` 之间的任何位模式，都得到 `NaN`。不同的 NaN 位模式无法通过普通比较区分，只有 `doubleToRawLongBits` 能保留它们的差别。
- 其余情况下，设从 `bits` 算出的符号 `s`、指数 `e`、尾数 `m` 满足：非规格化数（`e == 0`）时 `m = (bits & 0xfffffffffffffL) << 1`，规格化数时 `m = (bits & 0xfffffffffffffL) | 0x10000000000000L`，结果值为 `s · m · 2^(e - 1075)`。

需要注意：IEEE 754 区分 quiet NaN 与 signaling NaN，而 Java 的浮点操作（甚至复制返回值）可能把 signaling NaN 转成另一个位模式的 quiet NaN，因此对某些 `bits`，`doubleToRawLongBits(longBitsToDouble(bits))` 不一定等于原值；哪些位模式属于 signaling NaN 还取决于平台。

## 参数

<dl class="api-list">
<dt><code>bits</code></dt>
<dd>任意 <code>long</code> 整数，按 IEEE 754 双精度位布局解释。</dd>
</dl>

## 返回值

返回 `double`：与参数位模式对应的双精度浮点值。`0x7ff0000000000000L` 返回正无穷，`0xfff0000000000000L` 返回负无穷，两个 NaN 区间内的参数返回 `NaN`。

## 示例

<!-- doctest java/lang/Double/DoubleJob32.java#longBitsToDouble-basic -->
```java
System.out.println("0x7ff0000000000000L -> " + Double.longBitsToDouble(0x7ff0000000000000L));
// => 0x7ff0000000000000L -> Infinity
System.out.println("0xfff0000000000000L -> " + Double.longBitsToDouble(0xfff0000000000000L));
// => 0xfff0000000000000L -> -Infinity
System.out.println("0x7ff8000000000000L isNaN = " + Double.isNaN(Double.longBitsToDouble(0x7ff8000000000000L)));
// => 0x7ff8000000000000L isNaN = true
System.out.println("0x7ff0000000000001L isNaN = " + Double.isNaN(Double.longBitsToDouble(0x7ff0000000000001L)));
// => 0x7ff0000000000001L isNaN = true
System.out.println("0xffffffffffffffffL isNaN = " + Double.isNaN(Double.longBitsToDouble(0xffffffffffffffffL)));
// => 0xffffffffffffffffL isNaN = true
System.out.println("0x3ff0000000000000L -> " + Double.longBitsToDouble(0x3ff0000000000000L));
// => 0x3ff0000000000000L -> 1.0
System.out.println("0x0000000000000000L -> " + Double.longBitsToDouble(0x0000000000000000L));
// => 0x0000000000000000L -> 0.0
double negativeZero = Double.longBitsToDouble(0x8000000000000000L);
System.out.println("0x8000000000000000L -> " + negativeZero + "，1.0 / 它 = " + (1.0 / negativeZero));
// => 0x8000000000000000L -> -0.0，1.0 / 它 = -Infinity
System.out.println("0x0000000000000001L == Double.MIN_VALUE: "
        + (Double.longBitsToDouble(0x0000000000000001L) == Double.MIN_VALUE));
// => 0x0000000000000001L == Double.MIN_VALUE: true
long bits = Double.doubleToLongBits(3.14);
System.out.println("3.14 的位模式 -> 0x" + Long.toHexString(bits)
        + "，再转回 -> " + Double.longBitsToDouble(bits));
// => 3.14 的位模式 -> 0x40091eb851eb851f，再转回 -> 3.14
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Double#longBitsToDouble}}

## 参见

- {{Jref java.lang.Double#doubleToLongBits}}：把 `double` 转成位模式，并把所有 NaN 折叠成规范值
- {{Jref java.lang.Double#doubleToRawLongBits}}：保留 NaN 原始位模式的转换
- {{Jref java.lang.Double#isNaN-double}}：判断转换结果是否为 `NaN`
- [`Double`](../index.md) —— 这个类型的全部成员
