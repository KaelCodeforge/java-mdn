---
title: ENGLISH
compat: java.util.Locale#ENGLISH
---

# ENGLISH

```java
public static final Locale ENGLISH
```

## 描述

`Locale.ENGLISH` 是表示英语的 `Locale` 常量，相当于 `new Locale("en")`：语言为 `en`，国家（地区）为空字符串，`toString()` 得到 `en`。

它是构造只关心语言、不关心地区的区域时最直接的写法，例如格式化英文名称、指定英文语言资源。

## 字段值

类型 `Locale`，是 `static final` 常量，赋值后不再改变。对应的语言代码为 `en`，国家代码为空字符串；`toLanguageTag()` 为 `en`。

## 示例

<!-- doctest java/util/Locale/LocaleJob013.java#ENGLISH-basic -->
```java
System.out.println("Locale.ENGLISH = " + Locale.ENGLISH);
// => Locale.ENGLISH = en
System.out.println("getLanguage() = " + Locale.ENGLISH.getLanguage());
// => getLanguage() = en
System.out.println("getCountry() = [" + Locale.ENGLISH.getCountry() + "]");
// => getCountry() = []
System.out.println("toLanguageTag() = " + Locale.ENGLISH.toLanguageTag());
// => toLanguageTag() = en
System.out.println("equals(new Locale(\"en\")) = " + Locale.ENGLISH.equals(new Locale("en")));
// => equals(new Locale("en")) = true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#ENGLISH}}

## 参见

- {{Jref java.util.Locale#FRENCH}}：法语语言常量
- {{Jref java.util.Locale#US}}：带国家的英语区域（`en_US`）
- {{Jref java.util.Locale#UK}}：英国英语区域（`en_GB`）
- [`Locale`](../index.md)：这个类型的全部成员
