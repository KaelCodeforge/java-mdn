---
title: getDecoder()
compat: java.util.Base64#getDecoder
---

# getDecoder()

```java
public static Base64.Decoder getDecoder()
```

## 描述

返回一个使用 **Basic** 类型 Base64 编码方案进行解码的 `Decoder`。

它接受标准 Base64 字母表（`A`–`Z`、`a`–`z`、`0`–`9`、`+`、`/`）和填充字符 `=`；遇到字母表之外的任何字符（包括换行、空格等空白字符）都会拒绝并抛出 `IllegalArgumentException`。

按 `Decoder` 的通用规则，末尾的填充字符 `=` 可以省略；但一旦出现填充字符，就必须有正确数量的填充。带有行分隔符或空格的 MIME 文本应改用 [`getMimeDecoder`](../getMimeDecoder/index.md)，URL 安全编码的结果应改用 [`getUrlDecoder`](../getUrlDecoder/index.md)。

## 返回值

返回一个使用基本（Basic）方案的 `Base64.Decoder` 实例。返回的解码器是线程安全的，可以被多个线程并发使用。

## 示例

**基本解码、省略填充与非法输入**

<!-- doctest java/util/Base64/Base64Job078.java#getDecoder-basic -->
```java
Base64.Decoder decoder = Base64.getDecoder();
System.out.println("解码 SGVsbG8=: " + new String(decoder.decode("SGVsbG8=".getBytes(StandardCharsets.ISO_8859_1)), StandardCharsets.UTF_8));
// => 解码 SGVsbG8=: Hello
System.out.println("省略填充 SGVsbG8 也能解码: " + new String(decoder.decode("SGVsbG8".getBytes(StandardCharsets.ISO_8859_1)), StandardCharsets.UTF_8));
// => 省略填充 SGVsbG8 也能解码: Hello
try {
    decoder.decode("SGVsbG8!".getBytes(StandardCharsets.ISO_8859_1));
} catch (IllegalArgumentException e) {
    System.out.println("字母表外字符抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => 字母表外字符抛: IllegalArgumentException，消息: Illegal base64 character 21
}
try {
    decoder.decode("S".getBytes(StandardCharsets.ISO_8859_1));
} catch (IllegalArgumentException e) {
    System.out.println("只剩 1 个字符抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => 只剩 1 个字符抛: IllegalArgumentException，消息: Input byte[] should at least have 2 bytes for base64 bytes
}
```
<!-- /doctest -->

`SGVsbG8=` 解出 `"Hello"`；省略末尾的 `=` 写成 `SGVsbG8` 也能解出同样结果。出现 `!` 这样的字母表外字符，或只剩一个字符 `S` 不足以组成一组时，抛出 `IllegalArgumentException`。

## 版本兼容性

{{Compat java.util.Base64#getDecoder}}

## 参见

- {{Jref java.util.Base64#getEncoder}} ：与它配对的 Basic 编码器
- {{Jref java.util.Base64#getUrlDecoder}} ：URL 与文件名安全方案解码器
- {{Jref java.util.Base64#getMimeDecoder}} ：忽略换行与字母表外字符的 MIME 解码器
- {{Jref java.util.Base64#Decoder}} ：解码器类型
- [`Base64`](../index.md) ：这个类型的全部成员
