---
title: BC
compat: java.util.GregorianCalendar#BC
---

# BC

```java
public static final int BC
```

## 描述

`GregorianCalendar` 的 **`BC`** 是 `ERA`（纪元）字段的取值之一，值为 `0`，表示公元前（before Christ，也称 BCE）。

在 `ERA` 字段里，年份从 `BC` 切换到 `AD` 时的序列是 `…、2 BC、1 BC、1 AD、2 AD、…`，中间没有年份 0。它是类常量，不需要创建日历实例就能访问。

## 字段值

类型 `int`，常量值为 `0`。`static final` 字段，属于类本身，赋值后不再改变。把 `ERA` 字段设为 `BC` 后，`YEAR` 字段表示公元前第几年；与它相对的公元取值见 {{Jref java.util.GregorianCalendar#AD}}。

## 示例

<!-- doctest java/util/GregorianCalendar/GregorianCalendarJob039.java#BC-basic -->
```java
GregorianCalendar bcCal = utc();
bcCal.set(Calendar.ERA, GregorianCalendar.BC);
bcCal.set(Calendar.YEAR, 44);
System.out.println("GregorianCalendar.BC -> " + GregorianCalendar.BC + "；Calendar.ERA 字段编号 -> " + Calendar.ERA);
// => GregorianCalendar.BC -> 0；Calendar.ERA 字段编号 -> 0
System.out.println("ERA 设为 BC 后 get(Calendar.ERA) -> " + bcCal.get(Calendar.ERA) + "，YEAR -> " + bcCal.get(Calendar.YEAR));
// => ERA 设为 BC 后 get(Calendar.ERA) -> 0，YEAR -> 44
```
<!-- /doctest -->

`GregorianCalendar.BC` 的值为 `0`；把 `ERA` 字段设为它并设置 `YEAR` 为 `44` 后，读回的 `ERA` 仍是 `0`，`YEAR` 仍是 `44`。

## 版本兼容性

{{Compat java.util.GregorianCalendar#BC}}

## 参见

- {{Jref java.util.GregorianCalendar#AD}}：公元的 `ERA` 取值
- {{Jref java.util.Calendar#ERA}}：纪元字段
- [`GregorianCalendar`](../index.md)：这个类型的全部成员
