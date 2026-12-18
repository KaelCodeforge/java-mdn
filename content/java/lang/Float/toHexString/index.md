---
title: toHexString()
compat: java.lang.Float#toHexString
---

# toHexString()

```java
public static String toHexString(float value)
```

## 描述

`Float` 的静态方法 **`toHexString(float)`** 返回参数 `float` 的十六进制字符串表示，输出中的字符都是 ASCII。这个表示能精确还原指数字段和有效数字字段，字符串里的十六进制值是 `float` 的精确二进制值，而不是十进制近似。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要转换的 <code>float</code> 值。</dd>
</dl>

## 返回值

返回参数的十六进制字符串表示，规则如下：

- 参数为 `NaN` 时返回 `"NaN"`；
- 其他情况下，负数的第一个字符是 `-`，正数不带符号字符；
- 绝对值为无穷大时是 `"Infinity"` 或 `"-Infinity"`；
- 绝对值为零时是 `"0x0.0p0"` 或 `"-0x0.0p0"`；
- 正规数写成 `0x1.` 后跟有效数字的其余部分（小写十六进制小数），末尾的零会去掉，全是零时保留一个 `0`；再用 `p` 后跟十进制表示的、偏移后的指数；
- 次正规数写成 `0x0.` 后跟小数部分的小写十六进制表示，末尾的零去掉，指数固定为 `p-126`，且小数部分至少有一位非零数字。

官方示例：

| 浮点值 | 十六进制字符串 |
|---|---|
| `1.0f` | `0x1.0p0` |
| `-1.0f` | `-0x1.0p0` |
| `2.0f` | `0x1.0p1` |
| `3.0f` | `0x1.8p1` |
| `0.5f` | `0x1.0p-1` |
| `0.25f` | `0x1.0p-2` |
| `Float.MAX_VALUE` | `0x1.fffffep127` |
| 最小正规数 `Float.MIN_NORMAL` | `0x1.0p-126` |
| 最大次正规数 | `0x0.fffffep-126` |
| `Float.MIN_VALUE` | `0x0.000002p-126` |

## 示例

**正规数**

<!-- doctest java/lang/Float/FloatJob033.java#toHexString-basic -->
```java
System.out.println("1.0f -> " + Float.toHexString(1.0f));
// => 1.0f -> 0x1.0p0
System.out.println("-1.0f -> " + Float.toHexString(-1.0f));
// => -1.0f -> -0x1.0p0
System.out.println("2.0f -> " + Float.toHexString(2.0f));
// => 2.0f -> 0x1.0p1
System.out.println("3.0f -> " + Float.toHexString(3.0f));
// => 3.0f -> 0x1.8p1
System.out.println("0.5f -> " + Float.toHexString(0.5f));
// => 0.5f -> 0x1.0p-1
System.out.println("0.25f -> " + Float.toHexString(0.25f));
// => 0.25f -> 0x1.0p-2
System.out.println("Float.MAX_VALUE -> " + Float.toHexString(Float.MAX_VALUE));
// => Float.MAX_VALUE -> 0x1.fffffep127
```
<!-- /doctest -->

**零、次正规数、NaN 与无穷大**

<!-- doctest java/lang/Float/FloatJob033.java#toHexString-special -->
```java
System.out.println("Float.MIN_NORMAL -> " + Float.toHexString(Float.MIN_NORMAL));
// => Float.MIN_NORMAL -> 0x1.0p-126
System.out.println("0.0f -> " + Float.toHexString(0.0f));
// => 0.0f -> 0x0.0p0
System.out.println("-0.0f -> " + Float.toHexString(-0.0f));
// => -0.0f -> -0x0.0p0
System.out.println("Float.MIN_VALUE -> " + Float.toHexString(Float.MIN_VALUE));
// => Float.MIN_VALUE -> 0x0.000002p-126
System.out.println("Float.NaN -> " + Float.toHexString(Float.NaN));
// => Float.NaN -> NaN
System.out.println("Float.POSITIVE_INFINITY -> " + Float.toHexString(Float.POSITIVE_INFINITY));
// => Float.POSITIVE_INFINITY -> Infinity
System.out.println("Float.NEGATIVE_INFINITY -> " + Float.toHexString(Float.NEGATIVE_INFINITY));
// => Float.NEGATIVE_INFINITY -> -Infinity
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Float#toHexString}}

## 参见

- {{Jref java.lang.Float#toString}}：返回十进制字符串表示
- {{Jref java.lang.Float#floatToIntBits}}：按位查看 `float` 的 IEEE 754 编码
- {{Jref java.lang.Float#intBitsToFloat}}：从位模式还原 `float`
- [`Float`](../index.md)：这个类型的全部成员
