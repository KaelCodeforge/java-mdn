---
title: UK
compat: java.util.Locale#UK
---

# UK

```java
public static final Locale UK
```

## 描述

`Locale.UK` 是**英国英语**区域的常量，等价于 `new Locale("en", "GB")`，toString 为 `en_GB`。注意国家代码是 ISO 3166 的 `GB`，不是 `UK`。

## 字段值

类型 `Locale`，`public static final`，不可变。语言 `en`、国家 `GB`。与 `Locale.forLanguageTag("en-GB")` 得到的结果 `equals` 为 `true`。日期格式、货币、拼写习惯（如 `colour`）需要按英国习惯处理时用它。

## 示例

<!-- doctest java/util/Locale/LocaleJob014.java#UK-basic -->
```java
{
    Locale uk = Locale.UK;
    System.out.println("toString -> " + uk);
// => toString -> en_GB
    System.out.println("language -> " + uk.getLanguage() + ", country -> " + uk.getCountry());
// => language -> en, country -> GB
    System.out.println("equals forLanguageTag(\"en-GB\") -> "
            + uk.equals(Locale.forLanguageTag("en-GB")));
// => equals forLanguageTag("en-GB") -> true
    System.out.println("getDisplayCountry(Locale.US) -> " + uk.getDisplayCountry(Locale.US));
// => getDisplayCountry(Locale.US) -> United Kingdom
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#UK}}

## 参见

- {{Jref java.util.Locale#US}} —— 美国英语
- {{Jref java.util.Locale#getCountry}} —— 取出国家代码
- [`Locale`](../index.md) —— 这个类型的全部成员
