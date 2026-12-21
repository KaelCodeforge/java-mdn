---
title: toString()
compat: java.lang.Long#toString
---

# toString()

```java
public String toString()
public static String toString(long value)
public static String toString(long value, int radix)
```

## 描述

把 `Long` 对象或 `long` 数值转成字符串，共 3 个重载：实例版按十进制输出当前值；静态单参版按十进制输出给定值；静态双参版按指定进制输出给定值。数字字符依次取小写的 `0-9a-z`（大写需求可对结果调用 `toUpperCase()`）。

注意：双参版输出的是**带符号**表示，例如 `toString(-1L, 2)` 是 `"-1"`，而不是 64 个 `1`。要按 64 位无符号位模式输出，请用 `toUnsignedString`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要转换的 <code>long</code> 值。实例重载没有参数，转换的是对象自身的值。</dd>
<dt><code>radix</code></dt>
<dd>字符串表示使用的进制。小于 <code>Character.MIN_RADIX</code>（2）或大于 <code>Character.MAX_RADIX</code>（36）时改用十进制。只有双参数重载有这一项。</dd>
</dl>

## 返回值

三个重载都返回转换后的 `String`：

- `toString()`：当前对象值的有符号十进制字符串，效果等同于 `toString(this.longValue())`。
- `toString(long value)`：参数的有符号十进制字符串，等同于 `toString(value, 10)`；`Long.MIN_VALUE` 也能正确输出 `-9223372036854775808`。
- `toString(long value, int radix)`：按指定进制的有符号表示。如果 `radix` 小于 `Character.MIN_RADIX` 或大于 `Character.MAX_RADIX`，按十进制处理（不会抛异常）。参数为负时首字符是 ASCII 的 `-`，非负时不带符号；数值绝对值为 0 时用单个 `'0'` 表示，否则首位不为 `'0'`。数字字符依次取 `0-9a-z`。

## 示例

**实例版与十进制静态版**

<!-- doctest java/lang/Long/LongExtrasFormat.java#to-string -->
```java
System.out.println("Long.valueOf(42L).toString() = " + Long.valueOf(42L).toString());
// => Long.valueOf(42L).toString() = 42
System.out.println("toString(42L) = " + Long.toString(42L));
// => toString(42L) = 42
System.out.println("toString(-42L) = " + Long.toString(-42L));
// => toString(-42L) = -42
System.out.println("toString(0L) = " + Long.toString(0L));
// => toString(0L) = 0
System.out.println("toString(Long.MAX_VALUE) = " + Long.toString(Long.MAX_VALUE));
// => toString(Long.MAX_VALUE) = 9223372036854775807
System.out.println("toString(Long.MIN_VALUE) = " + Long.toString(Long.MIN_VALUE));
// => toString(Long.MIN_VALUE) = -9223372036854775808
```
<!-- /doctest -->

**指定进制**

<!-- doctest java/lang/Long/LongExtrasFormat.java#to-string-radix -->
```java
System.out.println("toString(255, 16) = " + Long.toString(255L, 16));
// => toString(255, 16) = ff
System.out.println("toString(255, 16) 转大写 = " + Long.toString(255L, 16).toUpperCase());
// => toString(255, 16) 转大写 = FF
System.out.println("toString(-255, 16) = " + Long.toString(-255L, 16));
// => toString(-255, 16) = -ff
System.out.println("toString(255, 2) = " + Long.toString(255L, 2));
// => toString(255, 2) = 11111111
System.out.println("toString(255, 36) = " + Long.toString(255L, 36));
// => toString(255, 36) = 73
System.out.println("toString(-1, 2) = " + Long.toString(-1L, 2));
// => toString(-1, 2) = -1
System.out.println("toString(0, 16) = " + Long.toString(0L, 16));
// => toString(0, 16) = 0
System.out.println("进制 1 不合法，回落到十进制：" + Long.toString(42L, 1));
// => 进制 1 不合法，回落到十进制：42
System.out.println("进制 37 不合法，回落到十进制：" + Long.toString(42L, 37));
// => 进制 37 不合法，回落到十进制：42
```
<!-- /doctest -->

进制 1 和 37 都不合法，会静默回落到十进制；负数保留负号，只有数字部分按进制转换。

## 版本兼容性

{{Compat java.lang.Long#toString, java.lang.Long#toString-long, java.lang.Long#toString-long-int}}

## 参见

- {{Jref java.lang.Long#toUnsignedString}}：按无符号位模式输出
- {{Jref java.lang.Long#parseLong}}：反方向，字符串转 `long`
- {{Jref java.lang.Long#toHexString}}：固定十六进制无符号输出
- {{Jref java.lang.Long#toBinaryString}}：固定二进制无符号输出
- [`Long`](../index.md) —— 这个类型的全部成员
