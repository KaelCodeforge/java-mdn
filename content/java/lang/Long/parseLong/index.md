---
title: parseLong()
compat: java.lang.Long#parseLong
---

# parseLong()

```java
public static long parseLong(String string)
public static long parseLong(String string, int radix)
```

## 描述

把字符串解析成有符号的 `long`，两个重载：纯十进制版本和显式指定进制的版本。这是字符串到 `long` 的正统入口，与装箱的 `valueOf` 不同，它直接返回基本类型。

两版规则相同，只是进制不同：

- 字符必须全部是指定进制的数字（以 `Character.digit(char, radix)` 返回非负数为准）。
- 首字符可以是 ASCII 的 `-` 或 `+`，分别表示负值和正值；单独一个符号不算合法输入。
- 字符串首尾的空白不会被忽略，`" 42"` 和 `"42 "` 都会失败。
- 程序中写 `42L` 的那个 `L` 后缀在这里不允许：末尾出现 `L` 或 `l` 会当作非法字符，除非 `radix` 大于等于 22 时它本身就是合法数字（例如 36 进制里 `l` 代表 21）。
- 表示的值必须落在 `long` 的范围内：`-9223372036854775808` 到 `9223372036854775807`。

官方给出的解析示例：

- `parseLong("0", 10)` 返回 `0L`
- `parseLong("473", 10)` 返回 `473L`
- `parseLong("+42", 10)` 返回 `42L`
- `parseLong("-0", 10)` 返回 `0L`
- `parseLong("-FF", 16)` 返回 `-255L`
- `parseLong("1100110", 2)` 返回 `102L`
- `parseLong("99", 8)` 抛 `NumberFormatException`
- `parseLong("Hazelnut", 10)` 抛 `NumberFormatException`
- `parseLong("Hazelnut", 36)` 返回 `1356099454469L`

只有一个参数的 `parseLong(string)` 等价于 `parseLong(string, 10)`。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>包含 <code>long</code> 表示形式的字符串，可为负、可带前导 <code>+</code>，不能为 <code>null</code> 或空串，不能带首尾空白。</dd>
<dt><code>radix</code></dt>
<dd>解析时使用的进制，必须在 <code>Character.MIN_RADIX</code>（2）到 <code>Character.MAX_RADIX</code>（36）之间。只有双参数重载有这一项。</dd>
</dl>

## 返回值

返回字符串所表示的有符号 `long`。单参数重载按十进制解析；双参数重载按 `radix` 指定的进制解析。两版返回的都是基本类型 `long`，不是 `Long` 对象。

## 异常

所有非法输入都抛 `NumberFormatException`（运行时异常，无需在方法签名里声明捕获）：

| 情况 | 抛出的异常 |
|---|---|
| `string` 为 `null` 或长度为 0 | `NumberFormatException` |
| `radix` 小于 `Character.MIN_RADIX` 或大于 `Character.MAX_RADIX` | `NumberFormatException` |
| 字符串含有该进制之外的字符（首字符可以是 `-` 或 `+`，但此时字符串长度必须大于 1） | `NumberFormatException` |
| 数值超出 `long` 的表示范围 | `NumberFormatException` |
| 首尾带空白，或十进制字符串末尾带 `L` 或 `l` 后缀 | `NumberFormatException` |

## 示例

**十进制解析**

<!-- doctest java/lang/Long/LongExtrasParse.java#parse-long -->
```java
System.out.println("parseLong(\"0\") = " + Long.parseLong("0"));
// => parseLong("0") = 0
System.out.println("parseLong(\"473\") = " + Long.parseLong("473"));
// => parseLong("473") = 473
System.out.println("parseLong(\"+42\") = " + Long.parseLong("+42"));
// => parseLong("+42") = 42
System.out.println("parseLong(\"-0\") = " + Long.parseLong("-0"));
// => parseLong("-0") = 0
System.out.println("parseLong(\"9223372036854775807\") = " + Long.parseLong("9223372036854775807"));
// => parseLong("9223372036854775807") = 9223372036854775807
System.out.println("parseLong(\"-9223372036854775808\") = " + Long.parseLong("-9223372036854775808"));
// => parseLong("-9223372036854775808") = -9223372036854775808
```
<!-- /doctest -->

`"+42"` 合法，`"-0"` 解析为 `0`，`Long.MIN_VALUE` 和 `Long.MAX_VALUE` 的十进制文本都能精确解析。

**指定进制**

<!-- doctest java/lang/Long/LongExtrasParse.java#parse-long-radix -->
```java
System.out.println("parseLong(\"-FF\", 16) = " + Long.parseLong("-FF", 16));
// => parseLong("-FF", 16) = -255
System.out.println("parseLong(\"1100110\", 2) = " + Long.parseLong("1100110", 2));
// => parseLong("1100110", 2) = 102
System.out.println("parseLong(\"Hazelnut\", 36) = " + Long.parseLong("Hazelnut", 36));
// => parseLong("Hazelnut", 36) = 1356099454469
System.out.println("parseLong(\"zz\", 36) = " + Long.parseLong("zz", 36));
// => parseLong("zz", 36) = 1295
System.out.println("parseLong(\"777\", 8) = " + Long.parseLong("777", 8));
// => parseLong("777", 8) = 511
```
<!-- /doctest -->

36 进制里字母大小写都认，`"Hazelnut"` 这样的单词也能解析成一个 `long`。

**非法输入**

<!-- doctest java/lang/Long/LongExtrasParse.java#parse-long-errors -->
```java
showError(() -> Long.parseLong("99", 8));
showError(() -> Long.parseLong("Hazelnut", 10));
showError(() -> Long.parseLong("9223372036854775808"));
showError(() -> Long.parseLong(" 42"));
showError(() -> Long.parseLong("42L"));
showError(() -> Long.parseLong("42", 1));
showError(() -> Long.parseLong("42", 37));
showError(() -> Long.parseLong(""));
showError(() -> Long.parseLong((String) null));

// => NumberFormatException: For input string: "99"
// => NumberFormatException: For input string: "Hazelnut"
// => NumberFormatException: For input string: "9223372036854775808"
// => NumberFormatException: For input string: " 42"
// => NumberFormatException: For input string: "42L"
// => NumberFormatException: radix 1 less than Character.MIN_RADIX
// => NumberFormatException: radix 37 greater than Character.MAX_RADIX
// => NumberFormatException: For input string: ""
// => NumberFormatException: null
```
<!-- /doctest -->

注意 `"99"` 在 8 进制下非法、超出范围的 `"9223372036854775808"` 非法、带空格的 `" 42"` 非法，进制越界时异常消息会直接说明是低于 `MIN_RADIX` 还是高于 `MAX_RADIX`。

## 版本兼容性

{{Compat java.lang.Long#parseLong-String, java.lang.Long#parseLong-String-int}}

## 参见

- {{Jref java.lang.Long#parseUnsignedLong}}：按无符号 `long` 解析
- {{Jref java.lang.Long#valueOf}}：解析后直接装箱成 `Long`
- {{Jref java.lang.Long#toString}}：反方向，数值转字符串
- {{Jref java.lang.Long#decode}}：识别 `0x`、`#`、前导 `0` 等进制记号
- [`Long`](../index.md) —— 这个类型的全部成员
