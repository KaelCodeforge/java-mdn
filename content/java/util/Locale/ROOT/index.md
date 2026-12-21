---
title: ROOT
compat: java.util.Locale#ROOT
---

# ROOT

```java
public static final Locale ROOT
```

## 描述

`Locale.ROOT` 是**根区域**常量：语言、国家、变体字段全是空字符串 `""` 的 `Locale`。它是所有区域的基准，也是与语言、国家无关的中立区域，区域敏感操作需要不受运行环境文化影响的结果时用它。

## 字段值

类型 `Locale`，`public static final`，不可变。`toString()` 是空串；`getLanguage()`、`getCountry()`、`getVariant()` 都返回 `""`。任何字段全空的 `Locale` 都与它 `equals`，包括 `new Locale("", "")`，以及 `Locale.forLanguageTag("und")` 解析出来的结果（`und` 会被映射成空语言）。

做大小写转换、格式化等区域敏感操作时，如果希望结果稳定、不随默认区域变化，显式传 `Locale.ROOT` 比依赖 `Locale.getDefault()` 更可靠。

## 示例

<!-- doctest java/util/Locale/LocaleJob014.java#ROOT-basic -->
```java
System.out.println("ROOT.toString() -> [" + Locale.ROOT + "]");
// => ROOT.toString() -> []
System.out.println("language -> [" + Locale.ROOT.getLanguage() + "], country -> ["
        + Locale.ROOT.getCountry() + "], variant -> [" + Locale.ROOT.getVariant() + "]");
// => language -> [], country -> [], variant -> []
System.out.println("equals new Locale(\"\", \"\") -> " + Locale.ROOT.equals(new Locale("", "")));
// => equals new Locale("", "") -> true
System.out.println("forLanguageTag(\"und\") equals ROOT -> "
        + Locale.forLanguageTag("und").equals(Locale.ROOT));
// => forLanguageTag("und") equals ROOT -> true
System.out.println("getDisplayName(Locale.US) -> [" + Locale.ROOT.getDisplayName(Locale.US) + "]");
// => getDisplayName(Locale.US) -> []
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#ROOT}}

## 参见

- {{Jref java.util.Locale#getDefault}} —— 不指定区域时使用的默认值
- {{Jref java.util.Locale#forLanguageTag}} —— `und` 标签解析出来就是根区域
- [`Locale`](../index.md) —— 这个类型的全部成员
