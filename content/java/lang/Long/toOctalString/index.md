---
title: toOctalString()
compat: java.lang.Long#toOctalString
---

# toOctalString()

```java
public static String toOctalString(long value)
```

## 描述

把 `long` 参数当作无符号整数，返回它的八进制（基数 8）字符串表示。

使用的数字字符是 `01234567`。返回的字符串 `s` 可以用 `Long.parseUnsignedLong(s, 8)` 还原出原来的 64 位模式；因为按无符号输出，`-1L` 得到的是 22 个 `7`（即 `"1777777777777777777777"`）。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要转成八进制字符串的 <code>long</code> 值，按无符号解释。</dd>
</dl>

## 返回值

返回无符号 `long` 值的八进制字符串。参数为负时，无符号值是参数加 2^64；非负时就是参数本身。结果不带多余的八进制前导 `0`，无符号值为 0 时用单个 `'0'` 表示。

## 示例

<!-- doctest java/lang/Long/LongExtrasFormat.java#octal-string -->
```java
System.out.println("toOctalString(255) = " + Long.toOctalString(255L));
// => toOctalString(255) = 377
System.out.println("toOctalString(8) = " + Long.toOctalString(8L));
// => toOctalString(8) = 10
System.out.println("toOctalString(0) = " + Long.toOctalString(0L));
// => toOctalString(0) = 0
System.out.println("toOctalString(-1) = " + Long.toOctalString(-1L));
// => toOctalString(-1) = 1777777777777777777777
System.out.println("-1 的八进制长度：" + Long.toOctalString(-1L).length());
// => -1 的八进制长度：22
System.out.println("按无符号解析回来还是 -1：" + (Long.parseUnsignedLong(Long.toOctalString(-1L), 8) == -1L));
// => 按无符号解析回来还是 -1：true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Long#toOctalString}}

## 参见

- {{Jref java.lang.Long#parseUnsignedLong-String-int}}：按无符号八进制解析回来
- {{Jref java.lang.Long#toBinaryString}}：二进制版本
- {{Jref java.lang.Long#toHexString}}：十六进制版本
- {{Jref java.lang.Long#toUnsignedString}}：任意进制版本
- [`Long`](../index.md) —— 这个类型的全部成员
