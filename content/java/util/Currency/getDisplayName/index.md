---
title: getDisplayName()
compat: java.util.Currency#getDisplayName
generated: true
---

# getDisplayName()

`Currency` 的 `getDisplayName` 是实例方法，不接收参数，返回 `String`，共 2 个重载。

```java
public String getDisplayName()
public String getDisplayName(java.util.Locale locale)
```

> 规范原文：Gets the name that is suitable for displaying this currency for the default DISPLAY locale. If there is no suitable display name found for the default locale, the ISO 4217 currency code is returned. This is equivalent to calling getDisplayName(Locale.getDefault(Locale.Category.DISPLAY))

> 其余重载：Gets the name that is suitable for displaying this currency for the specified locale. If there is no suitable display name found for the specified locale, the ISO 4217 currency code is returned

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>locale</code></dt>
<dd>the locale for which a display name for this currency is needed</dd>
</dl>

## 返回值

- the display name of this currency for the default DISPLAY locale
- the display name of this currency for the specified locale

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Currency#getDisplayName, java.util.Currency#getDisplayName-Locale}}

## 参见

- {{Jref java.util.Currency#getAvailableCurrencies}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Currency#getCurrencyCode}} —— 同类的方法，放在一起看更清楚
- [`Currency`](../index.md) —— 这个类型的全部成员