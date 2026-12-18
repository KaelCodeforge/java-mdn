---
title: roll()
compat: java.util.Calendar#roll
---

# roll()

```java
public abstract void roll(int field, boolean increasing)
public void roll(int field, int amount)
```

## 描述

`Calendar` 的 **`roll`** 方法在指定日历字段上加或减若干单位，同时保持比它更大的字段不变：负的 `amount` 表示向下滚动。它有两个重载：`roll(int, boolean)` 是抽象方法，只滚动一个单位；`roll(int, int)` 的默认实现反复调用前者完成指定数量的滚动。

滚动在字段自身的取值范围内回绕，不向更大的字段进位或借位。例如对 `DAY_OF_MONTH` 从 31 日向上滚动一天会回到当月 1 日，月份不变；对月份滚动时，为了避免出现不存在的日期，更小的日期字段会随之调整，例如 2024 年 1 月 31 日滚动一个月得到 2024 年 2 月 29 日。

`Calendar` 中 `roll(int, int)` 的默认实现只是逐次调用 `roll(int, boolean)`，文档明确提醒它“不一定总是正确”：例如 1 月 31 日滚过 2 月时可能停在 28 日。`GregorianCalendar` 覆写了这个重载以避免这个问题，自定义子类也应提供正确的覆写。

## 参数

<dl class="api-list">
<dt><code>field</code></dt>
<dd>要滚动的日历字段常量，例如 <code>Calendar.DAY_OF_MONTH</code>、<code>Calendar.MONTH</code>。</dd>
<dt><code>increasing</code></dt>
<dd><code>roll(int, boolean)</code> 重载的参数：<code>true</code> 表示向上滚动一个单位，<code>false</code> 表示向下滚动一个单位。</dd>
<dt><code>amount</code></dt>
<dd><code>roll(int, int)</code> 重载的参数：要加到该字段上的有符号数量，负数表示向下滚动。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**普通滚动与范围回绕**

<!-- doctest java/util/Calendar/CalendarJob009Queries.java#roll-basic -->
```java
Calendar rollCal = utc();
rollCal.set(2024, Calendar.JANUARY, 15);
rollCal.roll(Calendar.DAY_OF_MONTH, 1);
System.out.println("2024-01-15 roll(DAY_OF_MONTH, 1) -> " + ymd(rollCal));
// => 2024-01-15 roll(DAY_OF_MONTH, 1) -> 2024-1-16
rollCal.set(2024, Calendar.JANUARY, 31);
rollCal.roll(Calendar.DAY_OF_MONTH, 1);
System.out.println("2024-01-31 roll(DAY_OF_MONTH, 1) 在月内回绕 -> " + ymd(rollCal));
// => 2024-01-31 roll(DAY_OF_MONTH, 1) 在月内回绕 -> 2024-1-1
rollCal.set(2024, Calendar.JANUARY, 31);
rollCal.roll(Calendar.MONTH, 1);
System.out.println("2024-01-31 roll(MONTH, 1) 年份不变、日期随月调整 -> " + ymd(rollCal));
// => 2024-01-31 roll(MONTH, 1) 年份不变、日期随月调整 -> 2024-2-29
```
<!-- /doctest -->

**布尔重载：向上与向下滚一个单位**

<!-- doctest java/util/Calendar/CalendarJob009Queries.java#roll-boolean -->
```java
Calendar up = utc();
up.set(2024, Calendar.JANUARY, 31);
up.roll(Calendar.DAY_OF_MONTH, true);
System.out.println("2024-01-31 roll(DAY_OF_MONTH, true) -> " + ymd(up));
// => 2024-01-31 roll(DAY_OF_MONTH, true) -> 2024-1-1
Calendar down = utc();
down.set(2024, Calendar.MARCH, 1);
down.roll(Calendar.DAY_OF_MONTH, false);
System.out.println("2024-03-01 roll(DAY_OF_MONTH, false) -> " + ymd(down));
// => 2024-03-01 roll(DAY_OF_MONTH, false) -> 2024-3-31
Calendar hour = utc();
hour.set(2024, Calendar.JANUARY, 1, 23, 0);
hour.roll(Calendar.HOUR_OF_DAY, true);
System.out.println("23 点 roll(HOUR_OF_DAY, true) -> " + hour.get(Calendar.HOUR_OF_DAY) + " 点");
// => 23 点 roll(HOUR_OF_DAY, true) -> 0 点
```
<!-- /doctest -->

**负数与超过一圈的数量**

<!-- doctest java/util/Calendar/CalendarJob009Queries.java#roll-amount-negative -->
```java
Calendar neg = utc();
neg.set(2024, Calendar.JANUARY, 31);
neg.roll(Calendar.DAY_OF_MONTH, -1);
System.out.println("2024-01-31 roll(DAY_OF_MONTH, -1) -> " + ymd(neg));
// => 2024-01-31 roll(DAY_OF_MONTH, -1) -> 2024-1-30
Calendar crossed = utc();
crossed.set(2024, Calendar.JANUARY, 15);
crossed.roll(Calendar.DAY_OF_MONTH, 20);
System.out.println("2024-01-15 roll(DAY_OF_MONTH, 20) 月份不变 -> " + ymd(crossed));
// => 2024-01-15 roll(DAY_OF_MONTH, 20) 月份不变 -> 2024-1-4
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#roll-int-boolean, java.util.Calendar#roll-int-int}}

## 参见

- {{Jref java.util.Calendar#add}} —— 会进位到更大的字段
- {{Jref java.util.Calendar#set-int-int}} —— 直接设置字段值
- {{Jref java.util.Calendar#get}} —— 读取滚动后的字段
- [`Calendar`](../index.md) —— 这个类型的全部成员
