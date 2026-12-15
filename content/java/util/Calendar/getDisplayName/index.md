---
title: getDisplayName()
compat: java.util.Calendar#getDisplayName
generated: true
---

# getDisplayName()

`Calendar` 的 `getDisplayName` 是实例方法，接收 3 个参数，返回 `String`。

```java
public String getDisplayName(int field, int style, java.util.Locale locale)
```

> 规范原文：Returns the string representation of the calendar field value in the given style and locale. If no string representation is applicable, null is returned. This method calls get(field) to get the calendar field value if the string representation is applicable to the given calendar field. For example, if this Calendar is a GregorianCalendar and its date is 2005-01-01, then the string representation o…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>field</code></dt>
<dd>the calendar field for which the string representation is returned</dd>
<dt><code>style</code></dt>
<dd>the style applied to the string representation; one of #SHORT_FORMAT (#SHORT), #SHORT_STAN…</dd>
<dt><code>locale</code></dt>
<dd>the locale for the string representation (any calendar types specified by locale are ignor…</dd>
</dl>

## 返回值

the string representation of the given field in the given style, or null if no string representation is applicable

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Calendar#getDisplayName}}

## 参见

- {{Jref java.util.Calendar#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Calendar#after}} —— 同类的方法，放在一起看更清楚
- [`Calendar`](../index.md) —— 这个类型的全部成员