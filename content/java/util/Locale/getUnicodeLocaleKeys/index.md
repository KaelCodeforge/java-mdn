---
title: getUnicodeLocaleKeys()
compat: java.util.Locale#getUnicodeLocaleKeys
---

# getUnicodeLocaleKeys()

```java
public Set<String> getUnicodeLocaleKeys()
```

## 描述

返回该 `Locale` 定义的 Unicode 区域关键字（Unicode locale keys）集合，没有关键字时返回空集合。返回的集合不可变，且所有键都是小写。

## 返回值

返回 `Set<String>`，元素是两位小写字母 / 数字的关键字（例如 `th-TH-u-nu-thai-ca-buddhist` 里的 `nu`、`ca`）。没有 Unicode 区域关键字或没有扩展时返回空集合。返回的集合不可修改，调用 `add` 会抛 `UnsupportedOperationException`。

## 示例

**读取关键字与空集合**

<!-- doctest java/util/Locale/LocaleJob015.java#getUnicodeLocaleKeys-basic -->
```java
{
    Locale loc = Locale.forLanguageTag("th-TH-u-nu-thai-ca-buddhist");
    System.out.println("keys -> " + new TreeSet<>(loc.getUnicodeLocaleKeys()));
// => keys -> [ca, nu]
    System.out.println("new Locale(\"en\", \"US\") -> " + Locale.US.getUnicodeLocaleKeys());
// => new Locale("en", "US") -> []
    System.out.println("只有属性没有关键字 -> "
            + Locale.forLanguageTag("en-US-u-attr1").getUnicodeLocaleKeys());
// => 只有属性没有关键字 -> []
    Locale built = new Locale.Builder().setLanguage("ja").setUnicodeLocaleKeyword("nu", "fullwide").build();
    System.out.println("Builder keys -> " + new TreeSet<>(built.getUnicodeLocaleKeys()));
// => Builder keys -> [nu]
    try {
        built.getUnicodeLocaleKeys().add("x");
    } catch (UnsupportedOperationException ex) {
        System.out.println("keys 不可修改 -> " + ex.getClass().getName());
// => keys 不可修改 -> java.lang.UnsupportedOperationException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#getUnicodeLocaleKeys}}

## 参见

- {{Jref java.util.Locale#getUnicodeLocaleType}} —— 按关键字取类型值
- {{Jref java.util.Locale#getUnicodeLocaleAttributes}} —— 扩展里的属性集合
- {{Jref java.util.Locale#getExtension}} —— 按单字符键取原始扩展串
- {{Jref java.util.Locale#hasExtensions}} —— 是否带扩展
- [`Locale`](../index.md) —— 这个类型的全部成员
