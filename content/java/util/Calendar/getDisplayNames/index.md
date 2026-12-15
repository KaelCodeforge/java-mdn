---
title: getDisplayNames()
compat: java.util.Calendar#getDisplayNames
generated: true
---

# getDisplayNames()

`Calendar` 的 `getDisplayNames` 是实例方法，接收 3 个参数，返回 `Map<String, Integer>`。

```java
public Map<String, Integer> getDisplayNames(int field, int style, java.util.Locale locale)
```

> 规范原文：Returns a Map containing all names of the calendar field in the given style and locale and their corresponding field values. For example, if this Calendar is a GregorianCalendar, the returned map would contain "Jan" to #JANUARY, "Feb" to #FEBRUARY, and so on, in the short style in an English locale. Narrow names may not be unique due to use of single characters, such as "S" for Sunday and Saturday…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>field</code></dt>
<dd>the calendar field for which the display names are returned</dd>
<dt><code>style</code></dt>
<dd>the style applied to the string representation; one of #SHORT_FORMAT (#SHORT), #SHORT_STAN…</dd>
<dt><code>locale</code></dt>
<dd>the locale for the display names</dd>
</dl>

## 返回值

a Map containing all display names in style and locale and their field values, or null if no display names are defined for field

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Calendar#getDisplayNames}}

## 参见

- {{Jref java.util.Calendar#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Calendar#after}} —— 同类的方法，放在一起看更清楚
- [`Calendar`](../index.md) —— 这个类型的全部成员