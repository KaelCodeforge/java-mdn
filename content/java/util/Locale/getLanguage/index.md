---
title: getLanguage()
compat: java.util.Locale#getLanguage
generated: true
---

# getLanguage()

`Locale` 的 `getLanguage` 是实例方法，不接收参数，返回 `String`。

```java
public String getLanguage()
```

> 规范原文：Returns the language code of this Locale. Note: ISO 639 is not a stable standard some languages' codes have changed. Locale's constructor recognizes both the new and the old codes for the languages whose codes have changed, but this function always returns the old code. If you want to check for a specific language whose code has changed, don't do &lt;pre&gt; if (locale.getLanguage().equals("he"))…

## 返回值

The language code, or the empty string if none is defined

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Locale#getLanguage}}

## 参见

- {{Jref java.util.Locale#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Locale#equals}} —— 同类的方法，放在一起看更清楚
- [`Locale`](../index.md) —— 这个类型的全部成员