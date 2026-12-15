---
title: getLocalizedOutputStream()
compat: java.lang.Runtime#getLocalizedOutputStream
generated: true
---

# getLocalizedOutputStream()

`Runtime` 的 `getLocalizedOutputStream` 是实例方法，接收 1 个参数，返回 `OutputStream`。

```java
public OutputStream getLocalizedOutputStream(java.io.OutputStream outputStream)
```

> 规范原文：Creates a localized version of an output stream. This method takes an OutputStream and returns an OutputStream equivalent to the argument in all respects except that it is localized: as Unicode characters are written to the stream, they are automatically converted to the local character set. If the argument is already a localized stream, it may be returned as the result

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>outputStream</code></dt>
<dd>OutputStream to localize</dd>
</dl>

## 返回值

a localized output stream

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Runtime#getLocalizedOutputStream}}

## 参见

- {{Jref java.lang.Runtime#addShutdownHook}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Runtime#availableProcessors}} —— 同类的方法，放在一起看更清楚
- [`Runtime`](../index.md) —— 这个类型的全部成员