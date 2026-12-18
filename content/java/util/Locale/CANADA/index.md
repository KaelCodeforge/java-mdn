---
title: CANADA
compat: java.util.Locale#CANADA
---

# CANADA

```java
public static final Locale CANADA
```

## 描述

`Locale.CANADA` 是表示加拿大（英语）的区域常量，相当于 `new Locale("en", "CA")`：语言为 `en`，国家为 `CA`，`toString()` 得到 `en_CA`。

它是“国家”类常量：同时指定了语言和国家。要表示加拿大法语，用 {{Jref java.util.Locale#CANADA_FRENCH}}。

## 字段值

类型 `Locale`，是 `static final` 常量，赋值后不再改变。语言代码为 `en`，国家代码为 `CA`；`toLanguageTag()` 为 `en-CA`。

## 示例

<!-- doctest java/util/Locale/LocaleJob013.java#CANADA-basic -->
```java
System.out.println("Locale.CANADA = " + Locale.CANADA);
// => Locale.CANADA = en_CA
System.out.println("getLanguage() = " + Locale.CANADA.getLanguage());
// => getLanguage() = en
System.out.println("getCountry() = " + Locale.CANADA.getCountry());
// => getCountry() = CA
System.out.println("toLanguageTag() = " + Locale.CANADA.toLanguageTag());
// => toLanguageTag() = en-CA
System.out.println("equals(new Locale(\"en\", \"CA\")) = " + Locale.CANADA.equals(new Locale("en", "CA")));
// => equals(new Locale("en", "CA")) = true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#CANADA}}

## 参见

- {{Jref java.util.Locale#CANADA_FRENCH}}：加拿大法语区域（`fr_CA`）
- {{Jref java.util.Locale#ENGLISH}}：英语语言常量
- {{Jref java.util.Locale#US}}：美国英语区域（`en_US`）
- [`Locale`](../index.md)：这个类型的全部成员
