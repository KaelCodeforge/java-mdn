---
title: getBundle()
compat: java.util.ResourceBundle#getBundle
generated: true
---

# getBundle()

`ResourceBundle` 的 `getBundle` 是静态方法，返回 `ResourceBundle`，共 6 个重载。

```java
public static final ResourceBundle getBundle(String baseName)
public static final ResourceBundle getBundle(String baseName, java.util.Locale locale)
public static ResourceBundle getBundle(String baseName, java.util.Locale locale, ClassLoader loader)
public static ResourceBundle getBundle(String baseName, java.util.Locale targetLocale, ClassLoader loader, java.util.ResourceBundle.Control control)
public static final ResourceBundle getBundle(String baseName, java.util.Locale targetLocale, java.util.ResourceBundle.Control control)
public static final ResourceBundle getBundle(String baseName, java.util.ResourceBundle.Control control)
```

> 规范原文：Gets a resource bundle using the specified base name, the default locale, and the caller's class loader. Calling this method is equivalent to calling &lt;blockquote&gt; getBundle(baseName, Locale.getDefault(), this.getClass().getClassLoader()), &lt;/blockquote&gt; except that getClassLoader() is run with the security privileges of ResourceBundle. See getBundle for a complete description of the sea…

> 其余重载：Gets a resource bundle using the specified base name and locale, and the caller's class loader. Calling this method is equivalent to calling &lt;blockquote&gt; getBundle(baseName, locale, this.getClass().getClassLoader()), &lt;/blockquote&gt; except that getClassLoader() is run with the security pri…

> 其余重载：Gets a resource bundle using the specified base name, locale, and class loader. This method behaves the same as calling Control) passing a default instance of Control unless another Control is provided with the ResourceBundleControlProvider SPI. Refer to the description of &lt;a href="#modify_defaul…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>baseName</code></dt>
<dd>the base name of the resource bundle, a fully qualified class name</dd>
<dt><code>locale</code></dt>
<dd>the locale for which a resource bundle is desired</dd>
<dt><code>loader</code></dt>
<dd>the class loader from which to load the resource bundle</dd>
<dt><code>targetLocale</code></dt>
<dd>the locale for which a resource bundle is desired</dd>
<dt><code>control</code></dt>
<dd>the control which gives information for the resource bundle loading process</dd>
</dl>

## 返回值

- a resource bundle for the given base name and the default locale
- a resource bundle for the given base name and locale
- a resource bundle for the given base name and a Locale in locales

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.ResourceBundle#getBundle-String, java.util.ResourceBundle#getBundle-String-Locale, java.util.ResourceBundle#getBundle-String-Locale-ClassLoader, java.util.ResourceBundle#getBundle-String-Locale-ClassLoader-ResourceBundleControl, java.util.ResourceBundle#getBundle-String-Locale-ResourceBundleControl, java.util.ResourceBundle#getBundle-String-ResourceBundleControl}}

## 参见

- {{Jref java.util.ResourceBundle#clearCache}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.ResourceBundle#containsKey}} —— 同类的方法，放在一起看更清楚
- [`ResourceBundle`](../index.md) —— 这个类型的全部成员