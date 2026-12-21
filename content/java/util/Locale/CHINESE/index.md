---
title: CHINESE
compat: java.util.Locale#CHINESE
---

# CHINESE

```java
public static final Locale CHINESE
```

## 描述

`Locale.CHINESE` 是表示中文的 `Locale` 常量，相当于 `new Locale("zh")`：语言为 `zh`，国家（地区）为空字符串，`toString()` 得到 `zh`。

它只指定语言、不指定地区。需要区分简体和繁体时，用 {{Jref java.util.Locale#SIMPLIFIED_CHINESE}}（`zh_CN`）、{{Jref java.util.Locale#TRADITIONAL_CHINESE}}（`zh_TW`）或 {{Jref java.util.Locale#CHINA}} / {{Jref java.util.Locale#PRC}}。

## 字段值

类型 `Locale`，是 `static final` 常量，赋值后不再改变。对应的语言代码为 `zh`，国家代码为空字符串；`toLanguageTag()` 为 `zh`。

## 示例

<!-- doctest java/util/Locale/LocaleJob013.java#CHINESE-basic -->
```java
System.out.println("Locale.CHINESE = " + Locale.CHINESE);
// => Locale.CHINESE = zh
System.out.println("getLanguage() = " + Locale.CHINESE.getLanguage());
// => getLanguage() = zh
System.out.println("getCountry() = [" + Locale.CHINESE.getCountry() + "]");
// => getCountry() = []
System.out.println("toLanguageTag() = " + Locale.CHINESE.toLanguageTag());
// => toLanguageTag() = zh
System.out.println("equals(new Locale(\"zh\")) = " + Locale.CHINESE.equals(new Locale("zh")));
// => equals(new Locale("zh")) = true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#CHINESE}}

## 参见

- {{Jref java.util.Locale#CHINA}}：中国大陆中文区域（`zh_CN`）
- {{Jref java.util.Locale#PRC}}：与 `CHINA` 等价的中文区域常量
- {{Jref java.util.Locale#JAPANESE}}：日语语言常量
- [`Locale`](../index.md)：这个类型的全部成员
