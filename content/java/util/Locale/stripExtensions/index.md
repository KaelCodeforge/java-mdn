---
title: stripExtensions()
compat: java.util.Locale#stripExtensions
---

# stripExtensions()

```java
public Locale stripExtensions()
```

## 描述

返回该 `Locale` 去掉全部扩展之后的副本。如果当前 Locale 本来就没有扩展，直接返回它自己（同一个对象）。

## 返回值

返回 `Locale`：带扩展时返回一个不含扩展的新 `Locale`（语言、书写系统、国家/地区、变体保持不变）；没有扩展时返回 `this`，所以可以用 `==` 判断有没有做过拷贝。这里的扩展包含 Unicode 区域属性/关键字和私有使用子标签。

## 示例

**去掉扩展后的副本**

<!-- doctest java/util/Locale/LocaleJob015.java#stripExtensions-basic -->
```java
{
    Locale withExt = Locale.forLanguageTag("en-US-u-ca-gregory-x-foo");
    Locale stripped = withExt.stripExtensions();
    System.out.println("原 locale -> " + withExt);
// => 原 locale -> en_US_#u-ca-gregory-x-foo
    System.out.println("strip 后 -> " + stripped);
// => strip 后 -> en_US
    System.out.println("hasExtensions -> " + stripped.hasExtensions());
// => hasExtensions -> false
    System.out.println("equals forLanguageTag(\"en-US\") -> "
            + stripped.equals(Locale.forLanguageTag("en-US")));
// => equals forLanguageTag("en-US") -> true
    System.out.println("返回的是新对象 -> " + (stripped != withExt));
// => 返回的是新对象 -> true
}
```
<!-- /doctest -->

**没有扩展时返回自身**

<!-- doctest java/util/Locale/LocaleJob015.java#stripExtensions-identity -->
```java
{
    Locale plain = Locale.US;
    Locale result = plain.stripExtensions();
    System.out.println("无扩展时返回 this -> " + (result == plain));
// => 无扩展时返回 this -> true
    Locale withAttr = Locale.forLanguageTag("en-US-u-attr1");
    System.out.println("只有属性也算扩展 -> " + withAttr.hasExtensions());
// => 只有属性也算扩展 -> true
    System.out.println("strip 后 attributes -> " + withAttr.stripExtensions().getUnicodeLocaleAttributes());
// => strip 后 attributes -> []
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#stripExtensions}}

## 参见

- {{Jref java.util.Locale#hasExtensions}} —— 是否带扩展
- {{Jref java.util.Locale#getExtension}} —— 按单字符键取扩展值
- {{Jref java.util.Locale#getUnicodeLocaleKeys}} —— Unicode 区域关键字集合
- [`Locale`](../index.md) —— 这个类型的全部成员
