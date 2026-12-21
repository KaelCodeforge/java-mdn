---
title: isLeapYear()
compat: java.util.GregorianCalendar#isLeapYear
---

# isLeapYear()

```java
public boolean isLeapYear(int year)
```

## 描述

`GregorianCalendar` 的 **`isLeapYear`** 判断给定年份是不是闰年。

判断规则取决于年份相对改历日期的位置：改历之后按公历规则（能被 4 整除，且不能被 100 整除，除非能被 400 整除）；改历之前按儒略历规则（每 4 年一个闰年）。要表示公元前年份，需要传入 `1 - 年份`，例如公元前 4 年传入 `-3`。

## 参数

<dl class="api-list">
<dt><code>year</code></dt>
<dd>要判断的年份。公元前年份按 <code>1 - 年份</code> 传入。</dd>
</dl>

## 返回值

返回 `boolean`：给定年份是闰年时返回 `true`，否则返回 `false`。公历规则下 2000 年是闰年、1900 年不是闰年；1500 年在默认改历日期之前，按儒略历规则是闰年。

## 示例

<!-- doctest java/util/GregorianCalendar/GregorianCalendarJob039.java#isLeapYear-basic -->
```java
GregorianCalendar leapCal = utc();
System.out.println("2000 -> " + leapCal.isLeapYear(2000));
// => 2000 -> true
System.out.println("1900 -> " + leapCal.isLeapYear(1900));
// => 1900 -> false
System.out.println("2024 -> " + leapCal.isLeapYear(2024));
// => 2024 -> true
System.out.println("2023 -> " + leapCal.isLeapYear(2023));
// => 2023 -> false
System.out.println("1500（改历前按儒略历）-> " + leapCal.isLeapYear(1500));
// => 1500（改历前按儒略历）-> true
```
<!-- /doctest -->

2000 能被 400 整除所以是闰年，1900 能被 100 整除但不能被 400 整除所以不是；2024 年是闰年，2023 年不是；1500 年在改历日期之前，按儒略历“每 4 年一闰”的规则返回 `true`。

## 版本兼容性

{{Compat java.util.GregorianCalendar#isLeapYear}}

## 参见

- {{Jref java.util.GregorianCalendar#getGregorianChange}}：查看当前的改历日期
- {{Jref java.util.GregorianCalendar#setGregorianChange}}：修改决定闰年规则的改历日期
- {{Jref java.util.GregorianCalendar#getActualMaximum}}：闰年对 2 月天数上限的影响
- [`GregorianCalendar`](../index.md)：这个类型的全部成员
