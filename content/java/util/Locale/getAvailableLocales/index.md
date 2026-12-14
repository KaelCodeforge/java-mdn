---
title: getAvailableLocales()
compat: java.util.Locale#getAvailableLocales
generated: true
---

# getAvailableLocales()

`Locale` 的 `getAvailableLocales` 是静态方法，不接收参数，返回 `Locale[]`。

```java
public static Locale[] getAvailableLocales()
```

> 规范原文：Returns an array of all installed locales. The returned array represents the union of locales supported by the Java runtime environment and by installed LocaleServiceProvider implementations. It must contain at least a Locale instance equal to Locale.US

## 返回值

An array of installed locales

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Locale#getAvailableLocales}}

## 参见

- {{Jref java.util.Locale#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Locale#equals}} —— 同类的方法，放在一起看更清楚
- [`Locale`](../index.md) —— 这个类型的全部成员