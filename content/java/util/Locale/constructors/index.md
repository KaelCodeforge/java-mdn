---
title: Locale(...)
compat: java.util.Locale#constructors
generated: true
---

# Locale(...)

`Locale` 的构造器重载组，共 3 个重载，参数形状见下面的签名块。

```java
public Locale(String language)
public Locale(String language, String country)
public Locale(String language, String country, String variant)
```

> 规范原文：Construct a locale from a language code. This constructor normalizes the language value to lowercase. Note: &lt;ul&gt; &lt;li&gt;ISO 639 is not a stable standard; some of the language codes it defines (specifically "iw", "ji", and "in") have changed. This constructor accepts both the old codes ("iw", "ji", and "in") and the new codes ("he", "yi", and "id"), but all other API on Locale will return…

> 其余重载：Construct a locale from language and country. This constructor normalizes the language value to lowercase and the country value to uppercase. Note: &lt;ul&gt; &lt;li&gt;ISO 639 is not a stable standard; some of the language codes it defines (specifically "iw", "ji", and "in") have changed. This cons…

> 其余重载：Construct a locale from language, country and variant. This constructor normalizes the language value to lowercase and the country value to uppercase. Note: &lt;ul&gt; &lt;li&gt;ISO 639 is not a stable standard; some of the language codes it defines (specifically "iw", "ji", and "in") have changed.…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>language</code></dt>
<dd>An ISO 639 alpha-2 or alpha-3 language code, or a language subtag up to 8 characters in le…</dd>
<dt><code>country</code></dt>
<dd>An ISO 3166 alpha-2 country code or a UN M.49 numeric-3 area code. See the Locale class de…</dd>
<dt><code>variant</code></dt>
<dd>Any arbitrary value used to indicate a variation of a Locale. See the Locale class descrip…</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Locale#Locale-String, java.util.Locale#Locale-String-String, java.util.Locale#Locale-String-String-String}}

## 参见

- {{Jref java.util.Locale#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Locale#equals}} —— 同类的方法，放在一起看更清楚
- [`Locale`](../index.md) —— 这个类型的全部成员