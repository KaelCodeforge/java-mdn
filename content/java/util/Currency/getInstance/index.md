---
title: getInstance()
compat: java.util.Currency#getInstance
generated: true
---

# getInstance()

`Currency` 的 `getInstance` 是静态方法，接收 1 个参数，返回 `Currency`，共 2 个重载。

```java
public static Currency getInstance(java.util.Locale locale)
public static Currency getInstance(String currencyCode)
```

> 规范原文：Returns the Currency instance for the country of the given locale. The language and variant components of the locale are ignored. The result may vary over time, as countries change their currencies. For example, for the original member countries of the European Monetary Union, the method returns the old national currencies until December 31, 2001, and the Euro from January 1, 2002, local time of t…

> 其余重载：Returns the Currency instance for the given currency code

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>locale</code></dt>
<dd>the locale for whose country a Currency instance is needed</dd>
<dt><code>currencyCode</code></dt>
<dd>the ISO 4217 code of the currency</dd>
</dl>

## 返回值

- the Currency instance for the country of the given locale, or null
- the Currency instance for the given currency code

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Currency#getInstance-Locale, java.util.Currency#getInstance-String}}

## 参见

- {{Jref java.util.Currency#getAvailableCurrencies}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Currency#getCurrencyCode}} —— 同类的方法，放在一起看更清楚
- [`Currency`](../index.md) —— 这个类型的全部成员