---
title: getGregorianChange()
compat: java.util.GregorianCalendar#getGregorianChange
---

# getGregorianChange()

```java
public final Date getGregorianChange()
```

## 描述

`GregorianCalendar` 的 **`getGregorianChange`** 返回当前日历的**公历改历日期**，即从儒略历切换到公历的时间点。

改历日期是公历日历在儒略历与公历之间切换的分界点，默认是公历 1582 年 10 月 15 日（对应毫秒值 `-12219292800000L`）；在这一天之前的日期按儒略历规则计算。把改历日期设为 `new Date(Long.MIN_VALUE)` 可以得到纯公历日历，设为 `new Date(Long.MAX_VALUE)` 可以得到纯儒略历日历，修改方法见 `setGregorianChange`。

## 返回值

返回表示当前改历日期的 `Date` 对象。每次调用都会返回一个**新的 `Date` 副本**：修改返回的 `Date` 不会改变日历本身保存的改历日期。

## 示例

<!-- doctest java/util/GregorianCalendar/GregorianCalendarJob039.java#getGregorianChange-basic -->
```java
GregorianCalendar changeCal = utc();
System.out.println("默认改历日期毫秒值 -> " + changeCal.getGregorianChange().getTime());
// => 默认改历日期毫秒值 -> -12219292800000
changeCal.setGregorianChange(new Date(Long.MIN_VALUE));
System.out.println("设为 Long.MIN_VALUE 后 -> " + changeCal.getGregorianChange().getTime() + "（纯公历）");
// => 设为 Long.MIN_VALUE 后 -> -9223372036854775808（纯公历）
changeCal.setGregorianChange(new Date(Long.MAX_VALUE));
System.out.println("设为 Long.MAX_VALUE 后 -> " + changeCal.getGregorianChange().getTime() + "（纯儒略历）");
// => 设为 Long.MAX_VALUE 后 -> 9223372036854775807（纯儒略历）
Date returned = changeCal.getGregorianChange();
returned.setTime(0L);
System.out.println("修改返回的 Date 后日历仍为 -> " + changeCal.getGregorianChange().getTime());
// => 修改返回的 Date 后日历仍为 -> 9223372036854775807
```
<!-- /doctest -->

默认改历日期的毫秒值是 `-12219292800000`；设为 `Long.MIN_VALUE` 或 `Long.MAX_VALUE` 后分别对应纯公历和纯儒略历；修改取回的 `Date` 再读，日历保存的改历日期不受影响。

## 版本兼容性

{{Compat java.util.GregorianCalendar#getGregorianChange}}

## 参见

- {{Jref java.util.GregorianCalendar#setGregorianChange}}：设置改历日期
- {{Jref java.util.GregorianCalendar#isLeapYear}}：闰年规则同样受改历日期影响
- {{Jref java.util.GregorianCalendar#from}}：返回纯公历日历的工厂方法
- [`GregorianCalendar`](../index.md)：这个类型的全部成员
