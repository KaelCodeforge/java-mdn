---
title: JAPANESE
compat: java.util.Locale#JAPANESE
---

# JAPANESE

```java
public static final Locale JAPANESE
```

## 描述

`Locale.JAPANESE` 是表示日语的 `Locale` 常量，相当于 `new Locale("ja")`：语言为 `ja`，国家（地区）为空字符串，`toString()` 得到 `ja`。

它只指定语言、不指定地区。要表示日本日语，用 {{Jref java.util.Locale#JAPAN}}。

## 字段值

类型 `Locale`，是 `static final` 常量，赋值后不再改变。对应的语言代码为 `ja`，国家代码为空字符串；`toLanguageTag()` 为 `ja`。

## 示例

<!-- doctest java/util/Locale/LocaleJob013.java#JAPANESE-basic -->
```java
System.out.println("Locale.JAPANESE = " + Locale.JAPANESE);
// => Locale.JAPANESE = ja
System.out.println("getLanguage() = " + Locale.JAPANESE.getLanguage());
// => getLanguage() = ja
System.out.println("getCountry() = [" + Locale.JAPANESE.getCountry() + "]");
// => getCountry() = []
System.out.println("toLanguageTag() = " + Locale.JAPANESE.toLanguageTag());
// => toLanguageTag() = ja
System.out.println("equals(new Locale(\"ja\")) = " + Locale.JAPANESE.equals(new Locale("ja")));
// => equals(new Locale("ja")) = true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#JAPANESE}}

## 参见

- {{Jref java.util.Locale#JAPAN}}：日本区域（`ja_JP`）
- {{Jref java.util.Locale#CHINESE}}：中文语言常量
- {{Jref java.util.Locale#KOREAN}}：韩语语言常量
- [`Locale`](../index.md)：这个类型的全部成员
