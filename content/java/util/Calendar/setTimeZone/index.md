---
title: setTimeZone()
compat: java.util.Calendar#setTimeZone
---

# setTimeZone()

```java
public void setTimeZone(java.util.TimeZone zone)
```

## 描述

`Calendar` 的 **`setTimeZone(TimeZone)`** 方法设置日历使用的时区。设置的瞬间保持不变，但日历字段会按新时区重新计算：例如同一纪元毫秒值在 UTC 下小时是 0，切到 `GMT+08:00` 后小时变为 8。

修改时区后，已缓存的字段被标记为失效，下次读取字段时会用新的时区从当前时间重新计算。

## 参数

<dl class="api-list">
<dt><code>zone</code></dt>
<dd>要使用的时区对象。</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/Calendar/CalendarJob009Setters.java#setTimeZone-basic -->
```java
Calendar zoneCal = utc();
zoneCal.setTimeInMillis(0L);
System.out.println("UTC 下 1970-01-01T00:00:00Z 的小时 -> " + zoneCal.get(Calendar.HOUR_OF_DAY));
// => UTC 下 1970-01-01T00:00:00Z 的小时 -> 0
zoneCal.setTimeZone(TimeZone.getTimeZone("GMT+08:00"));
System.out.println("setTimeZone(GMT+08:00) 后 zone ID -> " + zoneCal.getTimeZone().getID());
// => setTimeZone(GMT+08:00) 后 zone ID -> GMT+08:00
System.out.println("同一时刻的小时 -> " + zoneCal.get(Calendar.HOUR_OF_DAY));
// => 同一时刻的小时 -> 8
System.out.println("getTimeInMillis() 不变 -> " + zoneCal.getTimeInMillis());
// => getTimeInMillis() 不变 -> 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#setTimeZone}}

## 参见

- {{Jref java.util.Calendar#getTimeZone}} —— 读取当前时区
- {{Jref java.util.Calendar#setTimeInMillis}} —— 设置时间点
- {{Jref java.util.Calendar#get}} —— 按当前时区读取字段
- [`Calendar`](../index.md) —— 这个类型的全部成员
