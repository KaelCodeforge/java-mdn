---
title: getSymbol()
compat: java.util.Currency#getSymbol
generated: true
---

# getSymbol()

`Currency` 的 `getSymbol` 是实例方法，不接收参数，返回 `String`，共 2 个重载。

```java
public String getSymbol()
public String getSymbol(java.util.Locale locale)
```

> 规范原文：Gets the symbol of this currency for the default DISPLAY locale. For example, for the US Dollar, the symbol is "$" if the default locale is the US, while for other locales it may be "US$". If no symbol can be determined, the ISO 4217 currency code is returned. This is equivalent to calling getSymbol(Locale.getDefault(Locale.Category.DISPLAY))

> 其余重载：Gets the symbol of this currency for the specified locale. For example, for the US Dollar, the symbol is "$" if the specified locale is the US, while for other locales it may be "US$". If no symbol can be determined, the ISO 4217 currency code is returned

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>locale</code></dt>
<dd>the locale for which a display name for this currency is needed</dd>
</dl>

## 返回值

- the symbol of this currency for the default DISPLAY locale
- the symbol of this currency for the specified locale

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Currency#getSymbol, java.util.Currency#getSymbol-Locale}}

## 参见

- {{Jref java.util.Currency#getAvailableCurrencies}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Currency#getCurrencyCode}} —— 同类的方法，放在一起看更清楚
- [`Currency`](../index.md) —— 这个类型的全部成员