---
title: setHours()
compat: java.util.Date#setHours
---

# setHours()

```java
public void setHours(int hours)
```

## 描述

`Date` 的 **`setHours(int)`** 把本 `Date` 对象的小时设为指定值。对象会被修改为这一天中指定小时之内的时间点，年、月、日、分、秒保持原样，按**本地时区**解释。

该方法已废弃，官方建议改用 `Calendar.set(Calendar.HOUR_OF_DAY, hours)`。

## 参数

<dl class="api-list">
<dt><code>hours</code></dt>
<dd>要设置的小时值，取值 0 到 23（24 小时制）。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**修改小时且其余字段不变**

<!-- doctest java/util/Date/DateJob035.java#setHours-basic -->
```java
TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
Date timed = new Date(124, 2, 15, 10, 20, 30);
timed.setHours(23);
System.out.println("setHours(23) 后 -> " + fields(timed));
// => setHours(23) 后 -> 124/3/15 23:20:30
System.out.println("日期与分秒不变 -> " + (timed.getYear() == 124 && timed.getMonth() == 2
        && timed.getDate() == 15 && timed.getMinutes() == 20 && timed.getSeconds() == 30));
// => 日期与分秒不变 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Date#setHours}}

## 参见

- {{Jref java.util.Date#getHours}}：读取小时
- {{Jref java.util.Date#setMinutes}}：设置分钟
- {{Jref java.util.Date#setDate}}：设置该月的第几天
- [`Date`](../index.md)：这个类型的全部成员
