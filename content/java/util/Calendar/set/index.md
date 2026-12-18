---
title: set()
compat: java.util.Calendar#set
---

# set()

```java
public void set(int field, int value)
public final void set(int year, int month, int date)
public final void set(int year, int month, int date, int hourOfDay, int minute)
public final void set(int year, int month, int date, int hourOfDay, int minute, int second)
```

## 描述

`Calendar` 的 **`set`** 方法把日期时间写入日历字段，共有四个重载：按单个字段赋值，或者一次设置年月日（以及时分秒）。所有重载都只负责写值，不会在这一步解释或归一化：越界值在宽松模式下等到读取时才归一，在非宽松模式下等到读取时才发现并抛异常。

`set(int field, int value)` 把指定字段设为 `value`，值不受宽松模式影响，原样保存，`field` 必须是有效的日历字段常量。其余三个重载分别设置 `YEAR`、`MONTH`、`DAY_OF_MONTH`，以及可选的 `HOUR_OF_DAY`、`MINUTE`、`SECOND`；其他字段此前的值会保留，如果不希望保留，应先调用 `clear()`。`month` 从 0 开始，0 表示一月。

## 参数

<dl class="api-list">
<dt><code>field</code></dt>
<dd>要设置的日历字段常量，例如 <code>Calendar.YEAR</code>。</dd>
<dt><code>value</code></dt>
<dd>要写入该字段的值，不做范围解释。</dd>
<dt><code>year</code></dt>
<dd>写入 <code>YEAR</code> 字段的年份。</dd>
<dt><code>month</code></dt>
<dd>写入 <code>MONTH</code> 字段的月份，从 0 开始，例如 0 表示一月。</dd>
<dt><code>date</code></dt>
<dd>写入 <code>DAY_OF_MONTH</code> 字段的日期（几号）。</dd>
<dt><code>hourOfDay</code></dt>
<dd>写入 <code>HOUR_OF_DAY</code> 字段的小时（24 小时制）。</dd>
<dt><code>minute</code></dt>
<dd>写入 <code>MINUTE</code> 字段的分钟。</dd>
<dt><code>second</code></dt>
<dd>写入 <code>SECOND</code> 字段的秒。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `set(int field, int value)` 中 `field < 0` 或 `field >= FIELD_COUNT` | `ArrayIndexOutOfBoundsException` |

## 示例

**按单个字段设置**

<!-- doctest java/util/Calendar/CalendarJob009Setters.java#set-field -->
```java
Calendar fieldCal = utc();
fieldCal.clear();
fieldCal.set(Calendar.YEAR, 2024);
fieldCal.set(Calendar.MONTH, Calendar.MARCH);
fieldCal.set(Calendar.DAY_OF_MONTH, 15);
System.out.println("逐字段 set 后 -> " + ymd(fieldCal));
// => 逐字段 set 后 -> 2024-3-15
System.out.println("isSet(DAY_OF_MONTH) -> " + fieldCal.isSet(Calendar.DAY_OF_MONTH));
// => isSet(DAY_OF_MONTH) -> true
fieldCal.set(Calendar.DAY_OF_MONTH, 32);
System.out.println("set(DAY_OF_MONTH, 32) 原样保存，读取时归一 -> " + ymd(fieldCal));
// => set(DAY_OF_MONTH, 32) 原样保存，读取时归一 -> 2024-4-1
```
<!-- /doctest -->

**字段越界**

<!-- doctest java/util/Calendar/CalendarJob009Setters.java#set-field-invalid -->
```java
try {
    fieldCal.set(-1, 1);
} catch (ArrayIndexOutOfBoundsException ex) {
    System.out.println("set(-1, 1) -> " + ex.getClass().getName());
// => set(-1, 1) -> java.lang.ArrayIndexOutOfBoundsException
}
```
<!-- /doctest -->

**设置年月日**

<!-- doctest java/util/Calendar/CalendarJob009Setters.java#set-ymd -->
```java
Calendar ymdCal = utc();
ymdCal.clear();
ymdCal.set(2024, Calendar.MARCH, 15);
System.out.println("set(2024, MARCH, 15) 后 isSet(HOUR_OF_DAY) -> " + ymdCal.isSet(Calendar.HOUR_OF_DAY));
// => set(2024, MARCH, 15) 后 isSet(HOUR_OF_DAY) -> false
System.out.println("set(2024, MARCH, 15) -> " + ymd(ymdCal));
// => set(2024, MARCH, 15) -> 2024-3-15
ymdCal.set(Calendar.DAY_OF_MONTH, 20);
ymdCal.set(Calendar.YEAR, 2025);
System.out.println("再改 DAY_OF_MONTH 与 YEAR，MONTH 保留 -> " + ymd(ymdCal));
// => 再改 DAY_OF_MONTH 与 YEAR，MONTH 保留 -> 2025-3-20
```
<!-- /doctest -->

**设置到时分**

<!-- doctest java/util/Calendar/CalendarJob009Setters.java#set-ymdhm -->
```java
Calendar hmCal = utc();
hmCal.clear();
hmCal.set(2024, Calendar.FEBRUARY, 29, 13, 45);
System.out.println("set(2024, FEBRUARY, 29, 13, 45) -> " + ymd(hmCal) + " "
        + hmCal.get(Calendar.HOUR_OF_DAY) + ":" + hmCal.get(Calendar.MINUTE));
// => set(2024, FEBRUARY, 29, 13, 45) -> 2024-2-29 13:45
System.out.println("SECOND 未设置，默认为 " + hmCal.get(Calendar.SECOND));
// => SECOND 未设置，默认为 0
```
<!-- /doctest -->

**设置到秒**

<!-- doctest java/util/Calendar/CalendarJob009Setters.java#set-ymdhms -->
```java
Calendar fullCal = utc();
fullCal.clear();
fullCal.set(2024, Calendar.FEBRUARY, 29, 13, 45, 30);
System.out.println("set(2024, FEBRUARY, 29, 13, 45, 30) -> " + ymd(fullCal) + " "
        + fullCal.get(Calendar.HOUR_OF_DAY) + ":" + fullCal.get(Calendar.MINUTE) + ":"
        + fullCal.get(Calendar.SECOND));
// => set(2024, FEBRUARY, 29, 13, 45, 30) -> 2024-2-29 13:45:30
System.out.println("MILLISECOND 未设置，为 " + fullCal.get(Calendar.MILLISECOND));
// => MILLISECOND 未设置，为 0
```
<!-- /doctest -->

**未涉及的字段保留原值**

<!-- doctest java/util/Calendar/CalendarJob009Setters.java#set-retain-fields -->
```java
Calendar chain = utc();
chain.clear();
chain.set(Calendar.YEAR, 2024);
chain.set(Calendar.MONTH, Calendar.JUNE);
chain.set(Calendar.DAY_OF_MONTH, 10);
chain.set(Calendar.HOUR_OF_DAY, 9);
chain.set(2024, Calendar.MARCH, 15);
System.out.println("set(year, month, date) 只覆盖三个字段 -> " + ymd(chain));
// => set(year, month, date) 只覆盖三个字段 -> 2024-3-15
System.out.println("原先设的 HOUR_OF_DAY 保留 -> " + chain.get(Calendar.HOUR_OF_DAY));
// => 原先设的 HOUR_OF_DAY 保留 -> 9
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#set-int-int, java.util.Calendar#set-int-int-int, java.util.Calendar#set-int-int-int-int-int, java.util.Calendar#set-int-int-int-int-int-int}}

## 参见

- {{Jref java.util.Calendar#get}} —— 读取设置后的字段
- {{Jref java.util.Calendar#clear}} —— 清空全部字段
- {{Jref java.util.Calendar#add}} —— 在现有字段上加时间量
- [`Calendar`](../index.md) —— 这个类型的全部成员
