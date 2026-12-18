---
title: GERMANY
compat: java.util.Locale#GERMANY
---

# GERMANY

```java
public static final Locale GERMANY
```

## 描述

`Locale.GERMANY` 是表示德国的区域常量，相当于 `new Locale("de", "DE")`：语言为 `de`，国家为 `DE`，`toString()` 得到 `de_DE`。

它是“国家”类常量：同时指定了语言和国家。只指定德语语言时用 {{Jref java.util.Locale#GERMAN}}。

## 字段值

类型 `Locale`，是 `static final` 常量，赋值后不再改变。语言代码为 `de`，国家代码为 `DE`；`toLanguageTag()` 为 `de-DE`。

## 示例

<!-- doctest java/util/Locale/LocaleJob013.java#GERMANY-basic -->
```java
System.out.println("Locale.GERMANY = " + Locale.GERMANY);
// => Locale.GERMANY = de_DE
System.out.println("getLanguage() = " + Locale.GERMANY.getLanguage());
// => getLanguage() = de
System.out.println("getCountry() = " + Locale.GERMANY.getCountry());
// => getCountry() = DE
System.out.println("toLanguageTag() = " + Locale.GERMANY.toLanguageTag());
// => toLanguageTag() = de-DE
System.out.println("equals(new Locale(\"de\", \"DE\")) = " + Locale.GERMANY.equals(new Locale("de", "DE")));
// => equals(new Locale("de", "DE")) = true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#GERMANY}}

## 参见

- {{Jref java.util.Locale#GERMAN}}：德语语言常量
- {{Jref java.util.Locale#FRANCE}}：法国区域（`fr_FR`）
- {{Jref java.util.Locale#ITALY}}：意大利区域（`it_IT`）
- [`Locale`](../index.md)：这个类型的全部成员
