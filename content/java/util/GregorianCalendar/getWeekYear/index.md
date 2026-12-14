---
title: getWeekYear()
compat: java.util.GregorianCalendar#getWeekYear
generated: true
---

# getWeekYear()

`GregorianCalendar` 的 `getWeekYear` 是实例方法，不接收参数，返回 `int`。

```java
public int getWeekYear()
```

> 规范原文：Returns the &lt;a href="#week_year"&gt;week year&lt;/a&gt; represented by this GregorianCalendar. The dates in the weeks between 1 and the maximum week number of the week year have the same week year value that may be one year before or after the YEAR (calendar year) value. This method calls Calendar#complete() before calculating the week year

## 返回值

the week year represented by this GregorianCalendar. If the ERA value is #BC, the year is represented by 0 or a negative number: BC 1 is 0, BC 2 is -1, BC 3 is -2, and so on

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if any of the calendar fields is invalid in non-lenient mode | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.GregorianCalendar#getWeekYear}}

## 参见

- {{Jref java.util.GregorianCalendar#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.GregorianCalendar#clone}} —— 同类的方法，放在一起看更清楚
- [`GregorianCalendar`](../index.md) —— 这个类型的全部成员