---
title: setYear()
compat: java.util.Date#setYear
---

# setYear()

```java
public void setYear(int year)
```

## 描述

`Date` 的 **`setYear(int year)`** 方法把此 `Date` 对象的年份设为 `year + 1900`，月、日、时、分、秒在本地时区解释下保持不变。方法直接修改当前对象。

如果原日期是 2 月 29 日，而目标年份不是闰年，新日期会被当成 3 月 1 日。此方法已废弃，新代码应使用 `Calendar.set(Calendar.YEAR, year + 1900)` 或 `java.time` 的日期时间类型。

## 参数

<dl class="api-list">
<dt><code>year</code></dt>
<dd>年份值，实际年份等于该值加 <code>1900</code>（例如 <code>95</code> 表示 1995 年）。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**设置年份并保持其他字段不变**

<!-- doctest java/util/Date/DateJob036Methods.java#setYear-basic -->
```java
Date y = new Date(124, 2, 15, 10, 20, 30);
System.out.println("原值 2024-03-15 10:20:30 -> " + fields(y));
// => 原值 2024-03-15 10:20:30 -> 124/3/15 10:20:30
y.setYear(95);
System.out.println("setYear(95) 后（95 + 1900 = 1995） -> " + fields(y));
// => setYear(95) 后（95 + 1900 = 1995） -> 95/3/15 10:20:30
y.setYear(100);
System.out.println("setYear(100) 后 -> " + fields(y));
// => setYear(100) 后 -> 100/3/15 10:20:30
System.out.println("月日时分秒保持不变 -> " + (y.getMonth() == 2 && y.getDate() == 15
        && y.getHours() == 10 && y.getMinutes() == 20 && y.getSeconds() == 30));
// => 月日时分秒保持不变 -> true
```
<!-- /doctest -->

**2 月 29 日改到非闰年**

<!-- doctest java/util/Date/DateJob036Methods.java#setYear-leap -->
```java
Date leapDay = new Date(124, 1, 29, 0, 0, 0);
System.out.println("2024-02-29 是闰日 -> " + fields(leapDay));
// => 2024-02-29 是闰日 -> 124/2/29 0:0:0
leapDay.setYear(99);
System.out.println("setYear(99) 改到非闰年 1999 后 -> " + fields(leapDay));
// => setYear(99) 改到非闰年 1999 后 -> 99/3/1 0:0:0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Date#setYear}}

## 参见

- {{Jref java.util.Date#setMonth}} —— 修改月份
- {{Jref java.util.Date#getYear}} —— 读出年份（减去 1900）
- {{Jref java.util.Date#setDate}} —— 修改月内的日
- [`Date`](../index.md) —— 这个类型的全部成员
