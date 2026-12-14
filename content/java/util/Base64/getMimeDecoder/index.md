---
title: getMimeDecoder()
compat: java.util.Base64#getMimeDecoder
generated: true
---

# getMimeDecoder()

`Base64` 的 `getMimeDecoder` 是静态方法，不接收参数，返回 `Base64.Decoder`。

```java
public static Base64.Decoder getMimeDecoder()
```

> 规范原文：Returns a Decoder that decodes using the &lt;a href="#mime"&gt;MIME&lt;/a&gt; type base64 decoding scheme

## 返回值

A Base64 decoder

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Base64#getMimeDecoder}}

## 参见

- {{Jref java.util.Base64#getDecoder}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Base64#getEncoder}} —— 同类的方法，放在一起看更清楚
- [`Base64`](../index.md) —— 这个类型的全部成员