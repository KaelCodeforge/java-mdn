---
title: equals()
compat: java.util.Calendar#equals
---

# equals()

```java
public boolean equals(Object object)
```

## 描述

将本 `Calendar` 与指定对象比较。当且仅当参数是一个 `Calendar`、与本对象属于同一日历系统、表示相同的时间值（距纪元的毫秒偏移），并且日历参数（`isLenient`、`getFirstDayOfWeek`、`getMinimalDaysInFirstWeek` 与 `getTimeZone` 的返回值）全部相同时，结果才为 `true`；任一参数不同都返回 `false`。只比较时间值时请使用 `compareTo`。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要与之比较的对象。</dd>
</dl>

## 返回值

本对象与 `object` 相等时返回 `true`，否则返回 `false`；`object` 为 `null` 或不是 `Calendar` 时返回 `false`。

## 示例

<!-- doctest java/util/Calendar/CalendarJob007Methods.java#equals-basic -->
```java
Calendar equalsA = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
equalsA.clear();
equalsA.set(2024, Calendar.JUNE, 15);
Calendar equalsB = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
equalsB.clear();
equalsB.set(2024, Calendar.JUNE, 15);
Calendar equalsEarlier = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
equalsEarlier.clear();
equalsEarlier.set(2023, Calendar.JUNE, 15);
Calendar equalsOtherZone = new GregorianCalendar(TimeZone.getTimeZone("GMT+08:00"), Locale.US);
equalsOtherZone.clear();
equalsOtherZone.set(2024, Calendar.JUNE, 15, 8, 0, 0);
Calendar equalsNonLenient = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
equalsNonLenient.clear();
equalsNonLenient.set(2024, Calendar.JUNE, 15);
equalsNonLenient.setLenient(false);
System.out.println("相同系统、时刻与时区 -> " + equalsA.equals(equalsB));
// => 相同系统、时刻与时区 -> true
System.out.println("时刻不同 -> " + equalsA.equals(equalsEarlier));
// => 时刻不同 -> false
System.out.println("同一时刻但时区不同 -> " + equalsA.equals(equalsOtherZone)
        + "，compareTo = " + equalsA.compareTo(equalsOtherZone));
// => 同一时刻但时区不同 -> false，compareTo = 0
System.out.println("lenient 设置不同 -> " + equalsA.equals(equalsNonLenient));
// => lenient 设置不同 -> false
System.out.println("传入非 Calendar -> " + equalsA.equals("2024-06-15"));
// => 传入非 Calendar -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#equals}}

## 参见

- {{Jref java.util.Calendar#compareTo}}：只比较时间值
- {{Jref java.util.Calendar#hashCode}}：与 `equals` 配套的哈希值
- {{Jref java.util.Calendar#isLenient}}：参与比较的宽松模式参数
- {{Jref java.util.Calendar#getTimeZone}}：参与比较的时区参数
- [`Calendar`](../index.md)：这个类型的全部成员
