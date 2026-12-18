---
title: toString()
compat: java.util.Locale#toString
generated: true
---

# toString()

`Locale` 的 `toString` 是实例方法，不接收参数，返回 `String`。

```java
public final String toString()
```

> 规范原文：Returns a string representation of this Locale object, consisting of language, country, variant, script, and extensions as below: &lt;blockquote&gt; language + "_" + country + "_" + (variant + "_#" | "#") + script + "-" + extensions &lt;/blockquote&gt; Language is always lower case, country is always upper case, script is always title case, and extensions are always lower case. Extensions and priv…

## 返回值

A string representation of the Locale, for debugging

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Locale#toString}}

## 参见

- {{Jref java.util.Locale#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Locale#equals}} —— 同类的方法，放在一起看更清楚
- [`Locale`](../index.md) —— 这个类型的全部成员