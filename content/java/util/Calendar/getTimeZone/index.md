---
title: getTimeZone()
compat: java.util.Calendar#getTimeZone
---

# getTimeZone()

```java
public TimeZone getTimeZone()
```

## 描述

获取本 `Calendar` 关联的时区对象。返回的是日历内部持有的 `TimeZone` 引用：通过构造函数或 {{Jref java.util.Calendar#setTimeZone}} 传入的是哪个对象，这里返回的就是同一个对象，因此直接修改它的规则也会影响日历的字段计算。

## 返回值

返回与本 `Calendar` 关联的 `TimeZone` 对象，即构造或 `setTimeZone` 时传入的同一实例，不会为 `null`。

## 示例

<!-- doctest java/util/Calendar/CalendarJob008Methods.java#getTimeZone-basic -->
```java
TimeZone shanghai = TimeZone.getTimeZone("Asia/Shanghai");
Calendar zoneCal = Calendar.getInstance(shanghai, Locale.US);
System.out.println("初始时区 = " + zoneCal.getTimeZone().getID());
// => 初始时区 = Asia/Shanghai
System.out.println("返回构造时传入的实例 = " + (zoneCal.getTimeZone() == shanghai));
// => 返回构造时传入的实例 = true
TimeZone utc = TimeZone.getTimeZone("UTC");
zoneCal.setTimeZone(utc);
System.out.println("setTimeZone 后 = " + zoneCal.getTimeZone().getID());
// => setTimeZone 后 = UTC
System.out.println("与传入对象相同 = " + (zoneCal.getTimeZone() == utc));
// => 与传入对象相同 = true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#getTimeZone}}

## 参见

- {{Jref java.util.Calendar#setTimeZone}}：设置日历使用的时区
- {{Jref java.util.Calendar#getTimeInMillis}}：读取当前时间值
- [`Calendar`](../index.md)：这个类型的全部成员
