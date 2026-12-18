---
title: CHINA
compat: java.util.Locale#CHINA
---

# CHINA

```java
public static final Locale CHINA
```

## 描述

`Locale.CHINA` 是表示中国大陆中文的区域常量，相当于 `new Locale("zh", "CN")`：语言为 `zh`，国家为 `CN`，`toString()` 得到 `zh_CN`。

它是“国家”类常量：同时指定了语言和国家，与 {{Jref java.util.Locale#SIMPLIFIED_CHINESE}} 表示同一个区域；{{Jref java.util.Locale#PRC}} 是与它等价的另一个常量名。

## 字段值

类型 `Locale`，是 `static final` 常量，赋值后不再改变。语言代码为 `zh`，国家代码为 `CN`；`toLanguageTag()` 为 `zh-CN`。

## 示例

<!-- doctest java/util/Locale/LocaleJob013.java#CHINA-basic -->
```java
System.out.println("Locale.CHINA = " + Locale.CHINA);
// => Locale.CHINA = zh_CN
System.out.println("getLanguage() = " + Locale.CHINA.getLanguage());
// => getLanguage() = zh
System.out.println("getCountry() = " + Locale.CHINA.getCountry());
// => getCountry() = CN
System.out.println("toLanguageTag() = " + Locale.CHINA.toLanguageTag());
// => toLanguageTag() = zh-CN
System.out.println("equals(new Locale(\"zh\", \"CN\")) = " + Locale.CHINA.equals(new Locale("zh", "CN")));
// => equals(new Locale("zh", "CN")) = true
System.out.println("equals(Locale.PRC) = " + Locale.CHINA.equals(Locale.PRC));
// => equals(Locale.PRC) = true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#CHINA}}

## 参见

- {{Jref java.util.Locale#PRC}}：与 `CHINA` 等价的区域常量
- {{Jref java.util.Locale#SIMPLIFIED_CHINESE}}：简体中文区域常量
- {{Jref java.util.Locale#TRADITIONAL_CHINESE}}：繁体中文区域常量（`zh_TW`）
- {{Jref java.util.Locale#CHINESE}}：中文语言常量
- [`Locale`](../index.md)：这个类型的全部成员
