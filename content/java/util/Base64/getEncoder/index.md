---
title: getEncoder()
compat: java.util.Base64#getEncoder
---

# getEncoder()

```java
public static Base64.Encoder getEncoder()
```

## 描述

返回一个使用 **Basic** 类型 Base64 编码方案进行编码的 `Encoder`。

它使用 RFC 4648 与 RFC 2045 表 1 的标准字母表（`A`–`Z`、`a`–`z`、`0`–`9`、`+`、`/`），按需在末尾补填充字符 `=`，且**不添加任何换行符**。

这是最常用的编码器，用于生成标准 Base64 文本（例如放入 JSON 字段、配置项等）；如果结果要放进 URL 或文件名，改用 [`getUrlEncoder`](../getUrlEncoder/index.md)，需要按 76 字符折行的 MIME 输出则用 [`getMimeEncoder`](../getMimeEncoder/index.md)。

## 返回值

返回一个使用基本（Basic）方案的 `Base64.Encoder` 实例。返回的编码器是线程安全的，可以被多个线程并发使用。

## 示例

**基本编码：补 `=` 填充、不加换行**

<!-- doctest java/util/Base64/Base64Job078.java#getEncoder-basic -->
```java
Base64.Encoder encoder = Base64.getEncoder();
System.out.println("encodeToString(Hello) = " + encoder.encodeToString("Hello".getBytes(StandardCharsets.UTF_8)));
// => encodeToString(Hello) = SGVsbG8=
byte[] encoded = encoder.encode("你好".getBytes(StandardCharsets.UTF_8));
System.out.println("encode(byte[]) 长度 = " + encoded.length + "，内容 = " + new String(encoded, StandardCharsets.ISO_8859_1));
// => encode(byte[]) 长度 = 8，内容 = 5L2g5aW9
byte[] sixtyB = new byte[60];
Arrays.fill(sixtyB, (byte) 'A');
String noBreak = encoder.encodeToString(sixtyB);
System.out.println("长输入也不加换行: " + (noBreak.indexOf('\r') < 0 && noBreak.indexOf('\n') < 0) + "，长度 " + noBreak.length());
// => 长输入也不加换行: true，长度 80
```
<!-- /doctest -->

`"Hello"` 的 5 个字节编码为 8 个字符 `SGVsbG8=`；中文 `"你好"` 的 UTF-8 字节编码结果不含换行。即使输入长达 60 字节，编码器也不会插入行分隔符。

## 版本兼容性

{{Compat java.util.Base64#getEncoder}}

## 参见

- {{Jref java.util.Base64#getDecoder}} ：与它配对的 Basic 解码器
- {{Jref java.util.Base64#getUrlEncoder}} ：URL 与文件名安全方案的编码器
- {{Jref java.util.Base64#getMimeEncoder}} ：按行折行的 MIME 编码器
- {{Jref java.util.Base64#Encoder}} ：编码器类型
- [`Base64`](../index.md) ：这个类型的全部成员
