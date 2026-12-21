---
title: toUnsignedString()
compat: java.lang.Long#toUnsignedString
---

# toUnsignedString()

```java
public static String toUnsignedString(long value)
public static String toUnsignedString(long value, int radix)
```

## 描述

把参数当作无符号数值转成字符串，共 2 个重载：单参版按无符号十进制输出，双参版按指定进制输出。负数不会带负号，而是按“参数 + 2^64”的无符号值解释。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要转成无符号字符串的 <code>long</code> 值。</dd>
<dt><code>radix</code></dt>
<dd>字符串表示使用的进制。小于 <code>Character.MIN_RADIX</code>（2）或大于 <code>Character.MAX_RADIX</code>（36）时改用十进制。只有双参数重载有这一项。</dd>
</dl>

## 返回值

两个重载都返回表示该无符号数值的 `String`：

- `toUnsignedString(long value)`：无符号十进制表示，效果等同于 `toUnsignedString(value, 10)`。例如 `-1L` 得到 `"18446744073709551615"`，`Long.MIN_VALUE` 得到 `"9223372036854775808"`；非负值的输出与 `toString(long)` 相同。
- `toUnsignedString(long value, int radix)`：按指定进制的无符号表示。因为参数按无符号处理，结果不输出任何前导符号；`radix` 越界时改用十进制（不抛异常）；数值为 0 时用单个 `'0'` 表示，否则首位不是 `'0'`；进制和数字字符规则与 `toString(long, int)` 相同（小写 `0-9a-z`，要大写可调用 `toUpperCase()`）。参数非负时直接等同于 `toString(value, radix)`。

## 示例

**无符号十进制**

<!-- doctest java/lang/Long/LongExtrasFormat.java#unsigned-string -->
```java
System.out.println("toUnsignedString(-1) = " + Long.toUnsignedString(-1L));
// => toUnsignedString(-1) = 18446744073709551615
System.out.println("toUnsignedString(Long.MIN_VALUE) = " + Long.toUnsignedString(Long.MIN_VALUE));
// => toUnsignedString(Long.MIN_VALUE) = 9223372036854775808
System.out.println("toUnsignedString(42) = " + Long.toUnsignedString(42L));
// => toUnsignedString(42) = 42
System.out.println("toUnsignedString(0) = " + Long.toUnsignedString(0L));
// => toUnsignedString(0) = 0
```
<!-- /doctest -->

**指定进制**

<!-- doctest java/lang/Long/LongExtrasFormat.java#unsigned-string-radix -->
```java
System.out.println("toUnsignedString(-1, 16) = " + Long.toUnsignedString(-1L, 16));
// => toUnsignedString(-1, 16) = ffffffffffffffff
System.out.println("toUnsignedString(-1, 8) = " + Long.toUnsignedString(-1L, 8));
// => toUnsignedString(-1, 8) = 1777777777777777777777
System.out.println("toUnsignedString(-1, 2).length() = " + Long.toUnsignedString(-1L, 2).length());
// => toUnsignedString(-1, 2).length() = 64
System.out.println("toUnsignedString(Long.MIN_VALUE, 16) = " + Long.toUnsignedString(Long.MIN_VALUE, 16));
// => toUnsignedString(Long.MIN_VALUE, 16) = 8000000000000000
System.out.println("toUnsignedString(255, 16) = " + Long.toUnsignedString(255L, 16));
// => toUnsignedString(255, 16) = ff
System.out.println("进制 1 不合法，回落到十进制：" + Long.toUnsignedString(42L, 1));
// => 进制 1 不合法，回落到十进制：42
```
<!-- /doctest -->

`toUnsignedString(-1L, 16)` 就是 64 位全 `f`，`toUnsignedString(-1L, 2)` 是 64 个 `1`，与 `toHexString`、`toBinaryString` 的结果一致。

## 版本兼容性

{{Compat java.lang.Long#toUnsignedString-long, java.lang.Long#toUnsignedString-long-int}}

## 参见

- {{Jref java.lang.Long#parseUnsignedLong}}：反方向，无符号字符串解析回 `long`
- {{Jref java.lang.Long#toString}}：按有符号数输出
- {{Jref java.lang.Long#toHexString}}：十六进制无符号快捷方法
- {{Jref java.lang.Long#toBinaryString}}：二进制无符号快捷方法
- {{Jref java.lang.Long#toOctalString}}：八进制无符号快捷方法
- [`Long`](../index.md) —— 这个类型的全部成员
