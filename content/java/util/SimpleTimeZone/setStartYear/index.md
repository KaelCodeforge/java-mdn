---
title: setStartYear()
compat: java.util.SimpleTimeZone#setStartYear
---

# setStartYear()

```java
public void setStartYear(int year)
```

## 描述

`SimpleTimeZone` 的 **`setStartYear`** 设置夏令时规则开始生效的年份。早于该年份的时刻不再套用夏令时规则，直接使用原始偏移。

由于 `SimpleTimeZone` 只保存单一的一套偏移与规则，无法表达历史上的变更；`setStartYear` 是它唯一能表达时间界限的手段。例如设置为 2023 后，2022 年夏天的时刻 `getOffset` 返回原始偏移，而 2023 年夏天才按夏令时规则调整。

## 参数

<dl class="api-list">
<dt><code>year</code></dt>
<dd>夏令时规则开始生效的年份。</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/SimpleTimeZone/SimpleTimeZoneJob053.java#setStartYear-effect -->
```java
SimpleTimeZone yearZone = new SimpleTimeZone(0, "Test/StartYear",
    Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR,
    Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
System.out.println("默认: 2022 六月=" + yearZone.getOffset(utc(2022, Calendar.JUNE, 15, 12).getTime())
    + ", 2023 六月=" + yearZone.getOffset(utc(2023, Calendar.JUNE, 15, 12).getTime()));
// => 默认: 2022 六月=3600000, 2023 六月=3600000
yearZone.setStartYear(2023);
System.out.println("设置 2023: 2022 六月=" + yearZone.getOffset(utc(2022, Calendar.JUNE, 15, 12).getTime())
    + ", 2023 六月=" + yearZone.getOffset(utc(2023, Calendar.JUNE, 15, 12).getTime()));
// => 设置 2023: 2022 六月=0, 2023 六月=3600000
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SimpleTimeZone#setStartYear}}

## 参见

- {{Jref java.util.SimpleTimeZone#getOffset}} —— 起始年之前的年份返回原始偏移
- {{Jref java.util.SimpleTimeZone#useDaylightTime}} —— 这个时区是否配置了夏令时规则
- {{Jref java.util.SimpleTimeZone#hasSameRules}} —— 起始年也参与规则比较
- [`SimpleTimeZone`](../index.md) —— 这个类型的全部成员
