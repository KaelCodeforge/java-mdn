---
title: setSeconds()
compat: java.util.Date#setSeconds
---

# setSeconds()

```java
public void setSeconds(int seconds)
```

## 描述

`Date` 的 **`setSeconds(int seconds)`** 方法把此 `Date` 对象的秒字段设为指定值，年、月、日、时、分在本地时区解释下保持不变。方法直接修改当前对象。

秒的合法取值通常为 `0` 到 `59`。此方法已废弃，新代码应使用 `Calendar.set(Calendar.SECOND, seconds)` 或 `java.time` 的日期时间类型。

## 参数

<dl class="api-list">
<dt><code>seconds</code></dt>
<dd>秒值，取值 <code>0</code> 到 <code>59</code>。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**设置秒并保持其他字段不变**

<!-- doctest java/util/Date/DateJob036Methods.java#setSeconds-basic -->
```java
Date timed = new Date(124, 2, 15, 10, 20, 30);
timed.setSeconds(45);
System.out.println("setSeconds(45) 后 -> " + fields(timed));
// => setSeconds(45) 后 -> 124/3/15 10:20:45
System.out.println("其余字段保持不变 -> " + (timed.getYear() == 124 && timed.getMonth() == 2
        && timed.getDate() == 15 && timed.getHours() == 10 && timed.getMinutes() == 20));
// => 其余字段保持不变 -> true
timed.setSeconds(0);
System.out.println("setSeconds(0) 后 -> " + fields(timed));
// => setSeconds(0) 后 -> 124/3/15 10:20:0
timed.setSeconds(59);
System.out.println("setSeconds(59) 后 -> " + fields(timed));
// => setSeconds(59) 后 -> 124/3/15 10:20:59
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Date#setSeconds}}

## 参见

- {{Jref java.util.Date#setMinutes}} —— 修改分钟
- {{Jref java.util.Date#getSeconds}} —— 读出秒字段
- {{Jref java.util.Date#setTime}} —— 直接用时间戳设置整个时刻
- [`Date`](../index.md) —— 这个类型的全部成员
