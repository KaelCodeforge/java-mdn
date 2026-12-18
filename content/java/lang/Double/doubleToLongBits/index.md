---
title: doubleToLongBits()
compat: java.lang.Double#doubleToLongBits
---

# doubleToLongBits()

```java
public static long doubleToLongBits(double value)
```

## 描述

按照 IEEE 754 浮点「double 格式」位布局，给出指定浮点值（`double` 参数）的位表示。返回的 `long` 与 `doubleToRawLongBits` 唯一不同的是：**所有 `NaN` 都被折叠为一个规范的 `NaN` 值** `0x7ff8000000000000L`。

位布局如下：

| 位 | 掩码 | 含义 |
|---|---|---|
| 63 | `0x8000000000000000L` | 符号位 |
| 62-52 | `0x7ff0000000000000L` | 指数（11 位） |
| 51-0 | `0x000fffffffffffffL` | 有效数字（尾数，52 位） |

特殊值的结果是固定的：

- 正无穷 `POSITIVE_INFINITY`：`0x7ff0000000000000L`
- 负无穷 `NEGATIVE_INFINITY`：`0xfff0000000000000L`
- `NaN`：`0x7ff8000000000000L`

任何情况下，把结果交给 `longBitsToDouble` 都能还原出与参数相同的浮点值（例外是所有 `NaN` 都变成同一个规范的 `NaN`）。`Double.equals`、`Double.hashCode` 和 `Double.compare` 都建立在它之上。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要获取位表示的双精度浮点数。</dd>
</dl>

## 返回值

返回表示该浮点数 IEEE 754 位模式的 `long`。正无穷、负无穷和 `NaN` 分别返回 `0x7ff0000000000000L`、`0xfff0000000000000L` 和 `0x7ff8000000000000L`。

## 示例

<!-- doctest java/lang/Double/DoubleJob31.java#doubleToLongBits-basic -->
```java
System.out.println("1.0 -> 0x" + Long.toHexString(Double.doubleToLongBits(1.0)));
// => 1.0 -> 0x3ff0000000000000
System.out.println("-2.0 -> 0x" + Long.toHexString(Double.doubleToLongBits(-2.0)));
// => -2.0 -> 0xc000000000000000
System.out.println("0.0 -> 0x" + Long.toHexString(Double.doubleToLongBits(0.0)));
// => 0.0 -> 0x0
System.out.println("-0.0 -> 0x" + Long.toHexString(Double.doubleToLongBits(-0.0)));
// => -0.0 -> 0x8000000000000000
System.out.println("回程 longBitsToDouble == 3.14: "
        + (Double.longBitsToDouble(Double.doubleToLongBits(3.14)) == 3.14));
// => 回程 longBitsToDouble == 3.14: true
```
<!-- /doctest -->

无穷与 `NaN`：

<!-- doctest java/lang/Double/DoubleJob31.java#doubleToLongBits-special -->
```java
System.out.println("POSITIVE_INFINITY -> 0x" + Long.toHexString(Double.doubleToLongBits(Double.POSITIVE_INFINITY)));
// => POSITIVE_INFINITY -> 0x7ff0000000000000
System.out.println("NEGATIVE_INFINITY -> 0x" + Long.toHexString(Double.doubleToLongBits(Double.NEGATIVE_INFINITY)));
// => NEGATIVE_INFINITY -> 0xfff0000000000000
System.out.println("NaN -> 0x" + Long.toHexString(Double.doubleToLongBits(Double.NaN)));
// => NaN -> 0x7ff8000000000000
System.out.println("0.0d / 0.0 -> 0x" + Long.toHexString(Double.doubleToLongBits(0.0d / 0.0)));
// => 0.0d / 0.0 -> 0x7ff8000000000000
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Double#doubleToLongBits}}

## 参见

- {{Jref java.lang.Double#doubleToRawLongBits}}：保留 `NaN` 原始位模式、不做规范化
- {{Jref java.lang.Double#longBitsToDouble}}：从位模式还原 `double`
- {{Jref java.lang.Double#equals}} / {{Jref java.lang.Double#hashCode}}：基于本位表示的相等与哈希
- [`Double`](../index.md) —— 这个类型的全部成员
