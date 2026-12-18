---
title: setGregorianChange()
compat: java.util.GregorianCalendar#setGregorianChange
---

# setGregorianChange()

```java
public void setGregorianChange(java.util.Date date)
```

## 描述

`GregorianCalendar` 的 **`setGregorianChange`** 设置儒略历（Julian）切换到格里高利历（Gregorian）的**切换日期**（cutover date）。

默认切换日是 1582 年 10 月 15 日（格里高利历）；早于这个日期的日期按儒略历计算，这个日期及之后按格里高利历计算。

通过参数可以构造两种纯粹的历法：

- 想要纯儒略历，把切换日设为 `new Date(Long.MAX_VALUE)`；
- 想要纯格里高利历，把切换日设为 `new Date(Long.MIN_VALUE)`。

修改切换日会改变之后所有日期字段的计算基准：同一个毫秒时刻，在有切换日的日历里可能被解释成儒略历日期，在纯格里高利历里则按外推的格里高利规则解释。

## 参数

<dl class="api-list">
<dt><code>date</code></dt>
<dd>新的格里高利历切换日期，不能为 <code>null</code>。传同一个切换日再次设置不会产生变化。</dd>
</dl>

## 返回值

没有返回值。

## 示例

默认切换日是 1582-10-15；设为 `Date(Long.MIN_VALUE)` 得到纯格里高利历，设为 `Date(Long.MAX_VALUE)` 得到纯儒略历。以 1500-03-01 为例，两种历法下同一字段值的实际时刻相差 10 天：

<!-- doctest java/util/GregorianCalendar/GregorianCalendarJob040.java#setGregorianChange-basic -->
```java
GregorianCalendar cutover = utc();
SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
fmt.setTimeZone(TimeZone.getTimeZone("UTC"));
((GregorianCalendar) fmt.getCalendar()).setGregorianChange(new Date(Long.MIN_VALUE));
System.out.println("默认切换日 -> " + fmt.format(cutover.getGregorianChange()));
// => 默认切换日 -> 1582-10-15
GregorianCalendar pureGregorian = utc();
pureGregorian.setGregorianChange(new Date(Long.MIN_VALUE));
pureGregorian.set(1500, Calendar.MARCH, 1);
GregorianCalendar pureJulian = utc();
pureJulian.setGregorianChange(new Date(Long.MAX_VALUE));
pureJulian.set(1500, Calendar.MARCH, 1);
System.out.println("同一天 1500-03-01 纯格里高利历 -> " + fmt.format(new Date(pureGregorian.getTimeInMillis())));
// => 同一天 1500-03-01 纯格里高利历 -> 1500-03-01
System.out.println("同一天 1500-03-01 纯儒略历 -> " + fmt.format(new Date(pureJulian.getTimeInMillis())));
// => 同一天 1500-03-01 纯儒略历 -> 1500-03-11
System.out.println("两种历法的毫秒差（天）-> " + (pureJulian.getTimeInMillis() - pureGregorian.getTimeInMillis()) / DAY);
// => 两种历法的毫秒差（天）-> 10
System.out.println("切换日已设为 Date(Long.MIN_VALUE) -> " + (pureGregorian.getGregorianChange().getTime() == Long.MIN_VALUE));
// => 切换日已设为 Date(Long.MIN_VALUE) -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.GregorianCalendar#setGregorianChange}}

## 参见

- {{Jref java.util.GregorianCalendar#getGregorianChange}} —— 读取当前切换日期
- {{Jref java.util.GregorianCalendar#toZonedDateTime}} —— 转换到不使用切换日的外推历法
- [`GregorianCalendar`](../index.md) —— 这个类型的全部成员
