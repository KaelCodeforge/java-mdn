---
title: KOREA
compat: java.util.Locale#KOREA
---

# KOREA

```java
public static final Locale KOREA
```

## 描述

`Locale.KOREA` 是表示韩国的区域常量，相当于 `new Locale("ko", "KR")`：语言为 `ko`，国家为 `KR`，`toString()` 得到 `ko_KR`。

它是“国家”类常量：同时指定了语言和国家。只指定韩语语言时用 {{Jref java.util.Locale#KOREAN}}。

## 字段值

类型 `Locale`，是 `static final` 常量，赋值后不再改变。语言代码为 `ko`，国家代码为 `KR`；`toLanguageTag()` 为 `ko-KR`。

## 示例

<!-- doctest java/util/Locale/LocaleJob013.java#KOREA-basic -->
```java
System.out.println("Locale.KOREA = " + Locale.KOREA);
// => Locale.KOREA = ko_KR
System.out.println("getLanguage() = " + Locale.KOREA.getLanguage());
// => getLanguage() = ko
System.out.println("getCountry() = " + Locale.KOREA.getCountry());
// => getCountry() = KR
System.out.println("toLanguageTag() = " + Locale.KOREA.toLanguageTag());
// => toLanguageTag() = ko-KR
System.out.println("equals(new Locale(\"ko\", \"KR\")) = " + Locale.KOREA.equals(new Locale("ko", "KR")));
// => equals(new Locale("ko", "KR")) = true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#KOREA}}

## 参见

- {{Jref java.util.Locale#KOREAN}}：韩语语言常量
- {{Jref java.util.Locale#JAPAN}}：日本区域（`ja_JP`）
- {{Jref java.util.Locale#CHINA}}：中国大陆中文区域（`zh_CN`）
- [`Locale`](../index.md)：这个类型的全部成员
