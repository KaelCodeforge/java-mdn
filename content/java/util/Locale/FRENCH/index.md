---
title: FRENCH
compat: java.util.Locale#FRENCH
---

# FRENCH

```java
public static final Locale FRENCH
```

## 描述

`Locale.FRENCH` 是表示法语的 `Locale` 常量，相当于 `new Locale("fr")`：语言为 `fr`，国家（地区）为空字符串，`toString()` 得到 `fr`。

它只指定语言、不指定地区。要表示法国法语或加拿大法语，分别用 {{Jref java.util.Locale#FRANCE}} 和 {{Jref java.util.Locale#CANADA_FRENCH}}。

## 字段值

类型 `Locale`，是 `static final` 常量，赋值后不再改变。对应的语言代码为 `fr`，国家代码为空字符串；`toLanguageTag()` 为 `fr`。

## 示例

<!-- doctest java/util/Locale/LocaleJob013.java#FRENCH-basic -->
```java
System.out.println("Locale.FRENCH = " + Locale.FRENCH);
// => Locale.FRENCH = fr
System.out.println("getLanguage() = " + Locale.FRENCH.getLanguage());
// => getLanguage() = fr
System.out.println("getCountry() = [" + Locale.FRENCH.getCountry() + "]");
// => getCountry() = []
System.out.println("toLanguageTag() = " + Locale.FRENCH.toLanguageTag());
// => toLanguageTag() = fr
System.out.println("equals(new Locale(\"fr\")) = " + Locale.FRENCH.equals(new Locale("fr")));
// => equals(new Locale("fr")) = true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#FRENCH}}

## 参见

- {{Jref java.util.Locale#FRANCE}}：法国法语区域（`fr_FR`）
- {{Jref java.util.Locale#CANADA_FRENCH}}：加拿大法语区域（`fr_CA`）
- {{Jref java.util.Locale#ENGLISH}}：英语语言常量
- [`Locale`](../index.md)：这个类型的全部成员
