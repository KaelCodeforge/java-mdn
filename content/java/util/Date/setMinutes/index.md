---
title: setMinutes()
compat: java.util.Date#setMinutes
---

# setMinutes()

```java
public void setMinutes(int minutes)
```

## 描述

`Date` 的 **`setMinutes(int)`** 把本 `Date` 对象的分钟设为指定值。对象会被修改为这一小时内指定分钟之内的时间点，年、月、日、时、秒保持原样，按**本地时区**解释。

该方法已废弃，官方建议改用 `Calendar.set(Calendar.MINUTE, minutes)`。

## 参数

<dl class="api-list">
<dt><code>minutes</code></dt>
<dd>要设置的分钟值，取值 0 到 59。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**修改分钟且其余字段不变**

<!-- doctest java/util/Date/DateJob035.java#setMinutes-basic -->
```java
TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
Date minutesDate = new Date(124, 2, 15, 10, 20, 30);
minutesDate.setMinutes(59);
System.out.println("setMinutes(59) 后 -> " + fields(minutesDate));
// => setMinutes(59) 后 -> 124/3/15 10:59:30
System.out.println("时分秒外的字段不变 -> " + (minutesDate.getYear() == 124 && minutesDate.getMonth() == 2
        && minutesDate.getDate() == 15 && minutesDate.getHours() == 10 && minutesDate.getSeconds() == 30));
// => 时分秒外的字段不变 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Date#setMinutes}}

## 参见

- {{Jref java.util.Date#getMinutes}}：读取分钟
- {{Jref java.util.Date#setHours}}：设置小时
- {{Jref java.util.Date#setDate}}：设置该月的第几天
- [`Date`](../index.md)：这个类型的全部成员
