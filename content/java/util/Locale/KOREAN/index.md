---
title: KOREAN
compat: java.util.Locale#KOREAN
---

# KOREAN

```java
public static final Locale KOREAN
```

## 描述

`Locale.KOREAN` 是表示韩语的 `Locale` 常量，相当于 `new Locale("ko")`：语言为 `ko`，国家（地区）为空字符串，`toString()` 得到 `ko`。

它只指定语言、不指定地区。要表示韩国韩语，用 {{Jref java.util.Locale#KOREA}}。

## 字段值

类型 `Locale`，是 `static final` 常量，赋值后不再改变。对应的语言代码为 `ko`，国家代码为空字符串；`toLanguageTag()` 为 `ko`。

## 示例

<!-- doctest java/util/Locale/LocaleJob013.java#KOREAN-basic -->
```java
System.out.println("Locale.KOREAN = " + Locale.KOREAN);
// => Locale.KOREAN = ko
System.out.println("getLanguage() = " + Locale.KOREAN.getLanguage());
// => getLanguage() = ko
System.out.println("getCountry() = [" + Locale.KOREAN.getCountry() + "]");
// => getCountry() = []
System.out.println("toLanguageTag() = " + Locale.KOREAN.toLanguageTag());
// => toLanguageTag() = ko
System.out.println("equals(new Locale(\"ko\")) = " + Locale.KOREAN.equals(new Locale("ko")));
// => equals(new Locale("ko")) = true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#KOREAN}}

## 参见

- {{Jref java.util.Locale#KOREA}}：韩国区域（`ko_KR`）
- {{Jref java.util.Locale#JAPANESE}}：日语语言常量
- {{Jref java.util.Locale#CHINESE}}：中文语言常量
- [`Locale`](../index.md)：这个类型的全部成员
