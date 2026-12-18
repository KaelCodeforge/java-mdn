---
title: Locale(...)
compat: java.util.Locale#constructors
---

# Locale(...)

```java
public Locale(String language)
public Locale(String language, String country)
public Locale(String language, String country, String variant)
```

## 描述

`Locale` 的三个公开构造器用**语言**、**国家（地区）**和可选的**变体**创建区域对象。构造器会把语言值规范化为小写、国家值规范化为大写，但**不指定** script 和扩展；需要表达文字、扩展或需要严格校验 BCP 47 语法时，用 {{Jref java.util.Locale#Builder}} 或 {{Jref java.util.Locale#forLanguageTag}}。

- 单参数重载：只指定语言，国家与变体都是空字符串。
- 双参数重载：指定语言和国家，变体为空字符串。
- 三参数重载：同时指定语言、国家和变体。其中 `("ja", "JP", "JP")` 和 `("th", "TH", "TH")` 两种情况会被特殊处理，分别自动加上 `u-ca-japanese` 与 `u-nu-thai` 扩展。

为了向后兼容，构造器对输入**不做任何语法检查**：传入不符合 BCP 47 的值也能构造出对象，只是这样的对象转成 BCP 47 语言标签时可能丢失信息。另外，构造器一直把三个语言代码转换成旧的废弃形式：`he` 映射为 `iw`，`yi` 映射为 `ji`，`id` 映射为 `in`；`getLanguage` 与 `toString` 返回旧代码，而 `toLanguageTag` 返回新代码。

## 参数

<dl class="api-list">
<dt><code>language</code></dt>
<dd>ISO 639 的 alpha-2 或 alpha-3 语言代码，或最长 8 个字符的语言子标签。构造器把它规范化为小写。</dd>
<dt><code>country</code></dt>
<dd>ISO 3166 的 alpha-2 国家代码，或 UN M.49 的三位数字地区代码。构造器把它规范化为大写。</dd>
<dt><code>variant</code></dt>
<dd>表示区域变体的任意值，区分大小写。多个变体按重要性从高到低用下划线分隔。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 三参数构造器中 `language`、`country`、`variant` 任一为 `null` | `NullPointerException` |
| 双参数构造器中 `language` 或 `country` 为 `null` | `NullPointerException` |
| 单参数构造器中 `language` 为 `null` | `NullPointerException` |

## 示例

**三个重载的基本用法**

<!-- doctest java/util/Locale/LocaleJob013.java#constructors-basic -->
```java
Locale onlyLang = new Locale("fr");
Locale langCountry = new Locale("fr", "CA");
Locale full = new Locale("zh", "CN", "Hans");
System.out.println("new Locale(\"fr\") -> " + onlyLang + "，country=[" + onlyLang.getCountry() + "]");
// => new Locale("fr") -> fr，country=[]
System.out.println("new Locale(\"fr\", \"CA\") -> " + langCountry + "，tag=" + langCountry.toLanguageTag());
// => new Locale("fr", "CA") -> fr_CA，tag=fr-CA
System.out.println("new Locale(\"zh\", \"CN\", \"Hans\") -> " + full + "，variant=" + full.getVariant());
// => new Locale("zh", "CN", "Hans") -> zh_CN_Hans，variant=Hans
```
<!-- /doctest -->

**大小写规范化和遗留语言代码映射**

<!-- doctest java/util/Locale/LocaleJob013.java#constructors-normalize -->
```java
Locale mixed = new Locale("EN", "us");
System.out.println("(\"EN\", \"us\") 规范化 -> " + mixed.getLanguage() + "_" + mixed.getCountry());
// => ("EN", "us") 规范化 -> en_US
Locale legacyHe = new Locale("he");
Locale legacyYi = new Locale("yi");
Locale legacyId = new Locale("id", "ID");
System.out.println("he -> getLanguage() = " + legacyHe.getLanguage() + "，toLanguageTag = " + legacyHe.toLanguageTag());
// => he -> getLanguage() = iw，toLanguageTag = he
System.out.println("yi -> getLanguage() = " + legacyYi.getLanguage() + "，toLanguageTag = " + legacyYi.toLanguageTag());
// => yi -> getLanguage() = ji，toLanguageTag = yi
System.out.println("id/ID -> getLanguage() = " + legacyId.getLanguage() + "，toLanguageTag = " + legacyId.toLanguageTag());
// => id/ID -> getLanguage() = in，toLanguageTag = id-ID
```
<!-- /doctest -->

**传入 null 抛 NullPointerException**

<!-- doctest java/util/Locale/LocaleJob013.java#constructors-null -->
```java
try {
    new Locale(null);
} catch (NullPointerException e) {
    System.out.println("new Locale(null) -> " + e.getClass().getSimpleName());
// => new Locale(null) -> NullPointerException
}
try {
    new Locale("en", null);
} catch (NullPointerException e) {
    System.out.println("new Locale(en, null) -> " + e.getClass().getSimpleName());
// => new Locale(en, null) -> NullPointerException
}
try {
    new Locale("en", "US", null);
} catch (NullPointerException e) {
    System.out.println("new Locale(en, US, null) -> " + e.getClass().getSimpleName());
// => new Locale(en, US, null) -> NullPointerException
}
```
<!-- /doctest -->

**特殊组合自动生成扩展**

<!-- doctest java/util/Locale/LocaleJob013.java#constructors-special -->
```java
Locale jaJpJp = new Locale("ja", "JP", "JP");
System.out.println("ja_JP_JP -> " + jaJpJp + "，u 扩展 = " + jaJpJp.getExtension('u'));
// => ja_JP_JP -> ja_JP_JP_#u-ca-japanese，u 扩展 = ca-japanese
Locale thThTh = new Locale("th", "TH", "TH");
System.out.println("th_TH_TH -> " + thThTh + "，u 扩展 = " + thThTh.getExtension('u'));
// => th_TH_TH -> th_TH_TH_#u-nu-thai，u 扩展 = nu-thai
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#Locale-String, java.util.Locale#Locale-String-String, java.util.Locale#Locale-String-String-String}}

## 参见

- {{Jref java.util.Locale#Builder}}：按 BCP 47 语法构造，可指定 script 与扩展
- {{Jref java.util.Locale#forLanguageTag}}：从 BCP 47 语言标签创建 `Locale`
- {{Jref java.util.Locale#getLanguage}}：读取语言代码
- {{Jref java.util.Locale#getCountry}}：读取国家代码
- [`Locale`](../index.md)：这个类型的全部成员
