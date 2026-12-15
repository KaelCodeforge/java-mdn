---
title: filter()
compat: java.util.Locale#filter
generated: true
---

# filter()

`Locale` 的 `filter` 是静态方法，接收 2 个参数，返回 `List<Locale>`，共 2 个重载。

```java
public static List<Locale> filter(java.util.List<java.util.Locale.LanguageRange> priorityList, java.util.Collection<java.util.Locale> locales)
public static List<Locale> filter(java.util.List<java.util.Locale.LanguageRange> priorityList, java.util.Collection<java.util.Locale> locales, java.util.Locale.FilteringMode mode)
```

> 规范原文：Returns a list of matching Locale instances using the filtering mechanism defined in RFC 4647. This is equivalent to FilteringMode) when mode is FilteringMode#AUTOSELECT_FILTERING

> 其余重载：Returns a list of matching Locale instances using the filtering mechanism defined in RFC 4647

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>priorityList</code></dt>
<dd>user's Language Priority List in which each language tag is sorted in descending order bas…</dd>
<dt><code>locales</code></dt>
<dd>Locale instances used for matching</dd>
<dt><code>mode</code></dt>
<dd>filtering mode</dd>
</dl>

## 返回值

a list of Locale instances for matching language tags sorted in descending order based on priority or weight, or an empty list if nothing matches. The list is modifiable

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if priorityList or locales is null | `NullPointerException` |
| if one or more extended language ranges are included in the given list… | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Locale#filter-List-Collection, java.util.Locale#filter-List-Collection-LocaleFilteringMode}}

## 参见

- {{Jref java.util.Locale#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Locale#equals}} —— 同类的方法，放在一起看更清楚
- [`Locale`](../index.md) —— 这个类型的全部成员