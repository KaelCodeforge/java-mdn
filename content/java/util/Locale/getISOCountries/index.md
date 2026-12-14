---
title: getISOCountries()
compat: java.util.Locale#getISOCountries
generated: true
---

# getISOCountries()

`Locale` 的 `getISOCountries` 是静态方法，不接收参数，返回 `String[]`。

```java
public static String[] getISOCountries()
```

> 规范原文：Returns a list of all 2-letter country codes defined in ISO 3166. Can be used to create Locales. Note: The Locale class also supports other codes for country (region), such as 3-letter numeric UN M.49 area codes. Therefore, the list returned by this method does not contain ALL valid codes that can be used to create Locales

## 返回值

An array of ISO 3166 two-letter country codes

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Locale#getISOCountries}}

## 参见

- {{Jref java.util.Locale#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Locale#equals}} —— 同类的方法，放在一起看更清楚
- [`Locale`](../index.md) —— 这个类型的全部成员