---
title: hashCode()
compat: java.util.Calendar#hashCode
---

# hashCode()

```java
public int hashCode()
```

## 描述

返回本日历的哈希码。计算所用状态与 {{Jref java.util.Calendar#equals}} 保持一致：时间值、宽松模式、一周首日、首周最少天数以及时区都参与其中，因此两个 `equals` 判定相等的 `Calendar` 一定具有相同的哈希码，可以把日历对象放进 `HashMap`、`HashSet` 等集合。

## 返回值

返回本 `Calendar` 的哈希码，类型为 `int`；状态相同的两个日历哈希码相等，时间值、宽松模式、一周首日、首周最少天数或时区不同时通常不同。

## 示例

<!-- doctest java/util/Calendar/CalendarJob008Methods.java#hashCode-basic -->
```java
Calendar hashA = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
hashA.clear();
hashA.set(2024, Calendar.JUNE, 15, 10, 30, 0);
Calendar hashB = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
hashB.clear();
hashB.set(2024, Calendar.JUNE, 15, 10, 30, 0);
System.out.println("相同设置 equals = " + hashA.equals(hashB));
// => 相同设置 equals = true
System.out.println("相同设置 hashCode 相等 = " + (hashA.hashCode() == hashB.hashCode()));
// => 相同设置 hashCode 相等 = true
hashB.set(Calendar.YEAR, 2025);
System.out.println("年份不同后 hashCode 相等 = " + (hashA.hashCode() == hashB.hashCode()));
// => 年份不同后 hashCode 相等 = false
Calendar hashC = new GregorianCalendar(TimeZone.getTimeZone("Asia/Tokyo"), Locale.US);
hashC.setTimeInMillis(hashA.getTimeInMillis());
System.out.println("仅时区不同 equals = " + hashA.equals(hashC)
        + ", hashCode 相等 = " + (hashA.hashCode() == hashC.hashCode()));
// => 仅时区不同 equals = false, hashCode 相等 = false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#hashCode}}

## 参见

- {{Jref java.util.Calendar#equals}}：判断两个日历是否相等
- {{Jref java.util.Calendar#compareTo}}：比较两个日历的时间值
- [`Calendar`](../index.md)：这个类型的全部成员
