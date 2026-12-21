---
title: isTimeSet
compat: java.util.Calendar#isTimeSet
---

# isTimeSet

```java
protected boolean isTimeSet
```

## 描述

`isTimeSet` 是 `Calendar` 的受保护字段，用来标记 `time` 字段里保存的毫秒时间值是否有效。

## 字段值

类型 `boolean`。为 `true` 表示 `time` 中保存着当前有效的时间值；为 `false` 表示时间尚未从日历字段计算出来，或者因为日历字段被修改而失效。

`clear()` 会把 `isTimeSet` 置为 `false`；通过 `set` 修改任何日历字段也会让它失效。调用 `setTimeInMillis`、`setTime`，或者触发时间计算的读取方法（如 `getTimeInMillis`），会把 `isTimeSet` 重新置为 `true`。子类在实现自己的 `computeFields`、时间计算逻辑时可以直接读写这个字段。

## 示例

<!-- doctest java/util/Calendar/CalendarJob009Queries.java#isTimeSet-protected -->
```java
FieldProbe probe = new FieldProbe();
probe.clear();
System.out.println("clear() 后 isTimeSet -> " + probe.isTimeSetField());
// => clear() 后 isTimeSet -> false
probe.set(2024, Calendar.JANUARY, 1);
System.out.println("只 set 字段后 isTimeSet -> " + probe.isTimeSetField());
// => 只 set 字段后 isTimeSet -> false
probe.getTimeInMillis();
System.out.println("getTimeInMillis() 计算过时间后 isTimeSet -> " + probe.isTimeSetField());
// => getTimeInMillis() 计算过时间后 isTimeSet -> true
probe.setTimeInMillis(0L);
System.out.println("setTimeInMillis(0) 后 isTimeSet -> " + probe.isTimeSetField());
// => setTimeInMillis(0) 后 isTimeSet -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#isTimeSet}}

## 参见

- {{Jref java.util.Calendar#time}} —— 这个标志位描述的时间值
- {{Jref java.util.Calendar#getTimeInMillis}} —— 读取时间时会补齐时间值
- {{Jref java.util.Calendar#setTimeInMillis}} —— 设置时间后该标志位变为 `true`
- [`Calendar`](../index.md) —— 这个类型的全部成员
