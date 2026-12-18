---
title: before()
compat: java.util.Calendar#before
---

# before()

```java
public boolean before(Object when)
```

## 描述

判断本 `Calendar` 表示的时间是否早于指定对象表示的时间。当且仅当 `when` 是 `Calendar` 实例时，等价于 `compareTo(when) < 0`；如果 `when` 不是 `Calendar`，方法返回 `false`。

## 参数

<dl class="api-list">
<dt><code>when</code></dt>
<dd>要比较的对象。</dd>
</dl>

## 返回值

本 `Calendar` 的时间早于 `when` 表示的时间时返回 `true`，否则返回 `false`（包括同一时刻以及 `when` 不是 `Calendar` 的情况）。

## 示例

<!-- doctest java/util/Calendar/CalendarJob007Methods.java#before-basic -->
```java
Calendar beforeA = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
beforeA.clear();
beforeA.set(2024, Calendar.JUNE, 15);
Calendar beforeB = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
beforeB.clear();
beforeB.set(2023, Calendar.JUNE, 15);
Calendar beforeSame = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
beforeSame.clear();
beforeSame.set(2024, Calendar.JUNE, 15);
System.out.println("2023 早于 2024 -> " + beforeB.before(beforeA));
// => 2023 早于 2024 -> true
System.out.println("2024 早于 2023 -> " + beforeA.before(beforeB));
// => 2024 早于 2023 -> false
System.out.println("同一时刻 before -> " + beforeA.before(beforeSame));
// => 同一时刻 before -> false
System.out.println("传入非 Calendar -> " + beforeA.before("2024-06-15"));
// => 传入非 Calendar -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#before}}

## 参见

- {{Jref java.util.Calendar#after}}：判断是否晚于另一个对象表示的时间
- {{Jref java.util.Calendar#compareTo}}：比较两个日历的时间值
- {{Jref java.util.Calendar#equals}}：同时比较时间与日历参数
- {{Jref java.util.Calendar#getTimeInMillis}}：读取毫秒时间值
- [`Calendar`](../index.md)：这个类型的全部成员
