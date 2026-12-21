---
title: add()
compat: java.util.Calendar#add
---

# add()

```java
public abstract void add(int field, int amount)
```

## 描述

按当前日历的规则，给指定日历字段增加或减去一段时间的数量。`amount` 可以为负数，表示减去；方法会按字段间的约束联动调整更大或更小的字段，使结果仍是一个合法日期。例如从当前时间减去 5 天可以调用 `add(Calendar.DAY_OF_MONTH, -5)`。本方法是抽象方法，由具体日历子类（如 `GregorianCalendar`）实现。

## 参数

<dl class="api-list">
<dt><code>field</code></dt>
<dd>日历字段编号，例如 <code>Calendar.DAY_OF_MONTH</code>、<code>Calendar.MONTH</code>、<code>Calendar.YEAR</code>。</dd>
</dl>
<dl class="api-list">
<dt><code>amount</code></dt>
<dd>要加到该字段上的数量，单位随字段而定；负数表示减去。</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/Calendar/CalendarJob007Methods.java#add-basic -->
```java
Calendar addCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
addCal.clear();
addCal.set(2024, Calendar.JANUARY, 31);
addCal.add(Calendar.DAY_OF_MONTH, 1);
System.out.println("2024-01-31 加 1 天 -> " + addCal.get(Calendar.YEAR) + "-"
        + (addCal.get(Calendar.MONTH) + 1) + "-" + addCal.get(Calendar.DAY_OF_MONTH));
// => 2024-01-31 加 1 天 -> 2024-2-1
addCal.clear();
addCal.set(2024, Calendar.JANUARY, 31);
addCal.add(Calendar.MONTH, 1);
System.out.println("2024-01-31 加 1 个月 -> " + addCal.get(Calendar.YEAR) + "-"
        + (addCal.get(Calendar.MONTH) + 1) + "-" + addCal.get(Calendar.DAY_OF_MONTH));
// => 2024-01-31 加 1 个月 -> 2024-2-29
addCal.clear();
addCal.set(2024, Calendar.FEBRUARY, 29);
addCal.add(Calendar.YEAR, -1);
System.out.println("2024-02-29 减 1 年 -> " + addCal.get(Calendar.YEAR) + "-"
        + (addCal.get(Calendar.MONTH) + 1) + "-" + addCal.get(Calendar.DAY_OF_MONTH));
// => 2024-02-29 减 1 年 -> 2023-2-28
addCal.clear();
addCal.set(2024, Calendar.JUNE, 15);
addCal.add(Calendar.DAY_OF_MONTH, -5);
System.out.println("2024-06-15 减 5 天 -> " + addCal.get(Calendar.YEAR) + "-"
        + (addCal.get(Calendar.MONTH) + 1) + "-" + addCal.get(Calendar.DAY_OF_MONTH));
// => 2024-06-15 减 5 天 -> 2024-6-10
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#add}}

## 参见

- {{Jref java.util.Calendar#roll}}：只在当前字段内滚动，不改动更大字段
- {{Jref java.util.Calendar#set}}：直接设置字段值
- {{Jref java.util.Calendar#get}}：读取调整后的字段值
- {{Jref java.util.Calendar#getActualMaximum}}：字段在当前日期下的实际上限
- [`Calendar`](../index.md)：这个类型的全部成员
