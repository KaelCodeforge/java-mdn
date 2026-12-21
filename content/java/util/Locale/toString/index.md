---
title: toString()
compat: java.util.Locale#toString
---

# toString()

```java
public final String toString()
```

## 描述

返回 `Locale` 对象的字符串表示，由语言、国家/地区、变体、书写系统和扩展组成，主要用于调试。

这个方法面向调试和兼容旧用法；需要可交换的字符串表示请用 {{Jref java.util.Locale#toLanguageTag}}。

## 返回值

返回 `String`，大致格式为：

```
language + "_" + country + "_" + (variant + "_#" | "#") + script + "-" + extensions
```

语言总是小写，国家/地区总是大写，书写系统首字母大写，扩展总是小写；扩展和私有使用子标签按规范顺序排列。几个具体规则：

- 既没有书写系统也没有扩展时，结果与早期版本的 `language_COUNTRY_VARIANT` 形式相同（如 `en_US`、`en_US_POSIX`）。
- 语言和国家/地区都缺失时返回空字符串，即使有变体、书写系统或扩展（Locale 不能只有变体）。
- 有书写系统或扩展而变体缺失时，`#` 前面不加下划线（如 `zh_CN_#Hans`）。
- 语言缺失但有国家/地区时以 `_` 开头（如 `_GB`）；国家/地区为空但有变体时会出现两个连续下划线（如 `de__POSIX`）。

## 示例

**基础形式的拼接**

<!-- doctest java/util/Locale/LocaleJob015.java#toString-basic -->
```java
{
    System.out.println("US -> " + Locale.US);
// => US -> en_US
    System.out.println("FRANCE -> " + Locale.FRANCE);
// => FRANCE -> fr_FR
    System.out.println("SIMPLIFIED_CHINESE -> " + Locale.SIMPLIFIED_CHINESE);
// => SIMPLIFIED_CHINESE -> zh_CN
    System.out.println("ROOT -> [" + Locale.ROOT + "]");
// => ROOT -> []
    System.out.println("ENGLISH -> " + Locale.ENGLISH);
// => ENGLISH -> en
    System.out.println("new Locale(\"en\", \"US\", \"POSIX\") -> " + new Locale("en", "US", "POSIX"));
// => new Locale("en", "US", "POSIX") -> en_US_POSIX
    System.out.println("new Locale(\"\", \"GB\") -> " + new Locale("", "GB"));
// => new Locale("", "GB") -> _GB
    System.out.println("new Locale(\"de\", \"\", \"POSIX\") -> " + new Locale("de", "", "POSIX"));
// => new Locale("de", "", "POSIX") -> de__POSIX
}
```
<!-- /doctest -->

**带书写系统和扩展时的形式**

<!-- doctest java/util/Locale/LocaleJob015.java#toString-script-ext -->
```java
{
    System.out.println("zh-Hans-CN -> " + Locale.forLanguageTag("zh-Hans-CN"));
// => zh-Hans-CN -> zh_CN_#Hans
    System.out.println("zh-Hant-TW-x-java -> " + Locale.forLanguageTag("zh-Hant-TW-x-java"));
// => zh-Hant-TW-x-java -> zh_TW_#Hant_x-java
    System.out.println("th-TH-u-nu-thai -> " + Locale.forLanguageTag("th-TH-u-nu-thai"));
// => th-TH-u-nu-thai -> th_TH_#u-nu-thai
    System.out.println("zh-CN-u-ca-chinese -> " + Locale.forLanguageTag("zh-CN-u-ca-chinese"));
// => zh-CN-u-ca-chinese -> zh_CN_#u-ca-chinese
    System.out.println("只有私有扩展 x-java（无语言和国家） -> [" + Locale.forLanguageTag("x-java") + "]");
// => 只有私有扩展 x-java（无语言和国家） -> []
    Locale built = new Locale.Builder().setLanguage("zh").setScript("Hans").setRegion("CN").build();
    System.out.println("Builder zh-Hans-CN -> " + built);
// => Builder zh-Hans-CN -> zh_CN_#Hans
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#toString}}

## 参见

- {{Jref java.util.Locale#toLanguageTag}} —— 标准的 BCP 47 语言标签表示
- {{Jref java.util.Locale#forLanguageTag}} —— 从语言标签构造 Locale
- {{Jref java.util.Locale#getDisplayName}} —— 给人看的可读名称
- [`Locale`](../index.md) —— 这个类型的全部成员
