---
title: Base64
compat: java.util.Base64
---

# Base64

**`Base64`** 是 Base64 编解码器的工厂类：全部是静态方法，用来获取三种 Base64 方案（Basic、URL and Filename safe、MIME）的编码器和解码器。

## 描述

这个类只包含用于获取 Base64 编码方案的编码器（[`Base64.Encoder`](./Encoder/index.md)）和解码器（[`Base64.Decoder`](./Decoder/index.md)）的静态方法。它的实现支持下列几种 Base64 类型，规范见 RFC 4648 与 RFC 2045：

```java
public class Base64
```

| 方案 | 字母表与换行规则 | 解码器对字母表外字符的处理 |
|---|---|---|
| **Basic**（基本） | 使用 RFC 4648 与 RFC 2045 表 1 的「The Base64 Alphabet」：`A`–`Z`、`a`–`z`、`0`–`9`、`+`、`/`，填充字符 `=`。编码器不添加任何换行符（行分隔符）。 | 拒绝含有 Base64 字母表以外字符的数据。 |
| **URL and Filename safe**（URL 与文件名安全） | 使用 RFC 4648 表 2 的「URL and Filename safe Base64 Alphabet」：把 `+`、`/` 换成 `-`、`_`，其余与基本方案相同。编码器不添加任何换行符。 | 拒绝含有该字母表以外字符的数据。 |
| **MIME** | 使用 RFC 2045 表 1 的「The Base64 Alphabet」。编码输出的每一行不得超过 76 个字符，行分隔符是回车 `'\r'` 紧跟换行 `'\n'`（即 CRLF）；编码输出的末尾不追加行分隔符。 | 解码时忽略所有行分隔符以及字母表之外的其他字符。 |

> 除非另有说明，向这个类的任何方法传入 `null` 参数都会抛出 `NullPointerException`。

获取方式按方案各有一对编码器与解码器：

| 方案 | 获取编码器 | 获取解码器 |
|---|---|---|
| Basic | {{Jref java.util.Base64#getEncoder}} | {{Jref java.util.Base64#getDecoder}} |
| URL and Filename safe | {{Jref java.util.Base64#getUrlEncoder}} | {{Jref java.util.Base64#getUrlDecoder}} |
| MIME | {{Jref java.util.Base64#getMimeEncoder}}（可指定行长与分隔符） | {{Jref java.util.Base64#getMimeDecoder}} |

编码器和解码器实例都是**线程安全**的，可以被多个线程同时使用，通常获取一次后复用即可。要自定义填充（例如去掉末尾的 `=`）或自定义行折行，使用 `Encoder` 上的对应方法。

## 示例

**三种方案一眼对照**

<!-- doctest java/util/Base64/Base64Job078.java#class-overview -->
```java
String text = "Hello, Base64!";
String basic = Base64.getEncoder().encodeToString(text.getBytes(StandardCharsets.UTF_8));
System.out.println("基本编码: " + basic);
// => 基本编码: SGVsbG8sIEJhc2U2NCE=
System.out.println("基本解码: " + new String(Base64.getDecoder().decode(basic), StandardCharsets.UTF_8));
// => 基本解码: Hello, Base64!
byte[] raw = new byte[] {(byte) 0xfb, (byte) 0xff};
System.out.println("基本(含 + /): " + Base64.getEncoder().encodeToString(raw));
// => 基本(含 + /): +/8=
System.out.println("URL 安全(换成 - _): " + Base64.getUrlEncoder().encodeToString(raw));
// => URL 安全(换成 - _): -_8=
byte[] sixtyA = new byte[60];
Arrays.fill(sixtyA, (byte) 'A');
System.out.println("MIME(带换行): " + Base64.getMimeEncoder().encodeToString(sixtyA).replace("\r\n", "\\r\\n"));
// => MIME(带换行): QUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFB\r\nQUFB
```
<!-- /doctest -->

同一组字节 `{0xfb, 0xff}` 在基本方案里编成 `+/8=`，在 URL 安全方案里换成 `-_8=`；MIME 方案则把超过 76 个字符的输出用 CRLF 折行，且末尾没有多余的分隔符。

{{Members java.util.Base64}}

## 版本兼容性

{{Compat java.util.Base64}}

{{MemberCompat java.util.Base64}}

## 参见

- [`java.util`](../index.md) ：本包全部类型
- [`Base64.Encoder`](./Encoder/index.md) ：把字节数据编码为 Base64 的类
- [`Base64.Decoder`](./Decoder/index.md) ：把 Base64 数据解码为字节的类
