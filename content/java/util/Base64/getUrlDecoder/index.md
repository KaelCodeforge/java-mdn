---
title: getUrlDecoder()
compat: java.util.Base64#getUrlDecoder
---

# getUrlDecoder()

```java
public static Base64.Decoder getUrlDecoder()
```

## 描述

返回一个使用 **URL and Filename safe**（URL 与文件名安全）类型 Base64 编码方案进行解码的 `Decoder`。

它接受该方案的字母表（字母、数字以及 `-`、`_`）和填充字符 `=`；标准字母表中的 `+` 和 `/` 不属于这个字母表，遇到时会被拒绝并抛出 `IllegalArgumentException`。

与基本解码器一样，末尾的填充字符 `=` 可以省略，但只要出现了填充，就必须有正确数量的填充字符。

## 返回值

返回一个使用 URL 与文件名安全方案的 `Base64.Decoder` 实例。返回的解码器是线程安全的，可以被多个线程并发使用。

## 示例

**URL 安全解码与拒绝标准字母表符号**

<!-- doctest java/util/Base64/Base64Job078.java#getUrlDecoder-url -->
```java
Base64.Decoder urlDecoder = Base64.getUrlDecoder();
byte[] rawDecoded = urlDecoder.decode("-_8=".getBytes(StandardCharsets.ISO_8859_1));
System.out.println("url 解码字节: " + (rawDecoded[0] & 0xff) + ", " + (rawDecoded[1] & 0xff));
// => url 解码字节: 251, 255
System.out.println("URL 解码 Hello: " + new String(urlDecoder.decode("SGVsbG8=".getBytes(StandardCharsets.ISO_8859_1)), StandardCharsets.UTF_8));
// => URL 解码 Hello: Hello
try {
    urlDecoder.decode("+/8=".getBytes(StandardCharsets.ISO_8859_1));
} catch (IllegalArgumentException e) {
    System.out.println("URL 解码器拒绝 + 和 /: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => URL 解码器拒绝 + 和 /: IllegalArgumentException，消息: Illegal base64 character 2b
}
```
<!-- /doctest -->

`-_8=` 解码得到字节 `251, 255`，与编码前的 `{0xfb, 0xff}` 一致；把它写成基本方案的 `+/8=` 交给 URL 安全解码器，会因为 `+` 不在字母表中而抛出 `IllegalArgumentException`。

## 版本兼容性

{{Compat java.util.Base64#getUrlDecoder}}

## 参见

- {{Jref java.util.Base64#getUrlEncoder}} ：与它配对的 URL 安全编码器
- {{Jref java.util.Base64#getDecoder}} ：标准字母表的基本解码器
- {{Jref java.util.Base64#getMimeDecoder}} ：MIME 解码器
- {{Jref java.util.Base64#Decoder}} ：解码器类型
- [`Base64`](../index.md) ：这个类型的全部成员
