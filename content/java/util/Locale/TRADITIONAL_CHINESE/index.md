---
title: TRADITIONAL_CHINESE
compat: java.util.Locale#TRADITIONAL_CHINESE
---

# TRADITIONAL_CHINESE

```java
public static final Locale TRADITIONAL_CHINESE
```

## 描述

`Locale.TRADITIONAL_CHINESE` 是**繁体中文（台湾）**区域的常量，等价于 `new Locale("zh", "TW")`，toString 为 `zh_TW`。

## 字段值

类型 `Locale`，`public static final`，不可变。语言 `zh`、国家 `TW`。`TAIWAN` 就是这个对象的别名，`Locale.TRADITIONAL_CHINESE == Locale.TAIWAN` 为 `true`，与其他值相等的 `Locale`（如 `new Locale("zh", "TW")`）也 `equals` 为 `true`。

## 示例

<!-- doctest java/util/Locale/LocaleJob014.java#TRADITIONAL_CHINESE-basic -->
```java
{
    Locale tc = Locale.TRADITIONAL_CHINESE;
    System.out.println("toString -> " + tc);
// => toString -> zh_TW
    System.out.println("language -> " + tc.getLanguage() + ", country -> " + tc.getCountry());
// => language -> zh, country -> TW
    System.out.println("equals Locale.TAIWAN -> " + tc.equals(Locale.TAIWAN));
// => equals Locale.TAIWAN -> true
    System.out.println("== Locale.TAIWAN -> " + (tc == Locale.TAIWAN));
// => == Locale.TAIWAN -> true
    System.out.println("getDisplayCountry(Locale.CHINESE) -> " + tc.getDisplayCountry(Locale.CHINESE));
// => getDisplayCountry(Locale.CHINESE) -> 台湾地区
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#TRADITIONAL_CHINESE}}

## 参见

- {{Jref java.util.Locale#TAIWAN}} —— 指向同一个对象的别名
- {{Jref java.util.Locale#SIMPLIFIED_CHINESE}} —— 简体中文（中国大陆）
- [`Locale`](../index.md) —— 这个类型的全部成员
