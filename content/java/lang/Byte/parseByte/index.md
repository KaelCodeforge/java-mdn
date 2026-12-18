---
title: parseByte()
compat: java.lang.Byte#parseByte
---

# parseByte()

```java
public static byte parseByte(String string)
public static byte parseByte(String string, int radix)
```

## 描述

`Byte` 的静态方法 **`parseByte`** 把字符串解析为有符号的原始 `byte`：单参数重载按十进制解析，等价于调用 `parseByte(string, 10)`；双参数重载按指定的进制解析。

字符串中除第一个字符可以是 ASCII 的 `-`（表示负数）或 `+`（表示正数）之外，其余字符必须全是对应进制的数字（`Character.digit(char, radix)` 返回非负值），且解析出的值必须落在 `-128` 到 `127` 之间；空白字符、下划线和正负号后无数字均不被接受。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>包含 <code>byte</code> 文本表示的字符串，除可能的首字符符号外，每个字符都必须是所指定进制下的数字。</dd>
<dt><code>radix</code></dt>
<dd>解析 <code>string</code> 时使用的进制，取值范围为 2 到 36（仅双参数重载有）。</dd>
</dl>

## 返回值

返回 `byte`：字符串按对应进制解析得到的数值，取值范围为 `-128` 到 `127`。

## 异常

以下任一情况都会抛出 `NumberFormatException`（该异常属于非受检异常）：

| 情况 | 抛出的异常 |
|---|---|
| `string` 为 `null` 或长度为 0 | `NumberFormatException` |
| `radix` 小于 `Character.MIN_RADIX`（2）或大于 `Character.MAX_RADIX`（36） | `NumberFormatException` |
| 字符串中含有指定进制下非法的数字字符（首字符允许是 `-` 或 `+`，但仅当字符串长度大于 1） | `NumberFormatException` |
| 字符串表示的数值不在 `byte` 的取值范围内（`-128` 到 `127`） | `NumberFormatException` |

## 示例

<!-- doctest java/lang/Byte/ByteJob049.java#parseByte-basic -->
```java
System.out.println("parseByte(\"123\") = " + Byte.parseByte("123"));
// => parseByte("123") = 123
System.out.println("parseByte(\"-128\") = " + Byte.parseByte("-128"));
// => parseByte("-128") = -128
System.out.println("parseByte(\"+12\") = " + Byte.parseByte("+12"));
// => parseByte("+12") = 12
System.out.println("parseByte(\"7f\", 16) = " + Byte.parseByte("7f", 16));
// => parseByte("7f", 16) = 127
System.out.println("parseByte(\"177\", 8) = " + Byte.parseByte("177", 8));
// => parseByte("177", 8) = 127
System.out.println("parseByte(\"1010\", 2) = " + Byte.parseByte("1010", 2));
// => parseByte("1010", 2) = 10
try {
    Byte.parseByte("128");
} catch (NumberFormatException e) {
    System.out.println("parseByte(\"128\") -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => parseByte("128") -> NumberFormatException: Value out of range. Value:"128" Radix:10
}
try {
    Byte.parseByte("12a");
} catch (NumberFormatException e) {
    System.out.println("parseByte(\"12a\") -> " + e.getClass().getSimpleName());
// => parseByte("12a") -> NumberFormatException
}
try {
    Byte.parseByte("");
} catch (NumberFormatException e) {
    System.out.println("parseByte(\"\") -> " + e.getClass().getSimpleName());
// => parseByte("") -> NumberFormatException
}
try {
    Byte.parseByte("10", 1);
} catch (NumberFormatException e) {
    System.out.println("parseByte(\"10\", 1) -> " + e.getClass().getSimpleName());
// => parseByte("10", 1) -> NumberFormatException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Byte#parseByte-String, java.lang.Byte#parseByte-String-int}}

## 参见

- {{Jref java.lang.Byte#decode}} —— 自动识别进制的字符串解码
- {{Jref java.lang.Byte#valueOf-String}} —— 直接得到 `Byte` 对象
- {{Jref java.lang.Byte#toString-byte}} —— 反向转成十进制字符串
- [`Byte`](../index.md) —— 这个类型的全部成员
