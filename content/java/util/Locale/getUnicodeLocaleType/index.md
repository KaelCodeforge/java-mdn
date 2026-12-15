---
title: getUnicodeLocaleType()
compat: java.util.Locale#getUnicodeLocaleType
generated: true
---

# getUnicodeLocaleType()

`Locale` 的 `getUnicodeLocaleType` 是实例方法，接收 1 个参数，返回 `String`。

```java
public String getUnicodeLocaleType(String key)
```

> 规范原文：Returns the Unicode locale type associated with the specified Unicode locale key for this locale. Returns the empty string for keys that are defined with no type. Returns null if the key is not defined. Keys are case-insensitive. The key must be two alphanumeric characters ([0-9a-zA-Z]), or an IllegalArgumentException is thrown

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>key</code></dt>
<dd>the Unicode locale key</dd>
</dl>

## 返回值

The Unicode locale type associated with the key, or null if the locale does not define the key

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the key is not well-formed | `IllegalArgumentException` |
| if key is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Locale#getUnicodeLocaleType}}

## 参见

- {{Jref java.util.Locale#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Locale#equals}} —— 同类的方法，放在一起看更清楚
- [`Locale`](../index.md) —— 这个类型的全部成员