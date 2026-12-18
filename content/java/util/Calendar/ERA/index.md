---
title: ERA
compat: java.util.Calendar#ERA
---

# ERA

```java
public static final int ERA
```

## 描述

用于 `get` 和 `set` 的字段编号，表示纪元，例如儒略历中的 AD 或 BC。这个字段的取值是日历相关的，详见具体子类的文档。

## 字段值

类型 `int`，`final` 常量，值 `0`，是传给 `get` / `set` 的字段编号。字段取值由具体日历决定：公历 `GregorianCalendar` 用 `AD`（`1`）和 `BC`（`0`）。注意字段编号 `ERA` 也是 `0`，与公历中 `BC` 的取值 `0` 数值相同但含义不同。

## 示例

<!-- doctest java/util/Calendar/CalendarJob005Fields.java#era-basic -->
```java
Calendar calEra = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
calEra.clear();
calEra.set(2024, Calendar.JUNE, 15);
System.out.println("ERA = " + Calendar.ERA);
// => ERA = 0
System.out.println("2024 年的 ERA = " + calEra.get(Calendar.ERA) + "（AD = " + GregorianCalendar.AD + "）");
// => 2024 年的 ERA = 1（AD = 1）
calEra.set(Calendar.ERA, GregorianCalendar.BC);
calEra.set(Calendar.YEAR, 44);
System.out.println("设为 BC 44 年后 ERA = " + calEra.get(Calendar.ERA) + "（BC = " + GregorianCalendar.BC + "）");
// => 设为 BC 44 年后 ERA = 0（BC = 0）
System.out.println("BC 纪年换算成毫秒为负数 -> " + (calEra.getTimeInMillis() < 0));
// => BC 纪年换算成毫秒为负数 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#ERA}}

## 参见

- {{Jref java.util.Calendar#YEAR}}：年份字段，纪元与它一起决定年代
- [`GregorianCalendar`](../../GregorianCalendar/)：公历历法，定义了 `AD` / `BC` 取值
- {{Jref java.util.Calendar#get}}：读取 `ERA` 字段
- {{Jref java.util.Calendar#set}}：设置 `ERA` 字段
- [`Calendar`](../index.md)：这个类型的全部成员
