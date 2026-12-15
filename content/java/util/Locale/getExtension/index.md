---
title: getExtension()
compat: java.util.Locale#getExtension
generated: true
---

# getExtension()

`Locale` 的 `getExtension` 是实例方法，接收 1 个参数，返回 `String`。

```java
public String getExtension(char key)
```

> 规范原文：Returns the extension (or private use) value associated with the specified key, or null if there is no extension associated with the key. To be well-formed, the key must be one of [0-9A-Za-z]. Keys are case-insensitive, so for example 'z' and 'Z' represent the same extension

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>key</code></dt>
<dd>the extension key</dd>
</dl>

## 返回值

The extension, or null if this locale defines no extension for the specified key

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if key is not well-formed | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Locale#getExtension}}

## 参见

- {{Jref java.util.Locale#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Locale#equals}} —— 同类的方法，放在一起看更清楚
- [`Locale`](../index.md) —— 这个类型的全部成员