---
title: Encoder
compat: java.util.Base64#Encoder
---

# Encoder

`Base64.Encoder` 是 Base64 方案的**编码器**：把字节数据编码成 Base64 文本或字节数组。它不能直接 `new`，要通过 `Base64` 的静态工厂方法获取。

## 语法

```java
public static class Encoder
```

## 描述

这个类实现了按 RFC 4648 与 RFC 2045 所述 Base64 编码方案编码字节数据的功能。它的构造器是私有的，只能通过下面三个工厂方法拿到实例：

| 获取方法 | 编码规则 |
|---|---|
| {{Jref java.util.Base64#getEncoder}} | Basic：标准字母表 `A`–`Z a`–`z 0`–`9 + /`，按需补 `=`，不折行 |
| {{Jref java.util.Base64#getUrlEncoder}} | URL and Filename safe：把 `+`、`/` 换成 `-`、`_`，不折行 |
| {{Jref java.util.Base64#getMimeEncoder}} | MIME：按指定行长度折行，默认 76 字符一行、CRLF 分隔，末尾不追加分隔符 |

**线程安全**：`Encoder` 的实例可以被多个线程并发安全地使用，通常获取一次后在多处复用。

**空参数**：除非另有说明，向这个类的方法传入 `null` 参数都会抛出 `NullPointerException`。

它提供的编码入口包括：`encode(byte[] src)` 返回新分配的编码后字节数组；`encode(byte[] src, byte[] dst)` 把结果写入调用方给定的数组（空间不足时一个字节都不写并抛出 `IllegalArgumentException`，返回值为实际写入的字节数）；`encodeToString(byte[] src)` 先把输入编成字节，再按 ISO-8859-1 字符集构造成字符串（效果等同 `new String(encode(src), StandardCharsets.ISO_8859_1)`）；此外还有面向 `ByteBuffer` 的 `encode` 重载和 `wrap(OutputStream)`。实例方法 `withoutPadding()` 返回一个去掉末尾 `=` 填充的编码器，`wrap(OutputStream, int)` 则按指定行长包装输出流。

## 示例

**编码到新数组、`encodeToString`、写入给定数组与空间不足**

<!-- doctest java/util/Base64/Base64Job078.java#Encoder-nested -->
```java
Base64.Encoder basicEncoder = Base64.getEncoder();
byte[] hi = "Hi".getBytes(StandardCharsets.UTF_8);
byte[] encodedHi = basicEncoder.encode(hi);
System.out.println("encode(byte[]) 返回新数组: " + new String(encodedHi, StandardCharsets.ISO_8859_1));
// => encode(byte[]) 返回新数组: SGk=
System.out.println("encodeToString: " + basicEncoder.encodeToString(hi));
// => encodeToString: SGk=
byte[] dst = new byte[8];
int written = basicEncoder.encode(hi, dst);
System.out.println("encode(src, dst) 返回写入字节数: " + written + "，数组其余字节为 0: " + dst[7]);
// => encode(src, dst) 返回写入字节数: 4，数组其余字节为 0: 0
try {
    basicEncoder.encode(hi, new byte[2]);
} catch (IllegalArgumentException e) {
    System.out.println("dst 空间不足抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => dst 空间不足抛: IllegalArgumentException，消息: Output byte array is too small for encoding all input bytes
}
System.out.println("withoutPadding: " + basicEncoder.withoutPadding().encodeToString(hi));
// => withoutPadding: SGk
```
<!-- /doctest -->

`encode(byte[])` 每次都分配新数组；`encodeToString(byte[])` 直接得到字符串；`encode(src, dst)` 把 4 个编码字节写入调用方的 8 字节数组并返回 4，dst 只有 2 字节时抛出 `IllegalArgumentException`（消息 `Output byte array is too small for encoding all input bytes`）；`withoutPadding()` 得到的编码器对 `"Hi"` 输出 `SGk`，不再补 `=`。

## 版本兼容性

{{Compat java.util.Base64#Encoder}}

## 参见

- [`Base64.Decoder`](../Decoder/index.md) ：与它配对的解码器
- {{Jref java.util.Base64#getEncoder}} ：获取 Basic 编码器
- {{Jref java.util.Base64#getUrlEncoder}} ：获取 URL 安全编码器
- {{Jref java.util.Base64#getMimeEncoder}} ：获取 MIME 编码器
- [`Base64`](../index.md) ：这个类型的全部成员
