---
title: getLocale()
compat: java.util.ResourceBundle#getLocale
---

# getLocale()

```java
public Locale getLocale()
```

## 描述

`ResourceBundle` 的 **`getLocale`** 方法返回这个资源包对应的区域（`Locale`）。调用 {{Jref java.util.ResourceBundle#getBundle-String-Locale}} 之后可以用它确认返回的资源包究竟对应请求的区域，还是回退到了别的区域或基础包。

## 返回值

返回 `Locale`：这个资源包所代表的区域。

- 命中了本地化变体时，返回实际匹配到的区域。例如请求 `fr_CA` 但只有 `Messages_fr` 时，返回的是 `fr`。
- 返回的是基础包（没有任何本地化变体匹配）时，返回 `Locale.ROOT`（空区域）。
- 直接由构造器创建、没有经过 `getBundle` 的资源包，区域字段为 `null`。

## 示例

<!-- doctest java/util/ResourceBundle/ResourceBundleBasics.java#getLocale-basic -->
```java
ResourceBundle frLoc = ResourceBundle.getBundle(messagesName, Locale.FRENCH, loader);
System.out.println("请求 fr -> getLocale() = " + frLoc.getLocale() + "，greeting = " + frLoc.getString("greeting"));
// => 请求 fr -> getLocale() = fr，greeting = Bonjour
ResourceBundle frCa = ResourceBundle.getBundle(messagesName, Locale.CANADA_FRENCH, loader);
System.out.println("请求 fr_CA 回退到 -> getLocale() = " + frCa.getLocale() + "，greeting = " + frCa.getString("greeting"));
// => 请求 fr_CA 回退到 -> getLocale() = fr，greeting = Bonjour
ResourceBundle de = ResourceBundle.getBundle(messagesName, Locale.GERMAN,
        ResourceBundle.Control.getNoFallbackControl(ResourceBundle.Control.FORMAT_CLASS));
System.out.println("请求 de 且禁用默认区域回退 -> getLocale() 等于 Locale.ROOT: " + de.getLocale().equals(Locale.ROOT));
// => 请求 de 且禁用默认区域回退 -> getLocale() 等于 Locale.ROOT: true
System.out.println("此时 greeting 取自基础包 -> " + de.getString("greeting"));
// => 此时 greeting 取自基础包 -> Hello
```
<!-- /doctest -->

示例中请求 `Locale.GERMAN` 时使用了 `Control.getNoFallbackControl`，禁用了向默认区域的回退，因此最终拿到的是区域为 `Locale.ROOT` 的基础包。如果不做这个限制，回退到的区域会取决于运行环境的默认区域。

## 版本兼容性

{{Compat java.util.ResourceBundle#getLocale}}

## 参见

- {{Jref java.util.ResourceBundle#getBundle-String-Locale}} —— 按请求的区域加载资源包
- {{Jref java.util.ResourceBundle#getBaseBundleName}} —— 返回加载时使用的基础名
- [`ResourceBundle`](../index.md) —— 这个类型的全部成员
