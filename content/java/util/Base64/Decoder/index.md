---
title: Decoder
compat: java.util.Base64#Decoder
---

# Decoder

`Base64.Decoder` 是 Base64 方案的**解码器**：把 Base64 编码的字节数据还原成原始字节。它不能直接 `new`，要通过 `Base64` 的静态工厂方法获取。

## 语法

```java
public static class Decoder
```

## 描述

这个类实现了按 RFC 4648 与 RFC 2045 所述 Base64 编码方案解码字节数据的功能。不能继承或构造它（构造器是私有的），只能通过下面三个工厂方法之一拿到实例：

| 获取方法 | 解码规则 |
|---|---|
| {{Jref java.util.Base64#getDecoder}} | Basic：只接受标准字母表与 `=`，字母表外字符即报错 |
| {{Jref java.util.Base64#getUrlDecoder}} | URL and Filename safe：字母表为 `-`、`_` 版本，拒绝 `+`、`/` |
| {{Jref java.util.Base64#getMimeDecoder}} | MIME：忽略行分隔符和其他字母表外字符 |

**填充规则**：填充字符 `'='` 会被接受并解释为编码数据的结束，但并非必需。如果编码数据的最后一个单元只有两个或三个 Base64 字符（没有相应的填充字符），解码时会当作后面补了填充来处理。如果最后一个单元里出现了填充字符，那么填充字符的数量必须正确，否则解码时抛出 `IllegalArgumentException`（从 Base64 流读取时则是 `IOException`）。

**线程安全**：`Decoder` 的实例可以被多个线程并发安全地使用，通常获取一次后在多处复用。

**空参数**：除非另有说明，向这个类的方法传入 `null` 参数都会抛出 `NullPointerException`。

它提供的解码入口包括：`decode(byte[] src)` 返回新分配的字节数组；`decode(byte[] src, byte[] dst)` 写入调用方给定的输出数组；`decode(ByteBuffer src)`；以及 `wrap(InputStream is)` 返回一个按 Base64 实时解码输入流的 `InputStream`。

## 示例

**三个工厂方法返回的解码器，以及填充与非法输入**

<!-- doctest java/util/Base64/Base64Job078.java#Decoder-nested -->
```java
Base64.Decoder basicDecoder = Base64.getDecoder();
Base64.Decoder urlNested = Base64.getUrlDecoder();
Base64.Decoder mimeNested = Base64.getMimeDecoder();
System.out.println("basic 解码: " + new String(basicDecoder.decode("SGVsbG8=".getBytes(StandardCharsets.ISO_8859_1)), StandardCharsets.UTF_8));
// => basic 解码: Hello
byte[] urlBytes = urlNested.decode("-_8=".getBytes(StandardCharsets.ISO_8859_1));
System.out.println("url 解码字节: " + (urlBytes[0] & 0xff) + ", " + (urlBytes[1] & 0xff));
// => url 解码字节: 251, 255
System.out.println("mime 解码: " + new String(mimeNested.decode("SGVs\r\nbG8gV29ybGQ=".getBytes(StandardCharsets.ISO_8859_1)), StandardCharsets.UTF_8));
// => mime 解码: Hello World
System.out.println("省略填充仍可解码: " + new String(basicDecoder.decode("SGVsbG8".getBytes(StandardCharsets.ISO_8859_1)), StandardCharsets.UTF_8));
// => 省略填充仍可解码: Hello
try {
    basicDecoder.decode("SGVsbG8==".getBytes(StandardCharsets.ISO_8859_1));
} catch (IllegalArgumentException e) {
    System.out.println("填充字符数不对抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => 填充字符数不对抛: IllegalArgumentException，消息: Input byte array has incorrect ending byte at 8
}
```
<!-- /doctest -->

三个解码器分别来自 `getDecoder`、`getUrlDecoder` 和 `getMimeDecoder`。基本解码器可以解 `SGVsbG8=` 与省略填充的 `SGVsbG8`；但多补一个 `=` 写成 `SGVsbG8==` 时，会因为最后一个单元填充字符数量不对而抛出 `IllegalArgumentException`（消息 `Input byte array has incorrect ending byte at 8`）。

## 版本兼容性

{{Compat java.util.Base64#Decoder}}

## 参见

- [`Base64.Encoder`](../Encoder/index.md) ：与它配对的编码器
- {{Jref java.util.Base64#getDecoder}} ：获取 Basic 解码器
- {{Jref java.util.Base64#getUrlDecoder}} ：获取 URL 安全解码器
- {{Jref java.util.Base64#getMimeDecoder}} ：获取 MIME 解码器
- [`Base64`](../index.md) ：这个类型的全部成员
