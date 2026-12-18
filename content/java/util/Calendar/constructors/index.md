---
title: Calendar(...)
compat: java.util.Calendar#constructors
generated: true
---

# Calendar(...)

`Calendar` 的构造器重载组，共 2 个重载，参数形状见下面的签名块。

```java
protected Calendar()
protected Calendar(java.util.TimeZone zone, java.util.Locale locale)
```

> 规范原文：Constructs a Calendar with the default time zone and the default FORMAT locale

> 其余重载：Constructs a calendar with the specified time zone and locale

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>zone</code></dt>
<dd>the time zone to use</dd>
<dt><code>locale</code></dt>
<dd>the locale for the week data</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Calendar#Calendar, java.util.Calendar#Calendar-TimeZone-Locale}}

## 参见

- {{Jref java.util.Calendar#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Calendar#after}} —— 同类的方法，放在一起看更清楚
- [`Calendar`](../index.md) —— 这个类型的全部成员