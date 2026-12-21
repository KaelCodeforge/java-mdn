---
title: add()
compat: java.util.GregorianCalendar#add
---

# add()

```java
public void add(int field, int amount)
```

## 描述

`GregorianCalendar` 的 **`add`** 按照日历规则，把指定的（可正可负的）时间量加到某个日历字段上。

它遵循两条加法规则：

- **加法规则 1**：调用后 `field` 的值减去调用前的值等于 `amount`，不计该字段发生的进位溢出。字段值超出范围时会进位：下一个更大的字段加一或减一，本字段的值被调整回自己的范围内。
- **加法规则 2**：如果更小的字段本应保持不变，但由于 `field` 变化后它可能的最小值或最大值改变而无法保持原值，则把它调整到尽可能接近期望值。更小的字段表示更小的时间单位，例如 `HOUR` 比 `DAY_OF_MONTH` 更小。不期望保持不变的更小字段不会调整，哪些字段期望保持不变由日历系统决定。

`add` 与 `roll` 的区别在于：`add` 会进位到更大的字段（例如给月份加 1 可能让年份加 1），而 `roll` 只在字段自身范围内滚动。`amount` 为 0 时不做任何调整。

## 参数

<dl class="api-list">
<dt><code>field</code></dt>
<dd>要调整的日历字段，例如 <code>Calendar.DAY_OF_MONTH</code>、<code>Calendar.MONTH</code> 或 <code>Calendar.YEAR</code>。</dd>
<dt><code>amount</code></dt>
<dd>要加到该字段上的时间量，正数向后加，负数向前减。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `field` 为 `ZONE_OFFSET`、`DST_OFFSET` 或未知字段 | `IllegalArgumentException` |
| 非宽松模式下存在越界的日历字段 | `IllegalArgumentException` |

## 示例

**加减天、月和年**

<!-- doctest java/util/GregorianCalendar/GregorianCalendarJob039.java#add-basic -->
```java
GregorianCalendar addCal = utc();
addCal.set(2024, Calendar.JANUARY, 31);
addCal.add(Calendar.DAY_OF_MONTH, 1);
System.out.println("2024-01-31 加 1 天 -> " + ymd(addCal));
// => 2024-01-31 加 1 天 -> 2024-2-1
addCal.clear();
addCal.set(2024, Calendar.JANUARY, 31);
addCal.add(Calendar.MONTH, 1);
System.out.println("2024-01-31 加 1 个月 -> " + ymd(addCal));
// => 2024-01-31 加 1 个月 -> 2024-2-29
addCal.clear();
addCal.set(2024, Calendar.FEBRUARY, 29);
addCal.add(Calendar.YEAR, -1);
System.out.println("2024-02-29 减 1 年 -> " + ymd(addCal));
// => 2024-02-29 减 1 年 -> 2023-2-28
```
<!-- /doctest -->

1 月 31 日加 1 个月会落到 2 月 29 日：2024 年是闰年，原来 31 日超出 2 月范围，按规则 2 调整到当月最后一天；2 月 29 日减 1 年同理调整到 2023 年的 2 月 28 日。

**传入不允许的字段**

<!-- doctest java/util/GregorianCalendar/GregorianCalendarJob039.java#add-exception -->
```java
try {
    utc().add(Calendar.ZONE_OFFSET, 1);
} catch (IllegalArgumentException e) {
    System.out.println("add(ZONE_OFFSET, 1) 抛 -> " + e.getClass().getName());
// => add(ZONE_OFFSET, 1) 抛 -> java.lang.IllegalArgumentException
}
try {
    utc().add(Calendar.DST_OFFSET, 1);
} catch (IllegalArgumentException e) {
    System.out.println("add(DST_OFFSET, 1) 抛 -> " + e.getClass().getName());
// => add(DST_OFFSET, 1) 抛 -> java.lang.IllegalArgumentException
}
```
<!-- /doctest -->

`ZONE_OFFSET` 和 `DST_OFFSET` 不允许用 `add` 调整，传入即抛 `IllegalArgumentException`。

## 版本兼容性

{{Compat java.util.GregorianCalendar#add}}

## 参见

- {{Jref java.util.GregorianCalendar#roll-int-int}}：只在字段范围内滚动，不进位
- {{Jref java.util.GregorianCalendar#getActualMaximum}}：判断调整后是否会超出字段范围
- {{Jref java.util.Calendar#get}}：读取字段当前值
- [`GregorianCalendar`](../index.md)：这个类型的全部成员
