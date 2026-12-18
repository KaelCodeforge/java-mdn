---
title: ITALIAN
compat: java.util.Locale#ITALIAN
---

# ITALIAN

```java
public static final Locale ITALIAN
```

## 描述

`Locale.ITALIAN` 是表示意大利语的 `Locale` 常量，相当于 `new Locale("it")`：语言为 `it`，国家（地区）为空字符串，`toString()` 得到 `it`。

它只指定语言、不指定地区。要表示意大利意大利语，用 {{Jref java.util.Locale#ITALY}}。

## 字段值

类型 `Locale`，是 `static final` 常量，赋值后不再改变。对应的语言代码为 `it`，国家代码为空字符串；`toLanguageTag()` 为 `it`。

## 示例

<!-- doctest java/util/Locale/LocaleJob013.java#ITALIAN-basic -->
```java
System.out.println("Locale.ITALIAN = " + Locale.ITALIAN);
// => Locale.ITALIAN = it
System.out.println("getLanguage() = " + Locale.ITALIAN.getLanguage());
// => getLanguage() = it
System.out.println("getCountry() = [" + Locale.ITALIAN.getCountry() + "]");
// => getCountry() = []
System.out.println("toLanguageTag() = " + Locale.ITALIAN.toLanguageTag());
// => toLanguageTag() = it
System.out.println("equals(new Locale(\"it\")) = " + Locale.ITALIAN.equals(new Locale("it")));
// => equals(new Locale("it")) = true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#ITALIAN}}

## 参见

- {{Jref java.util.Locale#ITALY}}：意大利区域（`it_IT`）
- {{Jref java.util.Locale#ENGLISH}}：英语语言常量
- {{Jref java.util.Locale#FRENCH}}：法语语言常量
- [`Locale`](../index.md)：这个类型的全部成员
