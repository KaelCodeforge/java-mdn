---
title: getDisplayName()
compat: java.util.Locale#getDisplayName
generated: true
---

# getDisplayName()

`Locale` 的 `getDisplayName` 是实例方法，不接收参数，返回 `String`，共 2 个重载。

```java
public String getDisplayName()
public String getDisplayName(java.util.Locale inLocale)
```

> 规范原文：Returns a name for the locale that is appropriate for display to the user. This will be the values returned by getDisplayLanguage(), getDisplayScript(), getDisplayCountry(), and getDisplayVariant() assembled into a single string. The the non-empty values are used in order, with the second and subsequent names in parentheses. For example: &lt;blockquote&gt; language (script, country, variant)&lt;br…

> 其余重载：Returns a name for the locale that is appropriate for display to the user. This will be the values returned by getDisplayLanguage(), getDisplayScript(),getDisplayCountry(), and getDisplayVariant() assembled into a single string. The non-empty values are used in order, with the second and subsequent…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>inLocale</code></dt>
<dd>The locale for which to retrieve the display name</dd>
</dl>

## 返回值

The name of the locale appropriate to display

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if inLocale is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Locale#getDisplayName, java.util.Locale#getDisplayName-Locale}}

## 参见

- {{Jref java.util.Locale#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Locale#equals}} —— 同类的方法，放在一起看更清楚
- [`Locale`](../index.md) —— 这个类型的全部成员