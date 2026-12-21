---
title: toHexString()
compat: java.lang.Integer#toHexString
---

# toHexString()

```java
public static String toHexString(int value)
```

## 描述

将整数参数按**无符号整数**的形式返回为基 16 的字符串表示。

如果参数为负数，无符号整数值等于参数加上 2^32；否则它就是参数本身。这个值被转换成不带多余前导 `0` 的十六进制（基 16）ASCII 数字串。

参数的值可以通过调用 `Integer.parseUnsignedInt(s, 16)` 从返回的字符串 `s` 中恢复。

如果无符号值为零，则用单个零字符 `'0'`（`'\u0030'`）表示；否则表示的第一个字符不会是零字符。使用的十六进制数字是：

```text
0123456789abcdef
```

即字符 `'\u0030'` 到 `'\u0039'` 以及 `'\u0061'` 到 `'\u0066'`。如果需要大写字母，可以对结果调用 `String.toUpperCase()`：

```text
Integer.toHexString(n).toUpperCase()
```

静态工具：转**十六进制字符串**。负数按补码全 32 位输出（`-1` → `ffffffff`），没有负号。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要转换成字符串的整数。</dd>
</dl>

## 返回值

返回字符串，是以基 16 表示参数的无符号整数值的字符串表示。

十六进制文本（小写、无 `0x` 前缀）；负数按补码给满 8 位，**不带负号**。

## 示例

<!-- doctest java/lang/Integer/IntegerBits.java#hex-string -->
```java
System.out.println("255 的十六进制：" + Integer.toHexString(255));
// => 255 的十六进制：ff
System.out.println("-1 的十六进制是 8 位全 f：" + Integer.toHexString(-1));
// => -1 的十六进制是 8 位全 f：ffffffff
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Integer#toHexString}}
