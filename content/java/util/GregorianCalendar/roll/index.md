---
title: roll()
compat: java.util.GregorianCalendar#roll
---

# roll()

```java
public void roll(int field, boolean increasing)
public void roll(int field, int amount)
```

## 描述

`GregorianCalendar` 的 **`roll`** 在指定日历字段上加、减若干单位，**不改变更大的字段**：例如把月份向前滚一个月，年份保持不变，即使跨过了年尾。

两个重载的关系是 `roll(field, true)` 等价于 `roll(field, 1)`，`roll(field, false)` 等价于 `roll(field, -1)`。

- **`roll(int field, boolean increasing)`**：在 `field` 上向上（`true`）或向下（`false`）滚动一个单位，同时保持更大的字段不变。例如，原为 1999 年 12 月 31 日的日历调用 `roll(Calendar.MONTH, true)` 会变成 1999 年 1 月 31 日：`YEAR` 字段比 `MONTH` 大，所以不变。
- **`roll(int field, int amount)`**：给 `field` 加一个有符号的数量，负数表示减法，数量为 0 时什么也不做。调用前会先执行 `complete()` 把所有日历字段归一化；在非宽松（non-lenient）模式下，如果存在越界的日历字段，会抛出 `IllegalArgumentException`。
  - 例一：原为 1999 年 8 月 31 日的日历调用 `roll(Calendar.MONTH, 8)` 得到 1999 年 4 月 30 日。4 月没有 31 日，`DAY_OF_MONTH` 取最接近的合法值 30；`YEAR` 仍为 1999，因为它是比 `MONTH` 更大的字段。
  - 例二：原为 1999 年 6 月 6 日（星期日）的日历调用 `roll(Calendar.WEEK_OF_MONTH, -1)` 得到 1999 年 6 月 1 日（星期二），而 `add(Calendar.WEEK_OF_MONTH, -1)` 会得到 1999 年 5 月 30 日（星期日）。差别在于 `roll` 额外要求滚动 `WEEK_OF_MONTH` 时 `MONTH` 不能变：结果日期必须落在 6 月 1 日到 6 月 5 日之间；再按"保持 `DAY_OF_WEEK` 不变"的规则，星期日在其中的最接近对应值是星期二。

## 参数

<dl class="api-list">
<dt><code>field</code></dt>
<dd>要滚动的日历字段，使用 <code>Calendar.MONTH</code>、<code>Calendar.DAY_OF_MONTH</code> 这类常量。</dd>
<dt><code>increasing</code></dt>
<dd><code>true</code> 表示向上滚动一个单位，<code>false</code> 表示向下滚动一个单位，相当于 <code>amount</code> 取 <code>+1</code> 或 <code>-1</code>。</dd>
<dt><code>amount</code></dt>
<dd>要加到 <code>field</code> 上的有符号数量；负数表示减，0 表示什么也不做。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `field` 是 `ZONE_OFFSET`、`DST_OFFSET` 或未知字段 | `IllegalArgumentException` |
| 非宽松模式下存在越界的日历字段（先 `complete()` 归一化字段时发现） | `IllegalArgumentException` |

## 示例

**向上、向下滚动一个单位**

<!-- doctest java/util/GregorianCalendar/GregorianCalendarJob040.java#roll-boolean -->
```java
GregorianCalendar rollUp = utc();
rollUp.set(1999, Calendar.DECEMBER, 31);
rollUp.roll(Calendar.MONTH, true);
System.out.println("1999-12-31 roll(MONTH, true) -> " + ymd(rollUp));
// => 1999-12-31 roll(MONTH, true) -> 1999-1-31
GregorianCalendar rollDown = utc();
rollDown.set(1999, Calendar.JANUARY, 31);
rollDown.roll(Calendar.MONTH, false);
System.out.println("1999-01-31 roll(MONTH, false) -> " + ymd(rollDown));
// => 1999-01-31 roll(MONTH, false) -> 1999-12-31
```
<!-- /doctest -->

**滚动多个单位，以及 `amount` 为 0**

<!-- doctest java/util/GregorianCalendar/GregorianCalendarJob040.java#roll-amount -->
```java
GregorianCalendar aug = utc();
aug.set(1999, Calendar.AUGUST, 31);
aug.roll(Calendar.MONTH, 8);
System.out.println("1999-08-31 roll(MONTH, 8) -> " + ymd(aug) + "（年份不变，日取四月的最大值 30）");
// => 1999-08-31 roll(MONTH, 8) -> 1999-4-30（年份不变，日取四月的最大值 30）
GregorianCalendar jun = utc();
jun.set(1999, Calendar.JUNE, 6);
jun.roll(Calendar.WEEK_OF_MONTH, -1);
System.out.println("1999-06-06 roll(WEEK_OF_MONTH, -1) -> " + ymd(jun));
// => 1999-06-06 roll(WEEK_OF_MONTH, -1) -> 1999-6-1
GregorianCalendar same = utc();
same.set(1999, Calendar.AUGUST, 31);
same.roll(Calendar.MONTH, 0);
System.out.println("roll(MONTH, 0) 保持不变 -> " + ymd(same));
// => roll(MONTH, 0) 保持不变 -> 1999-8-31
```
<!-- /doctest -->

**异常情况**

<!-- doctest java/util/GregorianCalendar/GregorianCalendarJob040.java#roll-exceptions -->
```java
GregorianCalendar bad = utc();
bad.set(2024, Calendar.MARCH, 15);
bad.roll(Calendar.ZONE_OFFSET, 0);
System.out.println("roll(ZONE_OFFSET, 0) 提前返回，不抛异常 -> " + ymd(bad));
// => roll(ZONE_OFFSET, 0) 提前返回，不抛异常 -> 2024-3-15
try {
    bad.roll(Calendar.ZONE_OFFSET, 1);
} catch (IllegalArgumentException e) {
    System.out.println("roll(ZONE_OFFSET, 1) 抛: " + e.getClass().getSimpleName());
// => roll(ZONE_OFFSET, 1) 抛: IllegalArgumentException
}
GregorianCalendar strict = utc();
strict.setLenient(false);
strict.set(2024, Calendar.MARCH, 15);
strict.set(Calendar.DAY_OF_MONTH, 40);
try {
    strict.roll(Calendar.MONTH, 1);
} catch (IllegalArgumentException e) {
    System.out.println("非宽松模式下字段越界时 roll 抛: " + e.getClass().getSimpleName());
// => 非宽松模式下字段越界时 roll 抛: IllegalArgumentException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.GregorianCalendar#roll-int-boolean, java.util.GregorianCalendar#roll-int-int}}

## 参见

- {{Jref java.util.GregorianCalendar#add}} —— 加／减时间并允许更大的字段随之变化
- {{Jref java.util.GregorianCalendar#setGregorianChange}} —— 设置儒略历到格里高利历的切换日期
- [`GregorianCalendar`](../index.md) —— 这个类型的全部成员
