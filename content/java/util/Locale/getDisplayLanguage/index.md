---
title: getDisplayLanguage()
compat: java.util.Locale#getDisplayLanguage
generated: true
---

# getDisplayLanguage()

`Locale` 的 `getDisplayLanguage` 是实例方法，不接收参数，返回 `String`，共 2 个重载。

```java
public String getDisplayLanguage()
public String getDisplayLanguage(java.util.Locale inLocale)
```

> 规范原文：Returns a name for the locale's language that is appropriate for display to the user. If possible, the name returned will be localized for the default DISPLAY locale. For example, if the locale is fr_FR and the default DISPLAY locale is en_US, getDisplayLanguage() will return "French"; if the locale is en_US and the default DISPLAY locale is fr_FR, getDisplayLanguage() will return "anglais". If th…

> 其余重载：Returns a name for the locale's language that is appropriate for display to the user. If possible, the name returned will be localized according to inLocale. For example, if the locale is fr_FR and inLocale is en_US, getDisplayLanguage() will return "French"; if the locale is en_US and inLocale is f…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>inLocale</code></dt>
<dd>The locale for which to retrieve the display language</dd>
</dl>

## 返回值

- The name of the display language
- The name of the display language appropriate to the given locale

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Locale#getDisplayLanguage, java.util.Locale#getDisplayLanguage-Locale}}

## 参见

- {{Jref java.util.Locale#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Locale#equals}} —— 同类的方法，放在一起看更清楚
- [`Locale`](../index.md) —— 这个类型的全部成员