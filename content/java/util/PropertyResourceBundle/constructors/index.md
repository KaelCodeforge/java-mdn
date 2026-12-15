---
title: PropertyResourceBundle(...)
compat: java.util.PropertyResourceBundle#constructors
generated: true
---

# PropertyResourceBundle(...)

`PropertyResourceBundle` 的构造器重载组，共 2 个重载，参数形状见下面的签名块。

```java
public PropertyResourceBundle(java.io.InputStream stream)
public PropertyResourceBundle(java.io.Reader reader)
```

> 规范原文：PropertyResourceBundle is a concrete subclass of ResourceBundle that manages resources for a locale using a set of static strings from a property file. See ResourceBundle for more information about resource bundles. Unlike other types of resource bundle, you don't subclass PropertyResourceBundle. Instead, you supply properties files containing the resource data. ResourceBundle.getBundle will autom…

> 其余重载：Creates a property resource bundle from a java.io.Reader Reader. Unlike the constructor PropertyResourceBundle(InputStream), there is no limitation as to the encoding of the input property file

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>stream</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>reader</code></dt>
<dd>a Reader that represents a property file to read from</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if an I/O error occurs | `IOException` |
| if reader is null | `NullPointerException` |
| if a malformed Unicode escape sequence appears from reader | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.PropertyResourceBundle#PropertyResourceBundle-InputStream, java.util.PropertyResourceBundle#PropertyResourceBundle-Reader}}

## 参见

- {{Jref java.util.PropertyResourceBundle#getKeys}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.PropertyResourceBundle#handleGetObject}} —— 同类的方法，放在一起看更清楚
- [`PropertyResourceBundle`](../index.md) —— 这个类型的全部成员