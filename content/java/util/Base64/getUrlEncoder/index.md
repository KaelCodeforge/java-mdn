---
title: getUrlEncoder()
compat: java.util.Base64#getUrlEncoder
---

# getUrlEncoder()

```java
public static Base64.Encoder getUrlEncoder()
```

## 描述

返回一个使用 **URL and Filename safe**（URL 与文件名安全）类型 Base64 编码方案进行编码的 `Encoder`。

它使用 RFC 4648 表 2 的字母表：把标准字母表中的 `+` 换成 `-`、`/` 换成 `_`，其余字符相同；按需在末尾补填充字符 `=`，且**不添加任何换行符**。

因为结果只含 URL 和文件名中合法的字符（不再出现 `+`、`/`，也就无需再转义），它适合用于 URL 查询参数、路径片段或文件名。

## 返回值

返回一个使用 URL 与文件名安全方案的 `Base64.Encoder` 实例。返回的编码器是线程安全的，可以被多个线程并发使用。

## 示例

**URL 安全编码：把 `+`、`/` 换成 `-`、`_`**

<!-- doctest java/util/Base64/Base64Job078.java#getUrlEncoder-url -->
```java
byte[] rawUrl = new byte[] {(byte) 0xfb, (byte) 0xff};
System.out.println("URL 安全编码: " + Base64.getUrlEncoder().encodeToString(rawUrl));
// => URL 安全编码: -_8=
System.out.println("对照基本编码: " + Base64.getEncoder().encodeToString(rawUrl));
// => 对照基本编码: +/8=
String urlOut = Base64.getUrlEncoder().encodeToString(rawUrl);
System.out.println("不含换行: " + (urlOut.indexOf('\r') < 0 && urlOut.indexOf('\n') < 0));
// => 不含换行: true
```
<!-- /doctest -->

字节 `{0xfb, 0xff}` 在基本方案下是 `+/8=`，用 URL 安全编码器得到 `-_8=`，输出中不含换行。

## 版本兼容性

{{Compat java.util.Base64#getUrlEncoder}}

## 参见

- {{Jref java.util.Base64#getUrlDecoder}} ：与它配对的 URL 安全解码器
- {{Jref java.util.Base64#getEncoder}} ：标准字母表的基本编码器
- {{Jref java.util.Base64#getMimeEncoder}} ：MIME 编码器
- {{Jref java.util.Base64#Encoder}} ：编码器类型
- [`Base64`](../index.md) ：这个类型的全部成员
