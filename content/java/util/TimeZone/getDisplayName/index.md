---
title: getDisplayName()
compat: java.util.TimeZone#getDisplayName
generated: true
---

# getDisplayName()

`TimeZone` 的 `getDisplayName` 是实例方法，返回 `String`，共 4 个重载。

```java
public final String getDisplayName()
public final String getDisplayName(java.util.Locale locale)
public final String getDisplayName(boolean daylight, int style)
public String getDisplayName(boolean daylight, int style, java.util.Locale locale)
```

> 规范原文：Returns a long standard time name of this TimeZone suitable for presentation to the user in the default locale. This method is equivalent to: &lt;blockquote&gt;&lt;pre&gt; getDisplayName(false, #LONG, Locale.getDefault(Locale.Category#DISPLAY)) &lt;/pre&gt;&lt;/blockquote&gt;

> 其余重载：Returns a long standard time name of this TimeZone suitable for presentation to the user in the specified locale. This method is equivalent to: &lt;blockquote&gt;&lt;pre&gt; getDisplayName(false, #LONG, locale) &lt;/pre&gt;&lt;/blockquote&gt;

> 其余重载：Returns a name in the specified style of this TimeZone suitable for presentation to the user in the default locale. If the specified daylight is true, a Daylight Saving Time name is returned (even if this TimeZone doesn't observe Daylight Saving Time). Otherwise, a Standard Time name is returned. Th…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>locale</code></dt>
<dd>the locale in which to supply the display name</dd>
<dt><code>daylight</code></dt>
<dd>true specifying a Daylight Saving Time name, or false specifying a Standard Time name</dd>
<dt><code>style</code></dt>
<dd>either #LONG or #SHORT</dd>
</dl>

## 返回值

- the human-readable name of this time zone in the default locale
- the human-readable name of this time zone in the given locale

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.TimeZone#getDisplayName, java.util.TimeZone#getDisplayName-Locale, java.util.TimeZone#getDisplayName-boolean-int, java.util.TimeZone#getDisplayName-boolean-int-Locale}}

## 参见

- {{Jref java.util.TimeZone#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.TimeZone#getAvailableIDs}} —— 同类的方法，放在一起看更清楚
- [`TimeZone`](../index.md) —— 这个类型的全部成员