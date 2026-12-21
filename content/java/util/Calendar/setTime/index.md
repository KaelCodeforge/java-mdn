---
title: setTime()
compat: java.util.Calendar#setTime
---

# setTime()

```java
public final void setTime(java.util.Date date)
```

## 描述

`Calendar` 的 **`setTime(Date)`** 方法用给定的 `Date` 设置当前时间，等价于调用 {{Jref java.util.Calendar#setTimeInMillis}} 传入 `date.getTime()`，随后日历字段会按当前时区重新计算。

注意：用 `Date(Long.MAX_VALUE)` 或 `Date(Long.MIN_VALUE)` 调用 `setTime()`，`get()` 得到的字段值可能不正确。

## 参数

<dl class="api-list">
<dt><code>date</code></dt>
<dd>要设置的时间，<code>null</code> 会导致空指针异常（内部直接调用 <code>date.getTime()</code>）。</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/Calendar/CalendarJob009Setters.java#setTime-basic -->
```java
Calendar timeCal = utc();
Date date = new Date(1704067200000L);
timeCal.setTime(date);
System.out.println("setTime(2024-01-01T00:00:00Z) -> " + ymd(timeCal) + " "
        + timeCal.get(Calendar.HOUR_OF_DAY) + " 点");
// => setTime(2024-01-01T00:00:00Z) -> 2024-1-1 0 点
System.out.println("getTimeInMillis() == date.getTime() -> "
        + (timeCal.getTimeInMillis() == date.getTime()));
// => getTimeInMillis() == date.getTime() -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#setTime}}

## 参见

- {{Jref java.util.Calendar#getTime}} —— 读出对应的 `Date`
- {{Jref java.util.Calendar#setTimeInMillis}} —— 直接用毫秒数设置时间
- {{Jref java.util.Calendar#getTimeInMillis}} —— 读取当前时间戳
- [`Calendar`](../index.md) —— 这个类型的全部成员
