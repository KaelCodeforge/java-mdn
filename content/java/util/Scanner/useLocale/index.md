---
title: useLocale()
compat: java.util.Scanner#useLocale
generated: true
---

# useLocale()

`Scanner` 的 `useLocale` 是实例方法，接收 1 个参数，返回 `Scanner`。

```java
public Scanner useLocale(java.util.Locale locale)
```

> 规范原文：Sets this scanner's locale to the specified locale. A scanner's locale affects many elements of its default primitive matching regular expressions; see &lt;a href= "#localized-numbers"&gt;localized numbers&lt;/a&gt; above. Invoking the #reset method will set the scanner's locale to the &lt;a href= "#initial-locale"&gt;initial locale&lt;/a&gt;

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>locale</code></dt>
<dd>A string specifying the locale to use</dd>
</dl>

## 返回值

this scanner

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Scanner#useLocale}}

## 参见

- {{Jref java.util.Scanner#close}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Scanner#delimiter}} —— 同类的方法，放在一起看更清楚
- [`Scanner`](../index.md) —— 这个类型的全部成员