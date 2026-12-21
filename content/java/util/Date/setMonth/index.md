---
title: setMonth()
compat: java.util.Date#setMonth
---

# setMonth()

```java
public void setMonth(int month)
```

## 描述

`Date` 的 **`setMonth(int month)`** 方法把此 `Date` 对象的月份设为指定值，`0` 表示一月，`11` 表示十二月。方法直接修改当前对象：年份、日、时、分、秒在本地时区解释下保持不变；如果原日期在目标月份里不存在（例如 10 月 31 日改成 6 月），新日期按字段溢出规则顺延到下一个月的 1 日。

月份字段从 0 开始计数，和 `Calendar.MONTH` 的约定一致。此方法已废弃，新代码应使用 `Calendar.set(Calendar.MONTH, month)` 或 `java.time` 的日期时间类型。

## 参数

<dl class="api-list">
<dt><code>month</code></dt>
<dd>月份值，取值 <code>0</code> 到 <code>11</code>：<code>0</code> 是一月，<code>11</code> 是十二月。传入范围外的值会按月份字段进位到相邻年份。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**设置月份并保持其他字段不变**

<!-- doctest java/util/Date/DateJob036Methods.java#setMonth-basic -->
```java
Date date = new Date(124, 2, 15, 10, 20, 30);
System.out.println("原值 2024-03-15 10:20:30 -> " + fields(date));
// => 原值 2024-03-15 10:20:30 -> 124/3/15 10:20:30
date.setMonth(5);
System.out.println("setMonth(5) 后 -> " + fields(date));
// => setMonth(5) 后 -> 124/6/15 10:20:30
date.setMonth(0);
System.out.println("setMonth(0) 后（0 表示一月） -> " + fields(date));
// => setMonth(0) 后（0 表示一月） -> 124/1/15 10:20:30
date.setMonth(11);
System.out.println("setMonth(11) 后（11 表示十二月） -> " + fields(date));
// => setMonth(11) 后（11 表示十二月） -> 124/12/15 10:20:30
```
<!-- /doctest -->

**目标月份没有该日期时顺延**

<!-- doctest java/util/Date/DateJob036Methods.java#setMonth-rollover -->
```java
Date october31 = new Date(124, 9, 31, 8, 0, 0);
System.out.println("原值 2024-10-31 08:00:00 -> " + fields(october31));
// => 原值 2024-10-31 08:00:00 -> 124/10/31 8:0:0
october31.setMonth(5);
System.out.println("setMonth(5) 后（六月只有 30 天） -> " + fields(october31));
// => setMonth(5) 后（六月只有 30 天） -> 124/7/1 8:0:0
Date overflow = new Date(124, 2, 15, 10, 20, 30);
overflow.setMonth(12);
System.out.println("setMonth(12) 进位后 -> " + fields(overflow));
// => setMonth(12) 进位后 -> 125/1/15 10:20:30
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Date#setMonth}}

## 参见

- {{Jref java.util.Date#setYear}} —— 修改年份
- {{Jref java.util.Date#getMonth}} —— 读出月份（同样从 0 开始）
- {{Jref java.util.Date#setDate}} —— 修改月内的日
- [`Date`](../index.md) —— 这个类型的全部成员
