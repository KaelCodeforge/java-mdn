---
title: getInstance()
compat: java.util.Calendar#getInstance
generated: true
---

# getInstance()

`Calendar` 的 `getInstance` 是静态方法，不接收参数，返回 `Calendar`，共 4 个重载。

```java
public static Calendar getInstance()
public static Calendar getInstance(java.util.Locale aLocale)
public static Calendar getInstance(java.util.TimeZone zone)
public static Calendar getInstance(java.util.TimeZone zone, java.util.Locale aLocale)
```

> 规范原文：Gets a calendar using the default time zone and locale. The Calendar returned is based on the current time in the default time zone with the default FORMAT locale

> 其余重载：Gets a calendar using the default time zone and specified locale. The Calendar returned is based on the current time in the default time zone with the given locale

> 其余重载：Gets a calendar using the specified time zone and default locale. The Calendar returned is based on the current time in the given time zone with the default FORMAT locale

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>aLocale</code></dt>
<dd>the locale for the week data</dd>
<dt><code>zone</code></dt>
<dd>the time zone to use</dd>
</dl>

## 返回值

a Calendar

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Calendar#getInstance, java.util.Calendar#getInstance-Locale, java.util.Calendar#getInstance-TimeZone, java.util.Calendar#getInstance-TimeZone-Locale}}

## 参见

- {{Jref java.util.Calendar#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Calendar#after}} —— 同类的方法，放在一起看更清楚
- [`Calendar`](../index.md) —— 这个类型的全部成员