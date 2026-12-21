---
title: time
compat: java.util.Calendar#time
---

# time

```java
protected long time
```

## 描述

`time` 是 `Calendar` 的受保护字段，保存当前设置的时间，单位是自 1970 年 1 月 1 日 0 点 0 分 0 秒 GMT 起的毫秒数。

## 字段值

类型 `long`。当 `isTimeSet` 为 `true` 时，它表示有效的时间戳；通过 `set` 修改日历字段后 `isTimeSet` 变为 `false`，但 `time` 中的旧值不会立即清掉，要等下一次时间计算（例如调用 `getTimeInMillis()`）才会按当前字段重新写入。`setTimeInMillis`、`setTime` 会直接更新它，`getTimeInMillis` 会读取它。

## 示例

<!-- doctest java/util/Calendar/CalendarJob009Queries.java#time-protected -->
```java
FieldProbe probe2 = new FieldProbe();
probe2.setTimeInMillis(1704067200000L);
System.out.println("setTimeInMillis(1704067200000L) 后 time -> " + probe2.timeField());
// => setTimeInMillis(1704067200000L) 后 time -> 1704067200000
probe2.set(Calendar.YEAR, 2025);
System.out.println("再 set(YEAR, 2025) 后 time 不变 -> " + probe2.timeField());
// => 再 set(YEAR, 2025) 后 time 不变 -> 1704067200000
System.out.println("此时 isTimeSet -> " + probe2.isTimeSetField());
// => 此时 isTimeSet -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#time}}

## 参见

- {{Jref java.util.Calendar#isTimeSet}} —— 标记该时间值是否有效
- {{Jref java.util.Calendar#getTimeInMillis}} —— 读取时间并在需要时重新计算
- {{Jref java.util.Calendar#setTimeInMillis}} —— 设置时间并同步该字段
- [`Calendar`](../index.md) —— 这个类型的全部成员
