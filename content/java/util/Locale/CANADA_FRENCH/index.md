---
title: CANADA_FRENCH
compat: java.util.Locale#CANADA_FRENCH
---

# CANADA_FRENCH

```java
public static final Locale CANADA_FRENCH
```

## 描述

`Locale.CANADA_FRENCH` 是表示加拿大法语的区域常量，相当于 `new Locale("fr", "CA")`：语言为 `fr`，国家为 `CA`，`toString()` 得到 `fr_CA`。

它是“国家”类常量：同时指定了语言和国家。要表示加拿大英语，用 {{Jref java.util.Locale#CANADA}}；要表示法国法语，用 {{Jref java.util.Locale#FRANCE}}。

## 字段值

类型 `Locale`，是 `static final` 常量，赋值后不再改变。语言代码为 `fr`，国家代码为 `CA`；`toLanguageTag()` 为 `fr-CA`。

## 示例

<!-- doctest java/util/Locale/LocaleJob013.java#CANADA_FRENCH-basic -->
```java
System.out.println("Locale.CANADA_FRENCH = " + Locale.CANADA_FRENCH);
// => Locale.CANADA_FRENCH = fr_CA
System.out.println("getLanguage() = " + Locale.CANADA_FRENCH.getLanguage());
// => getLanguage() = fr
System.out.println("getCountry() = " + Locale.CANADA_FRENCH.getCountry());
// => getCountry() = CA
System.out.println("toLanguageTag() = " + Locale.CANADA_FRENCH.toLanguageTag());
// => toLanguageTag() = fr-CA
System.out.println("equals(new Locale(\"fr\", \"CA\")) = " + Locale.CANADA_FRENCH.equals(new Locale("fr", "CA")));
// => equals(new Locale("fr", "CA")) = true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#CANADA_FRENCH}}

## 参见

- {{Jref java.util.Locale#CANADA}}：加拿大英语区域（`en_CA`）
- {{Jref java.util.Locale#FRANCE}}：法国法语区域（`fr_FR`）
- {{Jref java.util.Locale#FRENCH}}：法语语言常量
- [`Locale`](../index.md)：这个类型的全部成员
