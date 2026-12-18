---
title: getCountry()
compat: java.util.Locale#getCountry
---

# getCountry()

```java
public String getCountry()
```

## 描述

返回该 `Locale` 的国家/地区代码。规范上应该是：空字符串、大写的 ISO 3166 两字母代码，或者 UN M.49 三位数字代码。没有指定国家/地区时返回空字符串。

例如 `Locale.US.getCountry()` 是 `"US"`，`Locale.SIMPLIFIED_CHINESE.getCountry()` 是 `"CN"`，只指定语言的 `Locale.ENGLISH.getCountry()` 是 `""`。`es-419` 这种 UN M.49 区域返回 `"419"`。构造器会把国家代码归一成大写，所以 `new Locale("en", "gb").getCountry()` 返回 `"GB"`。

要给人看的是国家名称（如 `中国`、`United States`），用 {{Jref java.util.Locale#getDisplayCountry}}。

## 返回值

返回国家/地区代码字符串（大写 ISO 3166 两字母代码或 UN M.49 三位数字代码）；未定义时返回 `""`。

## 示例

<!-- doctest java/util/Locale/LocaleJob014.java#getCountry-basic -->
```java
{
    System.out.println("US -> " + Locale.US.getCountry());
// => US -> US
    System.out.println("SIMPLIFIED_CHINESE -> " + Locale.SIMPLIFIED_CHINESE.getCountry());
// => SIMPLIFIED_CHINESE -> CN
    System.out.println("UK -> " + Locale.UK.getCountry());
// => UK -> GB
    System.out.println("ENGLISH -> [" + Locale.ENGLISH.getCountry() + "]");
// => ENGLISH -> []
    System.out.println("es-419 -> " + Locale.forLanguageTag("es-419").getCountry());
// => es-419 -> 419
    System.out.println("new Locale(\"en\", \"gb\") -> " + new Locale("en", "gb").getCountry());
// => new Locale("en", "gb") -> GB
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#getCountry}}

## 参见

- {{Jref java.util.Locale#getDisplayCountry}} —— 国家的显示名称
- {{Jref java.util.Locale#getLanguage}} —— 语言代码
- {{Jref java.util.Locale#getVariant}} —— 变体代码
- [`Locale`](../index.md) —— 这个类型的全部成员
