---
title: getISO3Country()
compat: java.util.Locale#getISO3Country
---

# getISO3Country()

```java
public String getISO3Country()
```

## 描述

返回该 `Locale` 的国家/地区对应的 ISO 3166-1 alpha-3 三位大写字母缩写：国家代码能对上 ISO 3166-1 alpha-2 两字母代码时，返回对应的三位代码；没指定国家/地区时返回空字符串。

国家代码不在 ISO 3166-1 表里（比如 `new Locale("en", "ZZ")`）时找不到对应的三位代码，抛 `MissingResourceException`。

## 返回值

返回三位大写字母的国家/地区代码，类型是 `String`。例如 `Locale.US.getISO3Country()` 是 `"USA"`，`Locale.CHINA.getISO3Country()` 是 `"CHN"`，`Locale.FRANCE.getISO3Country()` 是 `"FRA"`。`Locale.ENGLISH`、`Locale.ROOT` 这类没有国家/地区的 Locale 返回 `""`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 当前 Locale 的国家/地区代码找不到对应的三位字母缩写 | `MissingResourceException` |

## 示例

**常见国家的三位代码与缺失国家**

<!-- doctest java/util/Locale/LocaleJob015.java#getISO3Country-basic -->
```java
{
    System.out.println("US -> " + Locale.US.getISO3Country());
// => US -> USA
    System.out.println("CHINA -> " + Locale.CHINA.getISO3Country());
// => CHINA -> CHN
    System.out.println("JAPAN -> " + Locale.JAPAN.getISO3Country());
// => JAPAN -> JPN
    System.out.println("FRANCE -> " + Locale.FRANCE.getISO3Country());
// => FRANCE -> FRA
    System.out.println("ENGLISH（无国家） -> [" + Locale.ENGLISH.getISO3Country() + "]");
// => ENGLISH（无国家） -> []
    System.out.println("ROOT -> [" + Locale.ROOT.getISO3Country() + "]");
// => ROOT -> []
}
```
<!-- /doctest -->

**未知国家代码抛 MissingResourceException**

<!-- doctest java/util/Locale/LocaleJob015.java#getISO3Country-missing -->
```java
{
    try {
        System.out.println(new Locale("en", "ZZ").getISO3Country());
// => 异常类型 -> java.util.MissingResourceException
    } catch (MissingResourceException ex) {
        System.out.println("异常类型 -> " + ex.getClass().getName());
// => 异常消息 -> Couldn't find 3-letter country code for ZZ
        System.out.println("异常消息 -> " + ex.getMessage());
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#getISO3Country}}

## 参见

- {{Jref java.util.Locale#getCountry}} —— 两位国家/地区代码
- {{Jref java.util.Locale#getISO3Language}} —— 语言的三位代码
- {{Jref java.util.Locale#getDisplayCountry}} —— 给人看的国家名称
- [`Locale`](../index.md) —— 这个类型的全部成员
