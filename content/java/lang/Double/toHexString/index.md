---
title: toHexString()
compat: java.lang.Double#toHexString
---

# toHexString()

```java
public static String toHexString(double value)
```

## 描述

`Double.toHexString(double)` 返回 `double` 参数的**十六进制字符串表示**，输出里出现的字符都是 ASCII。它把浮点数的符号、尾数和指数直接写出来，适合精确调试、生成可往返解析的文本；需要十进制可读文本时用 `toString(double)`。

格式规则按以下顺序应用：

- 参数是 `NaN` 时，结果是字符串 `"NaN"`。
- 否则先表示符号与绝对值 `m`：负数以 `'-'` 开头，正数不带符号。
- `m` 是无穷大时写作 `"Infinity"`（负无穷就是 `"-Infinity"`）。
- `m` 是零时写作 `"0x0.0p0"`（负零是 `"-0x0.0p0"`）。
- 规格化数：尾数写成 `"0x1."` 加其余尾数位的小写十六进制小数，去掉尾随的零（若全为零则保留单独一个 `0`）；指数写成 `"p"` 加不带偏置的十进制指数（等价于 `Integer.toString(exponent)`）。
- 非规格化数：尾数写成 `"0x0."` 加十六进制小数，同样去掉尾随零；指数固定写 `"p-1022"`，尾数中至少有一位非零数字。

几个例子：

| 浮点值 | 十六进制字符串 |
|---|---|
| `1.0` | `0x1.0p0` |
| `-1.0` | `-0x1.0p0` |
| `2.0` | `0x1.0p1` |
| `3.0` | `0x1.8p1` |
| `0.5` | `0x1.0p-1` |
| `0.25` | `0x1.0p-2` |
| `MAX_VALUE` | `0x1.fffffffffffffp1023` |
| 最小规格化数 | `0x1.0p-1022` |
| 最大非规格化数 | `0x0.fffffffffffffp-1022` |
| `MIN_VALUE` | `0x0.0000000000001p-1022` |

这种输出可以直接作为十六进制浮点字面量被 `Double.parseDouble` / `Double.valueOf` 读回同一个值（注意方法输出里指数 `p` 后不带 `+` 号，而字面量语法允许带 `+`）。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要格式化的 <code>double</code> 值。</dd>
</dl>

## 返回值

返回 `String`：参数的十六进制浮点字符串表示。`NaN` 返回 `"NaN"`，正负无穷返回 `"Infinity"` / `"-Infinity"`，零返回 `"0x0.0p0"` / `"-0x0.0p0"`。

## 示例

<!-- doctest java/lang/Double/DoubleJob32.java#toHexString-basic -->
```java
System.out.println("toHexString(1.0) = " + Double.toHexString(1.0));
// => toHexString(1.0) = 0x1.0p0
System.out.println("toHexString(-1.0) = " + Double.toHexString(-1.0));
// => toHexString(-1.0) = -0x1.0p0
System.out.println("toHexString(2.0) = " + Double.toHexString(2.0));
// => toHexString(2.0) = 0x1.0p1
System.out.println("toHexString(3.0) = " + Double.toHexString(3.0));
// => toHexString(3.0) = 0x1.8p1
System.out.println("toHexString(0.5) = " + Double.toHexString(0.5));
// => toHexString(0.5) = 0x1.0p-1
System.out.println("toHexString(0.25) = " + Double.toHexString(0.25));
// => toHexString(0.25) = 0x1.0p-2
System.out.println("toHexString(0.0) = " + Double.toHexString(0.0));
// => toHexString(0.0) = 0x0.0p0
System.out.println("toHexString(-0.0) = " + Double.toHexString(-0.0));
// => toHexString(-0.0) = -0x0.0p0
System.out.println("toHexString(MAX_VALUE) = " + Double.toHexString(Double.MAX_VALUE));
// => toHexString(MAX_VALUE) = 0x1.fffffffffffffp1023
System.out.println("toHexString(MIN_NORMAL) = " + Double.toHexString(Double.MIN_NORMAL));
// => toHexString(MIN_NORMAL) = 0x1.0p-1022
System.out.println("toHexString(MIN_VALUE) = " + Double.toHexString(Double.MIN_VALUE));
// => toHexString(MIN_VALUE) = 0x0.0000000000001p-1022
System.out.println("toHexString(NaN) = " + Double.toHexString(Double.NaN));
// => toHexString(NaN) = NaN
System.out.println("toHexString(Infinity) = " + Double.toHexString(Double.POSITIVE_INFINITY));
// => toHexString(Infinity) = Infinity
System.out.println("toHexString(-Infinity) = " + Double.toHexString(Double.NEGATIVE_INFINITY));
// => toHexString(-Infinity) = -Infinity
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Double#toHexString}}

## 参见

- {{Jref java.lang.Double#toString-double}}：十进制字符串表示
- {{Jref java.lang.Double#parseDouble}}：把字符串（含十六进制浮点写法）解析回 `double`
- {{Jref java.lang.Double#doubleToLongBits}}：直接查看原始位模式
- [`Double`](../index.md) —— 这个类型的全部成员
