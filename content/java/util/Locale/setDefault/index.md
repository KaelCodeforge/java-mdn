---
title: setDefault()
compat: java.util.Locale#setDefault
generated: true
---

# setDefault()

`Locale` 的 `setDefault` 是静态方法，接收 1 个参数，共 2 个重载。

```java
public static void setDefault(java.util.Locale newLocale)
public static void setDefault(java.util.Locale.Category category, java.util.Locale newLocale)
```

> 规范原文：Sets the default locale for this instance of the Java Virtual Machine. This does not affect the host locale. If there is a security manager, its checkPermission method is called with a PropertyPermission("user.language", "write") permission before the default locale is changed. The Java Virtual Machine sets the default locale during startup based on the host environment. It is used by many locale-…

> 其余重载：Sets the default locale for the specified Category for this instance of the Java Virtual Machine. This does not affect the host locale. If there is a security manager, its checkPermission method is called with a PropertyPermission("user.language", "write") permission before the default locale is cha…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>newLocale</code></dt>
<dd>the new default locale</dd>
<dt><code>category</code></dt>
<dd>- the specified category to set the default locale</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if a security manager exists and its checkPermission method doesn't al… | `SecurityException` |
| if newLocale is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Locale#setDefault-Locale, java.util.Locale#setDefault-LocaleCategory-Locale}}

## 参见

- {{Jref java.util.Locale#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Locale#equals}} —— 同类的方法，放在一起看更清楚
- [`Locale`](../index.md) —— 这个类型的全部成员