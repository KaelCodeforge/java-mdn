---
title: toLanguageTag()
compat: java.util.Locale#toLanguageTag
generated: true
---

# toLanguageTag()

`Locale` 的 `toLanguageTag` 是实例方法，不接收参数，返回 `String`。

```java
public String toLanguageTag()
```

> 规范原文：Returns a well-formed IETF BCP 47 language tag representing this locale. If this Locale has a language, country, or variant that does not satisfy the IETF BCP 47 language tag syntax requirements, this method handles these fields as described below: Language: If language is empty, or not &lt;a href="#def_language" &gt;well-formed&lt;/a&gt; (for example "a" or "e2"), it will be emitted as "und" (Und…

## 返回值

a BCP47 language tag representing the locale

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Locale#toLanguageTag}}

## 参见

- {{Jref java.util.Locale#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Locale#equals}} —— 同类的方法，放在一起看更清楚
- [`Locale`](../index.md) —— 这个类型的全部成员