---
title: toLocaleString()
compat: java.util.Date#toLocaleString
---

# toLocaleString()

```java
public String toLocaleString()
```

## 描述

`Date` 的 **`toLocaleString()`** 方法按与应用运行环境相符的、依赖具体实现的格式生成此 `Date` 对象的字符串表示；它追求的是对本地用户“眼熟”，语义上类似 ISO C `strftime()` 的 `"%c"` 格式。

输出的具体格式、日期顺序和时区都取决于默认 `Locale`、默认 `TimeZone` 和格式化实现，不适合用来做可移植的解析或断言。此方法已废弃，新代码应使用 `DateFormat.getDateTimeInstance()` 或 `DateTimeFormatter`。

## 返回值

返回按本地习惯格式化后的日期字符串，类型为 `String`，从不返回 `null`；内容随默认区域设置变化。

## 示例

**输出随默认 Locale 与时区变化**

<!-- doctest java/util/Date/DateJob036Methods.java#toLocaleString-basic -->
```java
Date local = new Date(124, 2, 15, 13, 45, 30);
System.out.println("Locale.US + UTC -> " + local.toLocaleString());
// => Locale.US + UTC -> Mar 15, 2024 1:45:30 PM
Locale.setDefault(Locale.FRANCE);
TimeZone.setDefault(TimeZone.getTimeZone("Europe/Paris"));
System.out.println("Locale.FRANCE + Europe/Paris -> " + new Date(124, 2, 15, 13, 45, 30).toLocaleString());
// => Locale.FRANCE + Europe/Paris -> 15 mars 2024 13:45:30
Locale.setDefault(Locale.US);
TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Date#toLocaleString}}

## 参见

- {{Jref java.util.Date#toString}} —— 固定英文格式、使用本地时区
- {{Jref java.util.Date#toGMTString}} —— 固定英文格式、使用 GMT
- [`Date`](../index.md) —— 这个类型的全部成员
