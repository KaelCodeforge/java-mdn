---
title: US
compat: java.util.Locale#US
---

# US

```java
public static final Locale US
```

## 描述

`Locale.US` 是**美国英语**区域的常量，等价于 `new Locale("en", "US")`，toString 为 `en_US`。

## 字段值

类型 `Locale`，`public static final`，不可变。语言 `en`、国家 `US`。与 `Locale.forLanguageTag("en-US")` 得到的结果 `equals` 为 `true`。规范保证 `Locale.getAvailableLocales()` 的结果里至少包含一个与它相等的实例。

## 示例

<!-- doctest java/util/Locale/LocaleJob014.java#US-basic -->
```java
{
    Locale us = Locale.US;
    System.out.println("toString -> " + us);
// => toString -> en_US
    System.out.println("language -> " + us.getLanguage() + ", country -> " + us.getCountry());
// => language -> en, country -> US
    System.out.println("equals forLanguageTag(\"en-US\") -> "
            + us.equals(Locale.forLanguageTag("en-US")));
// => equals forLanguageTag("en-US") -> true
    System.out.println("getDisplayCountry(Locale.CHINESE) -> " + us.getDisplayCountry(Locale.CHINESE));
// => getDisplayCountry(Locale.CHINESE) -> 美国
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#US}}

## 参见

- {{Jref java.util.Locale#UK}} —— 英国英语
- {{Jref java.util.Locale#getAvailableLocales}} —— 可用的全部区域
- [`Locale`](../index.md) —— 这个类型的全部成员
