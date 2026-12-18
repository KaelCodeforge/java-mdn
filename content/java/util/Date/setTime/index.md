---
title: setTime()
compat: java.util.Date#setTime
---

# setTime()

```java
public void setTime(long time)
```

## 描述

`Date` 的 **`setTime(long time)`** 方法把此 `Date` 对象设置为表示 `time` 毫秒之后的时间点，起点是 1970 年 1 月 1 日 00:00:00 GMT。它直接修改当前对象内部保存的时间戳。

`time` 为负数表示起点之前的时刻，也可以传任意 `long` 值；方法本身不做范围检查。

## 参数

<dl class="api-list">
<dt><code>time</code></dt>
<dd>自 1970 年 1 月 1 日 00:00:00 GMT 起的毫秒数，负数表示更早的时间。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**用毫秒时间戳设置时刻**

<!-- doctest java/util/Date/DateJob036Methods.java#setTime-basic -->
```java
Date mutable = new Date(0L);
System.out.println("new Date(0L).getTime() -> " + mutable.getTime());
// => new Date(0L).getTime() -> 0
mutable.setTime(1234567890123L);
System.out.println("setTime(1234567890123L).getTime() -> " + mutable.getTime());
// => setTime(1234567890123L).getTime() -> 1234567890123
System.out.println("返回 void，修改的是原对象 -> " + fields(mutable));
// => 返回 void，修改的是原对象 -> 109/2/13 23:31:30
mutable.setTime(-1000L);
System.out.println("setTime(-1000L) 后 -> " + java.time.Instant.ofEpochMilli(mutable.getTime()));
// => setTime(-1000L) 后 -> 1969-12-31T23:59:59Z
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Date#setTime}}

## 参见

- {{Jref java.util.Date#getTime}} —— 读回毫秒时间戳
- {{Jref java.util.Date#toInstant}} —— 转成 `Instant`
- [`Date`](../index.md) —— 这个类型的全部成员
