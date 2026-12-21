---
title: GERMAN
compat: java.util.Locale#GERMAN
---

# GERMAN

```java
public static final Locale GERMAN
```

## 描述

`Locale.GERMAN` 是表示德语的 `Locale` 常量，相当于 `new Locale("de")`：语言为 `de`，国家（地区）为空字符串，`toString()` 得到 `de`。

它只指定语言、不指定地区。要表示德国德语，用 {{Jref java.util.Locale#GERMANY}}。

## 字段值

类型 `Locale`，是 `static final` 常量，赋值后不再改变。对应的语言代码为 `de`，国家代码为空字符串；`toLanguageTag()` 为 `de`。

## 示例

<!-- doctest java/util/Locale/LocaleJob013.java#GERMAN-basic -->
```java
System.out.println("Locale.GERMAN = " + Locale.GERMAN);
// => Locale.GERMAN = de
System.out.println("getLanguage() = " + Locale.GERMAN.getLanguage());
// => getLanguage() = de
System.out.println("getCountry() = [" + Locale.GERMAN.getCountry() + "]");
// => getCountry() = []
System.out.println("toLanguageTag() = " + Locale.GERMAN.toLanguageTag());
// => toLanguageTag() = de
System.out.println("equals(new Locale(\"de\")) = " + Locale.GERMAN.equals(new Locale("de")));
// => equals(new Locale("de")) = true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#GERMAN}}

## 参见

- {{Jref java.util.Locale#GERMANY}}：德国德语区域（`de_DE`）
- {{Jref java.util.Locale#ENGLISH}}：英语语言常量
- {{Jref java.util.Locale#FRENCH}}：法语语言常量
- [`Locale`](../index.md)：这个类型的全部成员
