---
title: parseUnsignedLong()
compat: java.lang.Long#parseUnsignedLong
---

# parseUnsignedLong()

```java
public static long parseUnsignedLong(String string)
public static long parseUnsignedLong(String string, int radix)
```

## 描述

把字符串解析成无符号的 `long`，两个重载：纯十进制版本和显式指定进制的版本。无符号整数把通常与负数关联的位模式解释为大于 `Long.MAX_VALUE` 的正数，因此范围可以到 2^64 - 1。

解析规则：

- 字符必须全部是指定进制的数字（以 `Character.digit(char, radix)` 返回非负数为准）。
- 首字符可以是 ASCII 的 `+`，表示正值；**不允许负号 `-`**，带前导 `-` 会直接抛 `NumberFormatException`。
- 字符串首尾的空白不会被忽略。
- 表示的无符号值必须不超过最大的无符号 `long`，即 2^64 - 1（十进制 `18446744073709551615`）。
- 返回值是 `long`，所以超过 `Long.MAX_VALUE` 的无符号值以负数的位模式返回：例如 `parseUnsignedLong("18446744073709551615")` 得到 `-1L`，`parseUnsignedLong("9223372036854775808")` 得到 `Long.MIN_VALUE`。要按无符号数打印请看 `Long.toUnsignedString`，比较大小时用 `Long.compareUnsigned`。

只有一个参数的 `parseUnsignedLong(string)` 等价于 `parseUnsignedLong(string, 10)`。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>包含无符号 <code>long</code> 表示形式的字符串，可带前导 <code>+</code>，不能为 <code>null</code> 或空串，不能以 <code>-</code> 开头。</dd>
<dt><code>radix</code></dt>
<dd>解析时使用的进制，必须在 <code>Character.MIN_RADIX</code>（2）到 <code>Character.MAX_RADIX</code>（36）之间。只有双参数重载有这一项。</dd>
</dl>

## 返回值

返回字符串所表示的无符号 `long` 的位模式（有符号视图下可能为负数）。单参数重载按十进制解析；双参数重载按 `radix` 指定的进制解析。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `string` 为 `null` 或长度为 0 | `NumberFormatException` |
| 字符串以 `-` 开头（异常消息为 `Illegal leading minus sign on unsigned string ...`） | `NumberFormatException` |
| `radix` 小于 `Character.MIN_RADIX` 或大于 `Character.MAX_RADIX` | `NumberFormatException` |
| 含有该进制之外的字符（首字符可以是 `+`，且字符串长度须大于 1） | `NumberFormatException` |
| 数值大于 2^64 - 1（异常消息为 `String value ... exceeds range of unsigned long.`） | `NumberFormatException` |

## 示例

**无符号十进制**

<!-- doctest java/lang/Long/LongExtrasParse.java#parse-unsigned -->
```java
System.out.println("parseUnsignedLong(\"0\") = " + Long.parseUnsignedLong("0"));
// => parseUnsignedLong("0") = 0
System.out.println("parseUnsignedLong(\"+42\") = " + Long.parseUnsignedLong("+42"));
// => parseUnsignedLong("+42") = 42
System.out.println("parseUnsignedLong(\"9223372036854775807\") = " + Long.parseUnsignedLong("9223372036854775807"));
// => parseUnsignedLong("9223372036854775807") = 9223372036854775807
long half = Long.parseUnsignedLong("9223372036854775808");
System.out.println("parseUnsignedLong(\"9223372036854775808\") = " + half);
// => parseUnsignedLong("9223372036854775808") = -9223372036854775808
System.out.println("它等于 Long.MIN_VALUE：" + (half == Long.MIN_VALUE));
// => 它等于 Long.MIN_VALUE：true
long maxUnsigned = Long.parseUnsignedLong("18446744073709551615");
System.out.println("parseUnsignedLong(\"18446744073709551615\") = " + maxUnsigned);
// => parseUnsignedLong("18446744073709551615") = -1
System.out.println("还原成无符号字符串：" + Long.toUnsignedString(maxUnsigned));
// => 还原成无符号字符串：18446744073709551615
```
<!-- /doctest -->

超过 `Long.MAX_VALUE` 的值以负数位模式返回，用 `toUnsignedString` 打印就恢复成大的正整数。

**指定进制**

<!-- doctest java/lang/Long/LongExtrasParse.java#parse-unsigned-radix -->
```java
System.out.println("parseUnsignedLong(\"ffffffffffffffff\", 16) = " + Long.parseUnsignedLong("ffffffffffffffff", 16));
// => parseUnsignedLong("ffffffffffffffff", 16) = -1
System.out.println("parseUnsignedLong(\"1777777777777777777777\", 8) = " + Long.parseUnsignedLong("1777777777777777777777", 8));
// => parseUnsignedLong("1777777777777777777777", 8) = -1
System.out.println("按二进制解析 Long.MIN_VALUE 的位模式 = " + Long.parseUnsignedLong(Long.toBinaryString(Long.MIN_VALUE), 2));
// => 按二进制解析 Long.MIN_VALUE 的位模式 = -9223372036854775808
```
<!-- /doctest -->

16 个 `f`、22 个八进制 `7`、64 位二进制 `1` 后跟 63 个 `0`，分别对应无符号的 2^64 - 1 和 2^63。

**非法输入**

<!-- doctest java/lang/Long/LongExtrasParse.java#parse-unsigned-errors -->
```java
showError(() -> Long.parseUnsignedLong("-1"));
showError(() -> Long.parseUnsignedLong("18446744073709551616"));
showError(() -> Long.parseUnsignedLong(""));
showError(() -> Long.parseUnsignedLong("zz", 35));
showError(() -> Long.parseUnsignedLong("1", 37));
showError(() -> Long.parseUnsignedLong((String) null));

// => NumberFormatException: Illegal leading minus sign on unsigned string -1.
// => NumberFormatException: String value 18446744073709551616 exceeds range of unsigned long.
// => NumberFormatException: For input string: ""
// => NumberFormatException: For input string: "zz"
// => NumberFormatException: radix 37 greater than Character.MAX_RADIX
// => NumberFormatException: null
```
<!-- /doctest -->

负号是明确禁止的；而 `2^64` 超出了无符号 `long` 的上限，异常消息与有符号解析溢出时的格式不同。

## 版本兼容性

{{Compat java.lang.Long#parseUnsignedLong-String, java.lang.Long#parseUnsignedLong-String-int}}

## 参见

- {{Jref java.lang.Long#parseLong}}：按有符号 `long` 解析
- {{Jref java.lang.Long#toUnsignedString}}：无符号 `long` 转字符串
- {{Jref java.lang.Long#compareUnsigned}}：按无符号数比较大小
- {{Jref java.lang.Long#divideUnsigned}}：按无符号数做除法
- [`Long`](../index.md) —— 这个类型的全部成员
