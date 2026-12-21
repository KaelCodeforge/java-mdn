---
title: after()
compat: java.util.Calendar#after
---

# after()

```java
public boolean after(Object when)
```

## 描述

判断本 `Calendar` 表示的时间是否晚于指定对象表示的时间。当且仅当 `when` 是 `Calendar` 实例时，等价于 `compareTo(when) > 0`；如果 `when` 不是 `Calendar`，方法返回 `false`。

## 参数

<dl class="api-list">
<dt><code>when</code></dt>
<dd>要比较的对象。</dd>
</dl>

## 返回值

本 `Calendar` 的时间晚于 `when` 表示的时间时返回 `true`，否则返回 `false`（包括同一时刻以及 `when` 不是 `Calendar` 的情况）。

## 示例

<!-- doctest java/util/Calendar/CalendarJob007Methods.java#after-basic -->
```java
Calendar afterA = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
afterA.clear();
afterA.set(2024, Calendar.JUNE, 15);
Calendar afterB = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
afterB.clear();
afterB.set(2023, Calendar.JUNE, 15);
Calendar afterSame = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
afterSame.clear();
afterSame.set(2024, Calendar.JUNE, 15);
System.out.println("2024 晚于 2023 -> " + afterA.after(afterB));
// => 2024 晚于 2023 -> true
System.out.println("2023 晚于 2024 -> " + afterB.after(afterA));
// => 2023 晚于 2024 -> false
System.out.println("同一时刻 after -> " + afterA.after(afterSame));
// => 同一时刻 after -> false
System.out.println("传入非 Calendar -> " + afterA.after("2024-06-15"));
// => 传入非 Calendar -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#after}}

## 参见

- {{Jref java.util.Calendar#before}}：判断是否早于另一个对象表示的时间
- {{Jref java.util.Calendar#compareTo}}：比较两个日历的时间值
- {{Jref java.util.Calendar#equals}}：同时比较时间与日历参数
- {{Jref java.util.Calendar#getTimeInMillis}}：读取毫秒时间值
- [`Calendar`](../index.md)：这个类型的全部成员
