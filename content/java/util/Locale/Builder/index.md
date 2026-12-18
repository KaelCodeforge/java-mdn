---
title: Builder
compat: java.util.Locale#Builder
---

# Builder

`Locale.Builder` 是 `Locale` 的构建器，用来从一连串 setter 配置的值构造 `Locale` 实例。与 `Locale` 的构造器不同，`Builder` 会检查每个 setter 设置的值是否满足 `Locale` 类定义的语法要求，因此由 `Builder` 创建的 `Locale` 一定是格式良好的，可以无损地转换成格式良好的 IETF BCP 47 语言标签。

## 语法

```java
public static final class Builder
```

## 描述

`Locale.Builder` 通过链式调用设置语言、文字（script）、地区（region）、变体（variant）和扩展（extension），最后调用 `build()` 得到 `Locale`：

```java
Locale aLocale = new Locale.Builder().setLanguage("sr").setScript("Latn").setRegion("RS").build();
```

**变体的语法限制**：`Locale` 类本身不对 `variant` 做语法检查，而 BCP 47 要求每个变体子标签是 5 到 8 个字母数字，或者一个数字加 3 个字母数字。`setVariant` 对不满足这个限制的值会抛 `IllformedLocaleException`。如果确实需要支持这种变体，只能用 `Locale` 构造器；但要记住这样创建出来的 `Locale` 在转成 BCP 47 语言标签时可能丢失变体信息。

除逐个设置字段外，还可以用 `setLanguageTag` 直接传入一个 BCP 47 语言标签来配置各字段，用 `setExtension` 设置扩展，用 `clear()` 把构建器重置为初始的空状态（构建器可以重复使用），用 `clearExtensions()` 清空扩展而保留语言、文字、地区和变体。

## 示例

**按 BCP 47 语法构造**

<!-- doctest java/util/Locale/LocaleJob013.java#Builder-basic -->
```java
Locale sr = new Locale.Builder().setLanguage("sr").setScript("Latn").setRegion("RS").build();
System.out.println("build -> " + sr);
// => build -> sr_RS_#Latn
System.out.println("language=" + sr.getLanguage() + ", script=" + sr.getScript() + ", country=" + sr.getCountry());
// => language=sr, script=Latn, country=RS
System.out.println("toLanguageTag = " + sr.toLanguageTag());
// => toLanguageTag = sr-Latn-RS
Locale fromTag = new Locale.Builder().setLanguageTag("zh-Hant-TW").build();
System.out.println("setLanguageTag 后 build = " + fromTag + "，tag=" + fromTag.toLanguageTag());
// => setLanguageTag 后 build = zh_TW_#Hant，tag=zh-Hant-TW
```
<!-- /doctest -->

**非法值抛 IllformedLocaleException，以及复用构建器**

<!-- doctest java/util/Locale/LocaleJob013.java#Builder-illformed -->
```java
try {
    new Locale.Builder().setLanguage("123");
} catch (IllformedLocaleException e) {
    System.out.println("setLanguage(123) -> " + e.getClass().getSimpleName());
// => setLanguage(123) -> IllformedLocaleException
}
try {
    new Locale.Builder().setVariant("abc");
} catch (IllformedLocaleException e) {
    System.out.println("setVariant(abc) -> " + e.getClass().getSimpleName());
// => setVariant(abc) -> IllformedLocaleException
}
Locale.Builder reusable = new Locale.Builder().setLanguage("en").setRegion("US");
System.out.println("reuse build = " + reusable.build());
// => reuse build = en_US
reusable.clear();
System.out.println("clear 后 build = [" + reusable.build() + "]");
// => clear 后 build = []
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#Builder}}

## 参见

- {{Jref java.util.Locale#Locale-String}}：不做语法检查的 `Locale` 构造器
- {{Jref java.util.Locale#forLanguageTag}}：直接从语言标签创建 `Locale`
- {{Jref java.util.Locale#toLanguageTag}}：把 `Locale` 转成 BCP 47 语言标签
- [`Locale`](../index.md)：这个类型的全部成员
