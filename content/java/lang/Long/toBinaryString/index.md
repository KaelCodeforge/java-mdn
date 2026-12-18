---
title: toBinaryString()
compat: java.lang.Long#toBinaryString
---

# toBinaryString()

```java
public static String toBinaryString(long value)
```

## 描述

把 `long` 参数当作无符号整数，返回它的二进制（基数 2）字符串表示。

返回的字符串 `s` 可以用 `Long.parseUnsignedLong(s, 2)` 还原出原来的 64 位模式。因为按无符号输出，`-1L` 得到的是 64 个 `1`，而不是带负号的 `"-1"`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要转成二进制字符串的 <code>long</code> 值，按无符号解释。</dd>
</dl>

## 返回值

返回无符号 `long` 值的二进制字符串。参数为负时，无符号值是参数加 2^64；非负时就是参数本身。转换出的二进制数字不带多余的前导 `0`，无符号值为 0 时用单个 `'0'` 表示。

## 示例

<!-- doctest java/lang/Long/LongExtrasFormat.java#binary-string -->
```java
System.out.println("toBinaryString(5) = " + Long.toBinaryString(5L));
// => toBinaryString(5) = 101
System.out.println("toBinaryString(0) = " + Long.toBinaryString(0L));
// => toBinaryString(0) = 0
System.out.println("-1 的二进制长度：" + Long.toBinaryString(-1L).length());
// => -1 的二进制长度：64
System.out.println("Long.MIN_VALUE 的二进制：" + Long.toBinaryString(Long.MIN_VALUE));
// => Long.MIN_VALUE 的二进制：1000000000000000000000000000000000000000000000000000000000000000
System.out.println("1L << 40 的二进制长度：" + Long.toBinaryString(1L << 40).length());
// => 1L << 40 的二进制长度：41
System.out.println("按无符号解析回来还是 -1：" + (Long.parseUnsignedLong(Long.toBinaryString(-1L), 2) == -1L));
// => 按无符号解析回来还是 -1：true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Long#toBinaryString}}

## 参见

- {{Jref java.lang.Long#parseUnsignedLong-String-int}}：按无符号二进制解析回来
- {{Jref java.lang.Long#toHexString}}：十六进制版本
- {{Jref java.lang.Long#toOctalString}}：八进制版本
- {{Jref java.lang.Long#toUnsignedString}}：任意进制版本
- [`Long`](../index.md) —— 这个类型的全部成员
