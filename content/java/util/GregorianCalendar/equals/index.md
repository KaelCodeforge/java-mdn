---
title: equals()
compat: java.util.GregorianCalendar#equals
---

# equals()

```java
public boolean equals(Object object)
```

## 描述

`GregorianCalendar` 的 **`equals`** 把当前日历与指定对象比较。只有当指定对象也是 `GregorianCalendar`，并且在**相同的日历参数和改历日期**下表示**相同的时间值**（自纪元起的毫秒偏移量）时，才返回 `true`。

除了时刻相同，时区、宽松模式、一周第一天、一周最少天数等日历参数以及改历日期都会参与比较，任何一项不同都视为不相等。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要比较的对象。</dd>
</dl>

## 返回值

返回 `boolean`：如果 `object` 是与当前对象表示同一时刻、且日历参数与改历日期都相同的 `GregorianCalendar`，返回 `true`；否则返回 `false`。传入 `null`、传入非 `GregorianCalendar` 对象、日期不同、或改历日期不同，都会得到 `false`。

## 示例

<!-- doctest java/util/GregorianCalendar/GregorianCalendarJob039.java#equals-basic -->
```java
GregorianCalendar eqA = utc();
eqA.set(2024, Calendar.MARCH, 1, 12, 0, 0);
GregorianCalendar eqB = utc();
eqB.set(2024, Calendar.MARCH, 1, 12, 0, 0);
GregorianCalendar eqC = utc();
eqC.set(2024, Calendar.MARCH, 2, 12, 0, 0);
GregorianCalendar eqD = utc();
eqD.set(2024, Calendar.MARCH, 1, 12, 0, 0);
eqD.setGregorianChange(new Date(Long.MIN_VALUE));
System.out.println("同一时刻、同一参数 -> " + eqA.equals(eqB));
// => 同一时刻、同一参数 -> true
System.out.println("日期不同 -> " + eqA.equals(eqC));
// => 日期不同 -> false
System.out.println("改历日期不同 -> " + eqA.equals(eqD));
// => 改历日期不同 -> false
System.out.println("与非 GregorianCalendar 比较 -> " + eqA.equals("2024-03-01"));
// => 与非 GregorianCalendar 比较 -> false
```
<!-- /doctest -->

两个设置完全相同的日历相等；日期不同不相等；把其中一个的改历日期改成纯公历后，即使日期字段和时刻相同也不相等；与字符串等其它类型比较返回 `false`。

## 版本兼容性

{{Compat java.util.GregorianCalendar#equals}}

## 参见

- {{Jref java.util.GregorianCalendar#hashCode}}：内容相等时哈希值也相等
- {{Jref java.util.GregorianCalendar#getGregorianChange}}：参与比较的改历日期
- {{Jref java.util.GregorianCalendar#clone}}：复制出一份相等的副本
- [`GregorianCalendar`](../index.md)：这个类型的全部成员
