---
title: UNICODE_LOCALE_EXTENSION
compat: java.util.Locale#UNICODE_LOCALE_EXTENSION
---

# UNICODE_LOCALE_EXTENSION

```java
public static final char UNICODE_LOCALE_EXTENSION
```

## 描述

`Locale.UNICODE_LOCALE_EXTENSION` 是 Unicode 区域扩展（BCP 47 标签里的 `-u-` 部分，如 `en-US-u-ca-buddhist`）的键名常量，值为字符 `'u'`。

## 字段值

类型 `char`，`public static final`，值为 `'u'`（十进制 117）。它用于 {{Jref java.util.Locale#getExtension}} 查询 Unicode 扩展值，或传给 {{Jref java.util.Locale#Builder}} 的 `setExtension` 设置扩展；`getExtensionKeys()` 返回的集合里出现 `'u'` 就说明该区域带有 Unicode 扩展。与之相对的是私有扩展键 {{Jref java.util.Locale#PRIVATE_USE_EXTENSION}}（`'x'`）。

## 示例

<!-- doctest java/util/Locale/LocaleJob014.java#UNICODE_LOCALE_EXTENSION-basic -->
```java
{
    System.out.println("UNICODE_LOCALE_EXTENSION -> '" + Locale.UNICODE_LOCALE_EXTENSION + "' (int "
            + (int) Locale.UNICODE_LOCALE_EXTENSION + ")");
// => UNICODE_LOCALE_EXTENSION -> 'u' (int 117)
    Locale buddhist = Locale.forLanguageTag("en-US-u-ca-buddhist");
    System.out.println("extension 'u' -> " + buddhist.getExtension(Locale.UNICODE_LOCALE_EXTENSION));
// => extension 'u' -> ca-buddhist
    System.out.println("keys contains 'u' -> "
            + buddhist.getExtensionKeys().contains(Locale.UNICODE_LOCALE_EXTENSION));
// => keys contains 'u' -> true
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#UNICODE_LOCALE_EXTENSION}}

## 参见

- {{Jref java.util.Locale#getExtension}} —— 按 key 取出扩展值
- {{Jref java.util.Locale#getExtensionKeys}} —— 列出全部扩展键
- {{Jref java.util.Locale#PRIVATE_USE_EXTENSION}} —— 私有扩展键 `'x'`
- [`Locale`](../index.md) —— 这个类型的全部成员
