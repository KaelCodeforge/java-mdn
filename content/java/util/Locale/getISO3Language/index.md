---
title: getISO3Language()
compat: java.util.Locale#getISO3Language
---

# getISO3Language()

```java
public String getISO3Language()
```

## 描述

返回该 `Locale` 的语言对应的 ISO 639-2/T 三位小写字母缩写。语言是 ISO 639-1 两字母代码时换成对应的三位代码；构造时本来就给了三字母语言则原样返回；没有指定语言时返回空字符串。

语言代码没有对应的三位缩写时抛 `MissingResourceException`。

## 返回值

返回三位小写字母的语言代码，类型是 `String`。`Locale.ENGLISH` 返回 `"eng"`，`Locale.CHINESE` 返回 `"zho"`，`Locale.JAPANESE` 返回 `"jpn"`。`new Locale("fil").getISO3Language()` 这种三字母语言直接返回 `"fil"`。`Locale.ROOT` 或只指定了国家/地区的 `new Locale("", "GB")` 返回 `""`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 当前 Locale 的语言代码找不到对应的三位字母缩写 | `MissingResourceException` |

## 示例

**常见语言的三位代码**

<!-- doctest java/util/Locale/LocaleJob015.java#getISO3Language-basic -->
```java
{
    System.out.println("ENGLISH -> " + Locale.ENGLISH.getISO3Language());
// => ENGLISH -> eng
    System.out.println("CHINESE -> " + Locale.CHINESE.getISO3Language());
// => CHINESE -> zho
    System.out.println("JAPANESE -> " + Locale.JAPANESE.getISO3Language());
// => JAPANESE -> jpn
    System.out.println("FRENCH -> " + Locale.FRENCH.getISO3Language());
// => FRENCH -> fra
    System.out.println("三字母语言 fil -> " + new Locale("fil").getISO3Language());
// => 三字母语言 fil -> fil
    System.out.println("ROOT（无语言） -> [" + Locale.ROOT.getISO3Language() + "]");
// => ROOT（无语言） -> []
    System.out.println("_GB（无语言） -> [" + new Locale("", "GB").getISO3Language() + "]");
// => _GB（无语言） -> []
}
```
<!-- /doctest -->

**未知语言代码抛 MissingResourceException**

<!-- doctest java/util/Locale/LocaleJob015.java#getISO3Language-unknown -->
```java
{
    try {
        System.out.println(new Locale("xx").getISO3Language());
// => 异常类型 -> java.util.MissingResourceException
        System.out.println("未抛异常");
// => 异常消息 -> Couldn't find 3-letter language code for xx
    } catch (MissingResourceException ex) {
        System.out.println("异常类型 -> " + ex.getClass().getName());
        System.out.println("异常消息 -> " + ex.getMessage());
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#getISO3Language}}

## 参见

- {{Jref java.util.Locale#getLanguage}} —— 两位语言代码
- {{Jref java.util.Locale#getISO3Country}} —— 国家/地区的三位代码
- [`Locale`](../index.md) —— 这个类型的全部成员
