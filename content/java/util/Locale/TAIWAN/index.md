---
title: TAIWAN
compat: java.util.Locale#TAIWAN
---

# TAIWAN

```java
public static final Locale TAIWAN
```

## 描述

`Locale.TAIWAN` 是**繁体中文（台湾）**区域的常量，等价于 `new Locale("zh", "TW")`，toString 为 `zh_TW`。

## 字段值

类型 `Locale`，`public static final`，不可变。语言 `zh`、国家 `TW`。源码里 `TAIWAN` 直接指向 `TRADITIONAL_CHINESE`，所以 `Locale.TAIWAN == Locale.TRADITIONAL_CHINESE` 为 `true`，两者可以互换使用。需要台湾地区的繁体中文区域设置时直接引用它。

## 示例

<!-- doctest java/util/Locale/LocaleJob014.java#TAIWAN-basic -->
```java
{
    Locale tw = Locale.TAIWAN;
    System.out.println("toString -> " + tw);
// => toString -> zh_TW
    System.out.println("language -> " + tw.getLanguage() + ", country -> " + tw.getCountry());
// => language -> zh, country -> TW
    System.out.println("equals new Locale(\"zh\", \"TW\") -> " + tw.equals(new Locale("zh", "TW")));
// => equals new Locale("zh", "TW") -> true
    System.out.println("== Locale.TRADITIONAL_CHINESE -> " + (tw == Locale.TRADITIONAL_CHINESE));
// => == Locale.TRADITIONAL_CHINESE -> true
    System.out.println("getDisplayCountry(Locale.US) -> " + tw.getDisplayCountry(Locale.US));
// => getDisplayCountry(Locale.US) -> Taiwan
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#TAIWAN}}

## 参见

- {{Jref java.util.Locale#TRADITIONAL_CHINESE}} —— 指向同一个对象的另一个名字
- {{Jref java.util.Locale#SIMPLIFIED_CHINESE}} —— 简体中文（中国大陆）
- [`Locale`](../index.md) —— 这个类型的全部成员
