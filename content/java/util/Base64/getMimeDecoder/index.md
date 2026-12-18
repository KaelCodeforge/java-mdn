---
title: getMimeDecoder()
compat: java.util.Base64#getMimeDecoder
---

# getMimeDecoder()

```java
public static Base64.Decoder getMimeDecoder()
```

## 描述

返回一个使用 **MIME** 类型 Base64 编码方案进行解码的 `Decoder`。

它使用标准 Base64 字母表（`A`–`Z`、`a`–`z`、`0`–`9`、`+`、`/`），与基本解码器的区别在于：解码时**忽略所有行分隔符以及字母表之外的其他字符**（空格、制表符、换行等），它们不会导致错误。

解析带换行或多行格式的 Base64 文本、MIME 邮件内容时用它；如果数据应是严格的标准 Base64，用 [`getDecoder`](../getDecoder/index.md) 以便及时发现非法字符。

## 返回值

返回一个使用 MIME 方案的 `Base64.Decoder` 实例。返回的解码器是线程安全的，可以被多个线程并发使用。

## 示例

**忽略换行、空格和制表符**

<!-- doctest java/util/Base64/Base64Job078.java#getMimeDecoder-mime -->
```java
String noisy = "SGVs\r\nbG8g V29y\tbGQ=";
String fromMime = new String(Base64.getMimeDecoder().decode(noisy.getBytes(StandardCharsets.ISO_8859_1)), StandardCharsets.UTF_8);
System.out.println("MIME 解码忽略换行/空格/制表符: " + fromMime);
// => MIME 解码忽略换行/空格/制表符: Hello World
try {
    Base64.getDecoder().decode(noisy.getBytes(StandardCharsets.ISO_8859_1));
} catch (IllegalArgumentException e) {
    System.out.println("基本解码器拒绝: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => 基本解码器拒绝: IllegalArgumentException，消息: Illegal base64 character d
}
```
<!-- /doctest -->

同样的带噪声文本 `SGVs\r\nbG8g V29y\tbGQ=`，MIME 解码器忽略 `\r\n`、空格和 `\t` 后解出 `"Hello World"`；基本解码器遇到 `\r`（十六进制 `0d`）就直接抛出 `IllegalArgumentException`。

## 版本兼容性

{{Compat java.util.Base64#getMimeDecoder}}

## 参见

- {{Jref java.util.Base64#getMimeEncoder}} ：与 MIME 方案配对的编码器
- {{Jref java.util.Base64#getDecoder}} ：严格的基本解码器，拒绝字母表外字符
- {{Jref java.util.Base64#getUrlDecoder}} ：URL 与文件名安全解码器
- {{Jref java.util.Base64#Decoder}} ：解码器类型
- [`Base64`](../index.md) ：这个类型的全部成员
