---
title: HexFormat
compat: java.util.HexFormat
---

# HexFormat

**`HexFormat`** 在字节数组与十六进制字符串之间互转，格式化结果可带前缀、后缀和分隔符，字母大小写也可配置。

## 描述

`HexFormat` 把字节、字符与十六进制编码的字符串互相转换，十六进制字符串里还可以包含格式化标记，例如前缀、后缀和分隔符。

```java
public final class HexFormat
```

### 工厂与配置

有两个带预设参数的工厂：{{Jref java.util.HexFormat#of}} 返回没有分隔符、使用小写字母的格式化器（前缀、后缀均为空字符串）；{{Jref java.util.HexFormat#ofDelimiter}} 返回使用指定分隔符、小写字母的格式化器。

其他参数组合通过 `with` 系列方法得到**副本**，原实例不变：

| 方法 | 作用 |
|---|---|
| {{Jref java.util.HexFormat#withDelimiter}} | 设置每个十六进制值之间的分隔符 |
| {{Jref java.util.HexFormat#withPrefix}} | 设置每个十六进制值的前缀 |
| {{Jref java.util.HexFormat#withSuffix}} | 设置每个十六进制值的后缀 |
| {{Jref java.util.HexFormat#withUpperCase}} | 使用大写字母 `A-F` |
| {{Jref java.util.HexFormat#withLowerCase}} | 使用小写字母 `a-f` |

当前参数可以用 {{Jref java.util.HexFormat#delimiter}}、{{Jref java.util.HexFormat#prefix}}、{{Jref java.util.HexFormat#suffix}} 与 {{Jref java.util.HexFormat#isUpperCase}} 读出，`toString()` 给出它们的整体描述。

### 格式化与解析

- **字节数组 → 字符串**：{{Jref java.util.HexFormat#formatHex}} 的四个重载，或返回 `String`，或把结果追加到 `Appendable`，可指定数组区间。每个字节写成前缀、两位十六进制字符、后缀，字节之间插入分隔符。
- **字符串 → 字节数组**：{{Jref java.util.HexFormat#parseHex}} 的三个重载，可解析整个 `CharSequence`、它的一个区间，或 `char` 数组的一个区间。解析不区分字母大小写，但前缀、后缀与分隔符必须与格式化器的设置匹配。
- **单个数值 → 十六进制字符**：{{Jref java.util.HexFormat#toHexDigits}} 返回 `byte`（2 位）、`short` / `char`（4 位）、`int`（8 位）、`long`（16 位）的定长十六进制字符；`long` 还有一个指定最大位数的重载，以及追加到 `Appendable` 的重载。{{Jref java.util.HexFormat#toHighHexDigit}} 与 {{Jref java.util.HexFormat#toLowHexDigit}} 分别取一个字节的高 4 位与低 4 位。
- **单个字符 → 数值与校验**：{{Jref java.util.HexFormat#fromHexDigit}} 把十六进制字符或其码点转成 `0`–`15`；{{Jref java.util.HexFormat#fromHexDigits}} 把至多 8 个十六进制字符解析为 `int`；{{Jref java.util.HexFormat#fromHexDigitsToLong}} 把至多 16 个字符解析为 `long`；{{Jref java.util.HexFormat#isHexDigit}} 判断给定字符或码点是否为十六进制字符。

例如，用大写字母加冒号分隔地打印 `byte[] {0x1f, 0x0a}`：

```java
HexFormat hex = HexFormat.ofDelimiter(":").withUpperCase();
System.out.println(hex.formatHex(new byte[] {0x1f, 0x0a}));
// => 1F:0A
```

### 相等性

{{Jref java.util.HexFormat#equals}} 只在另一个对象是参数完全相同的 `HexFormat` 时返回 `true`；{{Jref java.util.HexFormat#hashCode}} 与之一致。实例不可变，可以安全地在多个线程间共享。

{{Members java.util.HexFormat}}

## 版本兼容性

{{Compat java.util.HexFormat}}

{{MemberCompat java.util.HexFormat}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`Base64`](../Base64/index.md) —— 字节与文本之间的另一种编码
- [`Integer#toHexString`](../../lang/Integer/toHexString/index.md) —— 单个整数的十六进制表示
