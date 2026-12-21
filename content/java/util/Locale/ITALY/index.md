---
title: ITALY
compat: java.util.Locale#ITALY
---

# ITALY

```java
public static final Locale ITALY
```

## 描述

`Locale.ITALY` 是表示意大利的区域常量，相当于 `new Locale("it", "IT")`：语言为 `it`，国家为 `IT`，`toString()` 得到 `it_IT`。

它是“国家”类常量：同时指定了语言和国家。只指定意大利语语言时用 {{Jref java.util.Locale#ITALIAN}}。

## 字段值

类型 `Locale`，是 `static final` 常量，赋值后不再改变。语言代码为 `it`，国家代码为 `IT`；`toLanguageTag()` 为 `it-IT`。

## 示例

<!-- doctest java/util/Locale/LocaleJob013.java#ITALY-basic -->
```java
System.out.println("Locale.ITALY = " + Locale.ITALY);
// => Locale.ITALY = it_IT
System.out.println("getLanguage() = " + Locale.ITALY.getLanguage());
// => getLanguage() = it
System.out.println("getCountry() = " + Locale.ITALY.getCountry());
// => getCountry() = IT
System.out.println("toLanguageTag() = " + Locale.ITALY.toLanguageTag());
// => toLanguageTag() = it-IT
System.out.println("equals(new Locale(\"it\", \"IT\")) = " + Locale.ITALY.equals(new Locale("it", "IT")));
// => equals(new Locale("it", "IT")) = true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#ITALY}}

## 参见

- {{Jref java.util.Locale#ITALIAN}}：意大利语语言常量
- {{Jref java.util.Locale#FRANCE}}：法国区域（`fr_FR`）
- {{Jref java.util.Locale#GERMANY}}：德国区域（`de_DE`）
- [`Locale`](../index.md)：这个类型的全部成员
