---
title: getISOCountries()
compat: java.util.Locale#getISOCountries
---

# getISOCountries()

```java
public static String[] getISOCountries()
```

## 描述

静态方法，返回全部 ISO 3166 两字母国家/地区代码的列表，可以直接拿来构造 `Locale`。

注意这个列表**不是**所有可用于 `Locale` 的地区代码：`Locale` 还支持 UN M.49 三位数字地区代码（如 `"419"`），它们不在返回的数组里。

## 返回值

返回 `String[]`，每个元素是两位大写字母的国家/地区代码（如 `"US"`、`"CN"`、`"GB"`）。每次调用都返回一个新数组，修改数组内容不会影响下一次调用。

## 示例

**用返回的国家代码构造 Locale**

<!-- doctest java/util/Locale/LocaleJob015.java#getISOCountries-basic -->
```java
{
    String[] countries = Locale.getISOCountries();
    List<String> list = Arrays.asList(countries);
    System.out.println("数量 -> " + countries.length);
// => 数量 -> 250
    System.out.println("包含 US -> " + list.contains("US"));
// => 包含 US -> true
    System.out.println("包含 CN -> " + list.contains("CN"));
// => 包含 CN -> true
    System.out.println("包含 GB -> " + list.contains("GB"));
// => 包含 GB -> true
    System.out.println("用返回的代码构造 Locale -> " + new Locale("en", "CH").getDisplayCountry(Locale.US));
// => 用返回的代码构造 Locale -> Switzerland
}
```
<!-- /doctest -->

**返回的是拷贝数组**

<!-- doctest java/util/Locale/LocaleJob015.java#getISOCountries-copy -->
```java
{
    String[] first = Locale.getISOCountries();
    String original = first[0];
    first[0] = "XX";
    System.out.println("修改返回的数组不影响下一次调用 -> "
            + !Locale.getISOCountries()[0].equals("XX"));
// => 修改返回的数组不影响下一次调用 -> true
    System.out.println("下一次调用首元素与原值相同 -> "
            + Locale.getISOCountries()[0].equals(original));
// => 下一次调用首元素与原值相同 -> true
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#getISOCountries}}

## 参见

- {{Jref java.util.Locale#getISOLanguages}} —— 两字母语言代码列表
- {{Jref java.util.Locale#getCountry}} —— 取出某个 Locale 的国家/地区代码
- {{Jref java.util.Locale#forLanguageTag}} —— 从 BCP 47 语言标签构造 Locale
- [`Locale`](../index.md) —— 这个类型的全部成员
