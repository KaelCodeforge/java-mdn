---
title: getUnicodeLocaleAttributes()
compat: java.util.Locale#getUnicodeLocaleAttributes
---

# getUnicodeLocaleAttributes()

```java
public Set<String> getUnicodeLocaleAttributes()
```

## 描述

返回该 `Locale` 携带的 Unicode 区域属性（Unicode locale attributes）集合，没有属性时返回空集合。

## 返回值

返回 `Set<String>`：属性是 3 到 8 位字母数字的子标签，全部小写（例如 `en-US-u-attr1-attr2` 里的 `attr1`、`attr2`）。没有属性或没有任何扩展时返回空集合。返回的集合**不可修改**，调用 `add` 会抛 `UnsupportedOperationException`。

## 示例

**读取扩展里的属性**

<!-- doctest java/util/Locale/LocaleJob015.java#getUnicodeLocaleAttributes-basic -->
```java
{
    Locale loc = Locale.forLanguageTag("en-US-u-attr1-attr2-co-phonebk");
    System.out.println("attributes -> " + new TreeSet<>(loc.getUnicodeLocaleAttributes()));
// => attributes -> [attr1, attr2]
    System.out.println("keys -> " + new TreeSet<>(loc.getUnicodeLocaleKeys()));
// => keys -> [co]
    System.out.println("US -> " + Locale.US.getUnicodeLocaleAttributes());
// => US -> []
    System.out.println("ROOT -> " + Locale.ROOT.getUnicodeLocaleAttributes());
// => ROOT -> []
}
```
<!-- /doctest -->

**返回的集合不可修改**

<!-- doctest java/util/Locale/LocaleJob015.java#getUnicodeLocaleAttributes-unmodifiable -->
```java
{
    Locale loc = Locale.forLanguageTag("en-US-u-attr1");
    try {
        loc.getUnicodeLocaleAttributes().add("attr2");
    } catch (UnsupportedOperationException ex) {
        System.out.println("attributes 不可修改 -> " + ex.getClass().getName());
// => attributes 不可修改 -> java.lang.UnsupportedOperationException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#getUnicodeLocaleAttributes}}

## 参见

- {{Jref java.util.Locale#getUnicodeLocaleKeys}} —— 扩展里的关键字集合
- {{Jref java.util.Locale#getUnicodeLocaleType}} —— 按关键字取类型值
- {{Jref java.util.Locale#getExtension}} —— 按单字符键取原始扩展串
- {{Jref java.util.Locale#hasExtensions}} —— 是否带扩展
- [`Locale`](../index.md) —— 这个类型的全部成员
