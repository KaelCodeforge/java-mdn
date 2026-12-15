---
title: getDisplayVariant()
compat: java.util.Locale#getDisplayVariant
generated: true
---

# getDisplayVariant()

`Locale` 的 `getDisplayVariant` 是实例方法，不接收参数，返回 `String`，共 2 个重载。

```java
public String getDisplayVariant()
public String getDisplayVariant(java.util.Locale inLocale)
```

> 规范原文：Returns a name for the locale's variant code that is appropriate for display to the user. If possible, the name will be localized for the default DISPLAY locale. If the locale doesn't specify a variant code, this function returns the empty string

> 其余重载：Returns a name for the locale's variant code that is appropriate for display to the user. If possible, the name will be localized for inLocale. If the locale doesn't specify a variant code, this function returns the empty string

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>inLocale</code></dt>
<dd>The locale for which to retrieve the display variant code</dd>
</dl>

## 返回值

- The name of the display variant code appropriate to the locale
- The name of the display variant code appropriate to the given locale

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Locale#getDisplayVariant, java.util.Locale#getDisplayVariant-Locale}}

## 参见

- {{Jref java.util.Locale#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Locale#equals}} —— 同类的方法，放在一起看更清楚
- [`Locale`](../index.md) —— 这个类型的全部成员