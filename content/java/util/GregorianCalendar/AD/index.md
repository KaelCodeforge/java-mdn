---
title: AD
compat: java.util.GregorianCalendar#AD
---

# AD

```java
public static final int AD
```

## 描述

`GregorianCalendar` 的 **`AD`** 是 `ERA`（纪元）字段的取值之一，值为 `1`，表示公元（Anno Domini，也称 CE，即共同时代）。

在 `ERA` 字段里，年份从 `BC` 切换到 `AD` 时的序列是 `…、2 BC、1 BC、1 AD、2 AD、…`，中间没有年份 0。它是类常量，不需要创建日历实例就能访问。

## 字段值

类型 `int`，常量值为 `1`。`static final` 字段，属于类本身，赋值后不再改变。设置或读取 `ERA` 字段时，`Calendar.ERA` 得到的就是这个值；与它相对的公元前取值见 {{Jref java.util.GregorianCalendar#BC}}。

## 示例

<!-- doctest java/util/GregorianCalendar/GregorianCalendarJob039.java#AD-basic -->
```java
GregorianCalendar adCal = utc();
adCal.set(Calendar.ERA, GregorianCalendar.AD);
adCal.set(Calendar.YEAR, 2024);
System.out.println("GregorianCalendar.AD -> " + GregorianCalendar.AD + "；Calendar.ERA 字段编号 -> " + Calendar.ERA);
// => GregorianCalendar.AD -> 1；Calendar.ERA 字段编号 -> 0
System.out.println("ERA 设为 AD 后 get(Calendar.ERA) -> " + adCal.get(Calendar.ERA));
// => ERA 设为 AD 后 get(Calendar.ERA) -> 1
```
<!-- /doctest -->

`GregorianCalendar.AD` 的值为 `1`；把 `ERA` 字段设为它之后，`get(Calendar.ERA)` 读回来的也是 `1`。

## 版本兼容性

{{Compat java.util.GregorianCalendar#AD}}

## 参见

- {{Jref java.util.GregorianCalendar#BC}}：公元前的 `ERA` 取值
- {{Jref java.util.Calendar#ERA}}：纪元字段
- [`GregorianCalendar`](../index.md)：这个类型的全部成员
