---
title: setDate()
compat: java.util.Date#setDate
---

# setDate()

```java
public void setDate(int date)
```

## 描述

`Date` 的 **`setDate(int)`** 把本 `Date` 对象的"该月第几天"设为指定值。对象会被修改为指定日期之内的时间点，年、月、时、分、秒保持原样，按**本地时区**解释。如果原日期是 4 月 30 日而把日期设为 31，因为 4 月只有 30 天，它会被当作 5 月 1 日。

该方法已废弃，官方建议改用 `Calendar.set(Calendar.DAY_OF_MONTH, date)`。

## 参数

<dl class="api-list">
<dt><code>date</code></dt>
<dd>该月的第几天，取值 1 到 31；超出范围时按日历规则归一化（例如 4 月 31 日变成 5 月 1 日）。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**修改日期及月末进位**

<!-- doctest java/util/Date/DateJob035.java#setDate-basic -->
```java
TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
Date d = new Date(124, 3, 30, 10, 20, 30);
System.out.println("原值 2024-04-30 10:20:30 -> " + fields(d));
// => 原值 2024-04-30 10:20:30 -> 124/4/30 10:20:30
d.setDate(31);
System.out.println("setDate(31) 后（4 月只有 30 天） -> " + fields(d));
// => setDate(31) 后（4 月只有 30 天） -> 124/5/1 10:20:30
System.out.println("时分秒保持不变 -> " + (d.getHours() == 10 && d.getMinutes() == 20 && d.getSeconds() == 30));
// => 时分秒保持不变 -> true
d.setDate(1);
System.out.println("再 setDate(1) -> " + fields(d));
// => 再 setDate(1) -> 124/5/1 10:20:30
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Date#setDate}}

## 参见

- {{Jref java.util.Date#getDate}}：读取该月的第几天
- {{Jref java.util.Date#setHours}}：设置小时
- {{Jref java.util.Date#setMinutes}}：设置分钟
- [`Date`](../index.md)：这个类型的全部成员
