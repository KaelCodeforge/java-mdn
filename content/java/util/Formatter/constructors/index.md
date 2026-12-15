---
title: Formatter(...)
compat: java.util.Formatter#constructors
generated: true
---

# Formatter(...)

`Formatter` 的构造器重载组，共 14 个重载，参数形状见下面的签名块。

```java
public Formatter()
public Formatter(Appendable appendable)
public Formatter(Appendable appendable, java.util.Locale locale)
public Formatter(java.io.File file)
public Formatter(java.io.File file, String charsetName)
public Formatter(java.io.File file, String charsetName, java.util.Locale locale)
public Formatter(java.util.Locale locale)
public Formatter(java.io.OutputStream outputStream)
```

共 14 个重载，上面列的是前 8 个，其余形状同类。

> 规范原文：Constructs a new formatter. The destination of the formatted output is a StringBuilder which may be retrieved by invoking out() and whose current content may be converted into a string by invoking toString(). The locale used is the locale for formatting for this instance of the Java virtual machine

> 其余重载：Constructs a new formatter with the specified destination. The locale used is the locale for formatting for this instance of the Java virtual machine

> 其余重载：Constructs a new formatter with the specified destination and locale

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>appendable</code></dt>
<dd>Destination for the formatted output. If a is null then a StringBuilder will be created</dd>
<dt><code>locale</code></dt>
<dd>The locale to apply during formatting. If l is null then no localization is applied</dd>
<dt><code>file</code></dt>
<dd>The file to use as the destination of this formatter. If the file exists then it will be t…</dd>
<dt><code>charsetName</code></dt>
<dd>The name of a supported charset</dd>
<dt><code>outputStream</code></dt>
<dd>The output stream to use as the destination of this formatter. The output will be buffered</dd>
<dt><code>printStream</code></dt>
<dd>The stream to use as the destination of this formatter</dd>
<dt><code>fileName</code></dt>
<dd>The name of the file to use as the destination of this formatter. If the file exists then…</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If a security manager is present and checkWrite(file.getPath()) denies… | `SecurityException` |
| If the given file object does not denote an existing, writable regular… | `FileNotFoundException` |
| If the named charset is not supported | `UnsupportedEncodingException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Formatter#Formatter, java.util.Formatter#Formatter-Appendable, java.util.Formatter#Formatter-Appendable-Locale, java.util.Formatter#Formatter-File, java.util.Formatter#Formatter-File-String, java.util.Formatter#Formatter-File-String-Locale, java.util.Formatter#Formatter-Locale, java.util.Formatter#Formatter-OutputStream, java.util.Formatter#Formatter-OutputStream-String, java.util.Formatter#Formatter-OutputStream-String-Locale, java.util.Formatter#Formatter-PrintStream, java.util.Formatter#Formatter-String, java.util.Formatter#Formatter-String-String, java.util.Formatter#Formatter-String-String-Locale}}

## 参见

- {{Jref java.util.Formatter#close}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Formatter#flush}} —— 同类的方法，放在一起看更清楚
- [`Formatter`](../index.md) —— 这个类型的全部成员