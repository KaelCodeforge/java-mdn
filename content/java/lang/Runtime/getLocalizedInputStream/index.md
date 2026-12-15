---
title: getLocalizedInputStream()
compat: java.lang.Runtime#getLocalizedInputStream
generated: true
---

# getLocalizedInputStream()

`Runtime` 的 `getLocalizedInputStream` 是实例方法，接收 1 个参数，返回 `InputStream`。

```java
public InputStream getLocalizedInputStream(java.io.InputStream inputStream)
```

> 规范原文：Creates a localized version of an input stream. This method takes an InputStream and returns an InputStream equivalent to the argument in all respects except that it is localized: as characters in the local character set are read from the stream, they are automatically converted from the local character set to Unicode. If the argument is already a localized stream, it may be returned as the result

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>inputStream</code></dt>
<dd>InputStream to localize</dd>
</dl>

## 返回值

a localized input stream

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Runtime#getLocalizedInputStream}}

## 参见

- {{Jref java.lang.Runtime#addShutdownHook}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Runtime#availableProcessors}} —— 同类的方法，放在一起看更清楚
- [`Runtime`](../index.md) —— 这个类型的全部成员