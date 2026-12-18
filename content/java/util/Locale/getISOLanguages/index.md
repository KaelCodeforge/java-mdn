---
title: getISOLanguages()
compat: java.util.Locale#getISOLanguages
---

# getISOLanguages()

```java
public static String[] getISOLanguages()
```

## 描述

静态方法，返回全部 ISO 639 两字母语言代码的列表，可以直接拿来构造 `Locale`。

有两点值得留意：

- ISO 639 不是稳定标准，有些语言的代码变过。返回的列表同时包含新旧两种代码（例如 `"iw"` 与 `"he"`），方便老代码继续使用。
- `Locale` 支持最长达 8 个字符的语言代码，所以这个两字母列表并不包含所有可用于构造 `Locale` 的合法语言代码。

## 返回值

返回 `String[]`，每个元素是两位小写字母的语言代码。每次调用都返回一个新数组，修改数组内容不会影响下一次调用。

## 示例

**返回的语言代码列表**

<!-- doctest java/util/Locale/LocaleJob015.java#getISOLanguages-basic -->
```java
{
    String[] languages = Locale.getISOLanguages();
    List<String> list = Arrays.asList(languages);
    System.out.println("数量 -> " + languages.length);
// => 数量 -> 188
    System.out.println("包含 en -> " + list.contains("en"));
// => 包含 en -> true
    System.out.println("包含 zh -> " + list.contains("zh"));
// => 包含 zh -> true
    System.out.println("包含 ja -> " + list.contains("ja"));
// => 包含 ja -> true
    System.out.println("包含旧代码 iw（Hebrew） -> " + list.contains("iw"));
// => 包含旧代码 iw（Hebrew） -> true
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#getISOLanguages}}

## 参见

- {{Jref java.util.Locale#getISOCountries}} —— 两字母国家/地区代码列表
- {{Jref java.util.Locale#getLanguage}} —— 取出某个 Locale 的语言代码
- {{Jref java.util.Locale#forLanguageTag}} —— 从 BCP 47 语言标签构造 Locale
- [`Locale`](../index.md) —— 这个类型的全部成员
