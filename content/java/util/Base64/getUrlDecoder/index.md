---
title: getUrlDecoder()
compat: java.util.Base64#getUrlDecoder
generated: true
---

# getUrlDecoder()

`Base64` 的 `getUrlDecoder` 是静态方法，不接收参数，返回 `Base64.Decoder`。

```java
public static Base64.Decoder getUrlDecoder()
```

> 规范原文：Returns a Decoder that decodes using the &lt;a href="#url"&gt;URL and Filename safe&lt;/a&gt; type base64 encoding scheme

## 返回值

A Base64 decoder

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Base64#getUrlDecoder}}

## 参见

- {{Jref java.util.Base64#getDecoder}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Base64#getEncoder}} —— 同类的方法，放在一起看更清楚
- [`Base64`](../index.md) —— 这个类型的全部成员