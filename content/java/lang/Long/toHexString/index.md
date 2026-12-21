---
title: toHexString()
compat: java.lang.Long#toHexString
---

# toHexString()

```java
public static String toHexString(long value)
```

## 描述

把 `long` 参数当作无符号整数，返回它的十六进制（基数 16）字符串表示。

使用的数字字符是小写的 `0123456789abcdef`；需要大写时对结果调用 `toUpperCase()`，例如 `Long.toHexString(n).toUpperCase()`。返回的字符串 `s` 可以用 `Long.parseUnsignedLong(s, 16)` 还原出原来的 64 位模式。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要转成十六进制字符串的 <code>long</code> 值，按无符号解释。</dd>
</dl>

## 返回值

返回无符号 `long` 值的十六进制字符串。参数为负时，无符号值是参数加 2^64；非负时就是参数本身。结果不带多余的十六进制前导 `0`，无符号值为 0 时用单个 `'0'` 表示。

## 示例

<!-- doctest java/lang/Long/LongExtrasFormat.java#hex-string -->
```java
System.out.println("toHexString(255) = " + Long.toHexString(255L));
// => toHexString(255) = ff
System.out.println("toHexString(0) = " + Long.toHexString(0L));
// => toHexString(0) = 0
System.out.println("toHexString(-1) = " + Long.toHexString(-1L));
// => toHexString(-1) = ffffffffffffffff
System.out.println("toHexString(Long.MIN_VALUE) = " + Long.toHexString(Long.MIN_VALUE));
// => toHexString(Long.MIN_VALUE) = 8000000000000000
System.out.println("转大写：" + Long.toHexString(255L).toUpperCase());
// => 转大写：FF
System.out.println("按无符号解析回来还是 -1：" + (Long.parseUnsignedLong(Long.toHexString(-1L), 16) == -1L));
// => 按无符号解析回来还是 -1：true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Long#toHexString}}

## 参见

- {{Jref java.lang.Long#parseUnsignedLong-String-int}}：按无符号十六进制解析回来
- {{Jref java.lang.Long#toBinaryString}}：二进制版本
- {{Jref java.lang.Long#toOctalString}}：八进制版本
- {{Jref java.lang.Long#toUnsignedString}}：任意进制版本
- [`Long`](../index.md) —— 这个类型的全部成员
