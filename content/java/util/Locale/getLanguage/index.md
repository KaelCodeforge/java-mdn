---
title: getLanguage()
compat: java.util.Locale#getLanguage
---

# getLanguage()

```java
public String getLanguage()
```

## 描述

返回该 `Locale` 的语言代码：通常是 ISO 639 的两字母小写代码，没有指定语言时返回空字符串。构造器会把传入的语言代码归一成小写。

### 已变更语言的旧代码

ISO 639 不是稳定标准，有些语言的代码改过。`Locale` 的构造器同时认得新旧代码，但 `getLanguage()` **总是返回旧代码**：`new Locale("he").getLanguage()` 返回 `"iw"`，`"id"` 返回 `"in"`，`"yi"` 返回 `"ji"`。

因此判断某个语言时不要直接和字符串 `"he"` 比较，而应该拿同一个构造器归一后的结果来比：

```java
if (locale.getLanguage().equals(new Locale("he").getLanguage())) { /* ... */ }
```

## 返回值

返回语言代码，类型是 `String`；未定义时返回 `""`。`Locale.US.getLanguage()` 是 `"en"`，`Locale.CHINESE.getLanguage()` 是 `"zh"`，`Locale.ROOT.getLanguage()` 是 `""`。

## 示例

**常见语言代码**

<!-- doctest java/util/Locale/LocaleJob015.java#getLanguage-basic -->
```java
{
    System.out.println("US -> " + Locale.US.getLanguage());
// => US -> en
    System.out.println("CHINESE -> " + Locale.CHINESE.getLanguage());
// => CHINESE -> zh
    System.out.println("new Locale(\"fr\", \"CA\") -> " + new Locale("fr", "CA").getLanguage());
// => new Locale("fr", "CA") -> fr
    System.out.println("ROOT -> [" + Locale.ROOT.getLanguage() + "]");
// => ROOT -> []
    System.out.println("new Locale(\"\", \"GB\") -> [" + new Locale("", "GB").getLanguage() + "]");
// => new Locale("", "GB") -> []
    System.out.println("构造器归一成小写 -> " + new Locale("EN", "us").getLanguage());
// => 构造器归一成小写 -> en
}
```
<!-- /doctest -->

**旧代码的归一行为与正确比较方式**

<!-- doctest java/util/Locale/LocaleJob015.java#getLanguage-old-code -->
```java
{
    System.out.println("new Locale(\"he\") -> " + new Locale("he").getLanguage());
// => new Locale("he") -> iw
    System.out.println("new Locale(\"iw\") -> " + new Locale("iw").getLanguage());
// => new Locale("iw") -> iw
    System.out.println("getLanguage().equals(\"he\") -> " + new Locale("he").getLanguage().equals("he"));
// => getLanguage().equals("he") -> false
    System.out.println("与 new Locale(\"he\") 的 getLanguage 相等 -> "
            + new Locale("he").getLanguage().equals(new Locale("he").getLanguage()));
// => 与 new Locale("he") 的 getLanguage 相等 -> true
    System.out.println("new Locale(\"id\") -> " + new Locale("id").getLanguage());
// => new Locale("id") -> in
    System.out.println("new Locale(\"in\") -> " + new Locale("in").getLanguage());
// => new Locale("in") -> in
    System.out.println("new Locale(\"yi\") -> " + new Locale("yi").getLanguage());
// => new Locale("yi") -> ji
    System.out.println("new Locale(\"ji\") -> " + new Locale("ji").getLanguage());
// => new Locale("ji") -> ji
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#getLanguage}}

## 参见

- {{Jref java.util.Locale#getISO3Language}} —— 语言的三位字母代码
- {{Jref java.util.Locale#getScript}} —— 书写系统代码
- {{Jref java.util.Locale#getCountry}} —— 国家/地区代码
- {{Jref java.util.Locale#getDisplayLanguage}} —— 给人看的语言名称
- [`Locale`](../index.md) —— 这个类型的全部成员
