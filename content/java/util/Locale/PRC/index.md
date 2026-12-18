---
title: PRC
compat: java.util.Locale#PRC
---

# PRC

```java
public static final Locale PRC
```

## 描述

`Locale.PRC` 是表示中国大陆（People's Republic of China）的区域常量，相当于 `new Locale("zh", "CN")`：语言为 `zh`，国家为 `CN`，`toString()` 得到 `zh_CN`。

它是“国家”类常量，与 {{Jref java.util.Locale#CHINA}}、{{Jref java.util.Locale#SIMPLIFIED_CHINESE}} 表示同一个区域（`zh_CN`），两者可以互换。

## 字段值

类型 `Locale`，是 `static final` 常量，赋值后不再改变。语言代码为 `zh`，国家代码为 `CN`；`toLanguageTag()` 为 `zh-CN`。

## 示例

<!-- doctest java/util/Locale/LocaleJob013.java#PRC-basic -->
```java
System.out.println("Locale.PRC = " + Locale.PRC);
// => Locale.PRC = zh_CN
System.out.println("getLanguage() = " + Locale.PRC.getLanguage());
// => getLanguage() = zh
System.out.println("getCountry() = " + Locale.PRC.getCountry());
// => getCountry() = CN
System.out.println("toLanguageTag() = " + Locale.PRC.toLanguageTag());
// => toLanguageTag() = zh-CN
System.out.println("equals(new Locale(\"zh\", \"CN\")) = " + Locale.PRC.equals(new Locale("zh", "CN")));
// => equals(new Locale("zh", "CN")) = true
System.out.println("equals(Locale.CHINA) = " + Locale.PRC.equals(Locale.CHINA));
// => equals(Locale.CHINA) = true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#PRC}}

## 参见

- {{Jref java.util.Locale#CHINA}}：与 `PRC` 等价的区域常量
- {{Jref java.util.Locale#SIMPLIFIED_CHINESE}}：简体中文区域常量
- {{Jref java.util.Locale#CHINESE}}：中文语言常量
- [`Locale`](../index.md)：这个类型的全部成员
