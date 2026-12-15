---
title: format()
compat: java.util.Formatter#format
generated: true
---

# format()

`Formatter` 的 `format` 是实例方法，返回 `Formatter`，共 2 个重载。

```java
public Formatter format(java.util.Locale locale, String format, Object[] arguments)
public Formatter format(String format, Object[] arguments)
```

> 规范原文：Writes a formatted string to this object's destination using the specified locale, format string, and arguments

> 其余重载：Writes a formatted string to this object's destination using the specified format string and arguments. The locale used is the one defined during the construction of this formatter

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>locale</code></dt>
<dd>The locale to apply during formatting. If l is null then no localization is applied. This…</dd>
<dt><code>format</code></dt>
<dd>A format string as described in &lt;a href="#syntax"&gt;Format string syntax&lt;/a&gt;</dd>
<dt><code>arguments</code></dt>
<dd>Arguments referenced by the format specifiers in the format string. If there are more argu…</dd>
</dl>

## 返回值

This formatter

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If a format string contains an illegal syntax, a format specifier that… | `IllegalFormatException` |
| If this formatter has been closed by invoking its #close() method | `FormatterClosedException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Formatter#format-Locale-String-Object, java.util.Formatter#format-String-Object}}

## 参见

- {{Jref java.util.Formatter#close}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Formatter#flush}} —— 同类的方法，放在一起看更清楚
- [`Formatter`](../index.md) —— 这个类型的全部成员