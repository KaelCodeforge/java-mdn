---
title: FRANCE
compat: java.util.Locale#FRANCE
---

# FRANCE

```java
public static final Locale FRANCE
```

## 描述

`Locale.FRANCE` 是表示法国的区域常量，相当于 `new Locale("fr", "FR")`：语言为 `fr`，国家为 `FR`，`toString()` 得到 `fr_FR`。

它是“国家”类常量：同时指定了语言和国家。只指定法语语言时用 {{Jref java.util.Locale#FRENCH}}。

## 字段值

类型 `Locale`，是 `static final` 常量，赋值后不再改变。语言代码为 `fr`，国家代码为 `FR`；`toLanguageTag()` 为 `fr-FR`。

## 示例

<!-- doctest java/util/Locale/LocaleJob013.java#FRANCE-basic -->
```java
System.out.println("Locale.FRANCE = " + Locale.FRANCE);
// => Locale.FRANCE = fr_FR
System.out.println("getLanguage() = " + Locale.FRANCE.getLanguage());
// => getLanguage() = fr
System.out.println("getCountry() = " + Locale.FRANCE.getCountry());
// => getCountry() = FR
System.out.println("toLanguageTag() = " + Locale.FRANCE.toLanguageTag());
// => toLanguageTag() = fr-FR
System.out.println("equals(new Locale(\"fr\", \"FR\")) = " + Locale.FRANCE.equals(new Locale("fr", "FR")));
// => equals(new Locale("fr", "FR")) = true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#FRANCE}}

## 参见

- {{Jref java.util.Locale#FRENCH}}：法语语言常量
- {{Jref java.util.Locale#CANADA_FRENCH}}：加拿大法语区域（`fr_CA`）
- {{Jref java.util.Locale#GERMANY}}：德国区域（`de_DE`）
- [`Locale`](../index.md)：这个类型的全部成员
