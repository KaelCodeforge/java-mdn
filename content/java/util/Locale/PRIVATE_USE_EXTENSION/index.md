---
title: PRIVATE_USE_EXTENSION
compat: java.util.Locale#PRIVATE_USE_EXTENSION
---

# PRIVATE_USE_EXTENSION

```java
public static final char PRIVATE_USE_EXTENSION
```

## 描述

`Locale.PRIVATE_USE_EXTENSION` 是 BCP 47 私有使用扩展（private use extension）的键，值为字符 `'x'`。在 `Locale` 的扩展映射里，用这个键存放不属于语言标识的私有扩展信息，对应的语言标签片段形如 `x-...`。

它的值和 `getExtension(char)`、`Builder.setExtension(char, String)` 的参数键配合使用，例如 `new Locale.Builder().setExtension(Locale.PRIVATE_USE_EXTENSION, "java")` 会生成带 `x-java` 扩展的区域。另一个扩展键是 {{Jref java.util.Locale#UNICODE_LOCALE_EXTENSION}}（`'u'`）。

## 字段值

类型 `char`，是 `static final` 常量，值 `'x'`（码点 120）。扩展的合法值由 `SUBTAG ('-' SUBTAG)*` 组成，每个子标签为 1 到 8 个字母数字（`x` 键允许单字符子标签）。

## 示例

<!-- doctest java/util/Locale/LocaleJob013.java#PRIVATE_USE_EXTENSION-basic -->
```java
System.out.println("字段类型 char，值 = '" + Locale.PRIVATE_USE_EXTENSION + "'，码点 = " + (int) Locale.PRIVATE_USE_EXTENSION);
// => 字段类型 char，值 = 'x'，码点 = 120
Locale withPrivate = new Locale.Builder()
        .setLanguage("en")
        .setExtension(Locale.PRIVATE_USE_EXTENSION, "java")
        .build();
System.out.println("Builder 用该键加扩展 -> " + withPrivate.toLanguageTag());
// => Builder 用该键加扩展 -> en-x-java
System.out.println("getExtension('x') = " + withPrivate.getExtension(Locale.PRIVATE_USE_EXTENSION));
// => getExtension('x') = java
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#PRIVATE_USE_EXTENSION}}

## 参见

- {{Jref java.util.Locale#UNICODE_LOCALE_EXTENSION}}：Unicode locale 扩展键 `'u'`
- {{Jref java.util.Locale#Builder}}：用 `setExtension` 设置扩展
- {{Jref java.util.Locale#getExtension}}：按键读取扩展值
- [`Locale`](../index.md)：这个类型的全部成员
