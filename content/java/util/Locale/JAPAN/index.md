---
title: JAPAN
compat: java.util.Locale#JAPAN
---

# JAPAN

```java
public static final Locale JAPAN
```

## 描述

`Locale.JAPAN` 是表示日本的区域常量，相当于 `new Locale("ja", "JP")`：语言为 `ja`，国家为 `JP`，`toString()` 得到 `ja_JP`。

它是“国家”类常量：同时指定了语言和国家。只指定日语语言时用 {{Jref java.util.Locale#JAPANESE}}。

## 字段值

类型 `Locale`，是 `static final` 常量，赋值后不再改变。语言代码为 `ja`，国家代码为 `JP`；`toLanguageTag()` 为 `ja-JP`。

## 示例

<!-- doctest java/util/Locale/LocaleJob013.java#JAPAN-basic -->
```java
System.out.println("Locale.JAPAN = " + Locale.JAPAN);
// => Locale.JAPAN = ja_JP
System.out.println("getLanguage() = " + Locale.JAPAN.getLanguage());
// => getLanguage() = ja
System.out.println("getCountry() = " + Locale.JAPAN.getCountry());
// => getCountry() = JP
System.out.println("toLanguageTag() = " + Locale.JAPAN.toLanguageTag());
// => toLanguageTag() = ja-JP
System.out.println("equals(new Locale(\"ja\", \"JP\")) = " + Locale.JAPAN.equals(new Locale("ja", "JP")));
// => equals(new Locale("ja", "JP")) = true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#JAPAN}}

## 参见

- {{Jref java.util.Locale#JAPANESE}}：日语语言常量
- {{Jref java.util.Locale#KOREA}}：韩国区域（`ko_KR`）
- {{Jref java.util.Locale#CHINA}}：中国大陆中文区域（`zh_CN`）
- [`Locale`](../index.md)：这个类型的全部成员
