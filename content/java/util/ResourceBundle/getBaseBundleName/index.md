---
title: getBaseBundleName()
compat: java.util.ResourceBundle#getBaseBundleName
---

# getBaseBundleName()

```java
public String getBaseBundleName()
```

## 描述

`ResourceBundle` 的 **`getBaseBundleName`** 方法返回这个资源包的基础名（base name）；如果不知道基础名则返回 `null`。当它不为 `null` 时，就是加载该资源包时传给 `ResourceBundle.getBundle(...)` 方法的 `baseName` 参数值。

同一个资源族里的本地化子包（以及它们的父包）都由同一次 `getBundle` 过程创建，因此返回的基础名相同。

## 返回值

返回 `String`：

- 通过 {{Jref java.util.ResourceBundle#getBundle-String}} 等工厂方法加载的资源包，返回传入的 `baseName`，例如 `com.example.Messages`。
- 没有经过工厂方法、直接由子类构造器创建（或匿名子类）的实例，基础名未知，返回 `null`。

## 示例

<!-- doctest java/util/ResourceBundle/ResourceBundleBasics.java#getBaseBundleName-basic -->
```java
ResourceBundle loaded = ResourceBundle.getBundle(messagesName, Locale.FRENCH, loader);
System.out.println("getBundle 加载的包 -> " + loaded.getBaseBundleName());
// => getBundle 加载的包 -> ResourceBundleBasics$Messages
ResourceBundle manual = new Messages();
System.out.println("手动 new 出来的包 -> " + manual.getBaseBundleName());
// => 手动 new 出来的包 -> null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ResourceBundle#getBaseBundleName}}

## 参见

- {{Jref java.util.ResourceBundle#getBundle-String}} —— 用基础名加载资源包
- {{Jref java.util.ResourceBundle#getLocale}} —— 查询资源包对应的区域
- [`ResourceBundle`](../index.md) —— 这个类型的全部成员
