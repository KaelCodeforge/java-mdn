---
title: getVariant()
compat: java.util.Locale#getVariant
---

# getVariant()

```java
public String getVariant()
```

## 描述

返回该 `Locale` 的变体（variant）代码，没有指定变体时返回空字符串。

变体区分大小写，例如三参数构造器 `new Locale("en", "US", "POSIX")` 的变体是 `"POSIX"`，`Locale.forLanguageTag("de-DE-1996")` 的变体是 `"1996"`。多个变体以 `_` 或 `-` 连接。

要给人看的变体名称，用 {{Jref java.util.Locale#getDisplayVariant}}。

## 返回值

返回变体代码，类型是 `String`；未定义时返回 `""`。

## 示例

**读取变体代码**

<!-- doctest java/util/Locale/LocaleJob015.java#getVariant-basic -->
```java
{
    System.out.println("new Locale(\"en\", \"US\", \"POSIX\") -> "
            + new Locale("en", "US", "POSIX").getVariant());
// => new Locale("en", "US", "POSIX") -> POSIX
    System.out.println("forLanguageTag(\"de-DE-1996\") -> "
            + Locale.forLanguageTag("de-DE-1996").getVariant());
// => forLanguageTag("de-DE-1996") -> 1996
    System.out.println("US -> [" + Locale.US.getVariant() + "]");
// => US -> []
    System.out.println("ROOT -> [" + Locale.ROOT.getVariant() + "]");
// => ROOT -> []
    Locale built = new Locale.Builder().setLanguage("en").setRegion("US").setVariant("POSIX").build();
    System.out.println("Builder variant -> " + built.getVariant());
// => Builder variant -> POSIX
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#getVariant}}

## 参见

- {{Jref java.util.Locale#getDisplayVariant}} —— 变体的显示名称
- {{Jref java.util.Locale#getLanguage}} —— 语言代码
- {{Jref java.util.Locale#getCountry}} —— 国家/地区代码
- [`Locale`](../index.md) —— 这个类型的全部成员
