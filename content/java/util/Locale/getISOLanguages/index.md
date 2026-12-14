---
title: getISOLanguages()
compat: java.util.Locale#getISOLanguages
generated: true
---

# getISOLanguages()

`Locale` 的 `getISOLanguages` 是静态方法，不接收参数，返回 `String[]`。

```java
public static String[] getISOLanguages()
```

> 规范原文：Returns a list of all 2-letter language codes defined in ISO 639. Can be used to create Locales. Note: &lt;ul&gt; &lt;li&gt;ISO 639 is not a stable standard some languages' codes have changed. The list this function returns includes both the new and the old codes for the languages whose codes have changed. &lt;li&gt;The Locale class also supports language codes up to 8 characters in length. Theref…

## 返回值

Am array of ISO 639 two-letter language codes

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Locale#getISOLanguages}}

## 参见

- {{Jref java.util.Locale#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Locale#equals}} —— 同类的方法，放在一起看更清楚
- [`Locale`](../index.md) —— 这个类型的全部成员