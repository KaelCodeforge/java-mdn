---
title: getISO3Country()
compat: java.util.Locale#getISO3Country
generated: true
---

# getISO3Country()

`Locale` 的 `getISO3Country` 是实例方法，不接收参数，返回 `String`。

```java
public String getISO3Country()
```

> 规范原文：Returns a three-letter abbreviation for this locale's country. If the country matches an ISO 3166-1 alpha-2 code, the corresponding ISO 3166-1 alpha-3 uppercase code is returned. If the locale doesn't specify a country, this will be the empty string. The ISO 3166-1 codes can be found on-line

## 返回值

A three-letter abbreviation of this locale's country

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Locale#getISO3Country}}

## 参见

- {{Jref java.util.Locale#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Locale#equals}} —— 同类的方法，放在一起看更清楚
- [`Locale`](../index.md) —— 这个类型的全部成员