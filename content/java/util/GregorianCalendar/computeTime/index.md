---
title: computeTime()
compat: java.util.GregorianCalendar#computeTime
---

# computeTime()

```java
protected void computeTime()
```

## 描述

`GregorianCalendar` 的 **`computeTime`** 是受保护的钩子方法，把日历字段值转换成时间值（自纪元起的毫秒偏移量）。

它覆写 `Calendar.computeTime`，结合时区、改历日期和宽松模式把 `YEAR`、`MONTH`、`DAY_OF_MONTH` 等字段解释为毫秒时刻。普通代码通常通过 `getTimeInMillis` 或 `getTime` 间接触发它。

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 宽松模式下字段越界可以归一化；非宽松模式下任一日历字段无效 | `IllegalArgumentException` |

## 示例

**由字段计算时间值**

<!-- doctest java/util/GregorianCalendar/GregorianCalendarJob039.java#computeTime-basic -->
```java
ExposedCalendar timeCal = new ExposedCalendar();
timeCal.clear();
timeCal.set(1970, Calendar.JANUARY, 1, 0, 0, 0);
timeCal.computeTimeNow();
System.out.println("1970-01-01 00:00:00 UTC 的毫秒值 -> " + timeCal.getTimeInMillis());
// => 1970-01-01 00:00:00 UTC 的毫秒值 -> 0
```
<!-- /doctest -->

示例用子类暴露受保护的 `computeTime`。在 UTC 时区下把字段设为 1970 年 1 月 1 日 00:00:00，调用后算出的毫秒值正是 `0`。

**非宽松模式下的无效字段**

<!-- doctest java/util/GregorianCalendar/GregorianCalendarJob039.java#computeTime-invalid -->
```java
ExposedCalendar badTime = new ExposedCalendar();
badTime.setLenient(false);
badTime.clear();
badTime.set(2024, Calendar.FEBRUARY, 30);
try {
    badTime.computeTimeNow();
} catch (IllegalArgumentException e) {
    System.out.println("非宽松模式非法字段 -> " + e.getClass().getName() + ": " + e.getMessage());
// => 非宽松模式非法字段 -> java.lang.IllegalArgumentException: MONTH: 1 -> 2
}
```
<!-- /doctest -->

关闭宽松模式后设置 2024 年 2 月 30 日，这个日期在 2 月不存在，`computeTime` 抛出 `IllegalArgumentException`，消息指出了冲突的字段。

## 版本兼容性

{{Compat java.util.GregorianCalendar#computeTime}}

## 参见

- {{Jref java.util.GregorianCalendar#computeFields}}：反方向，把时间值换算成字段
- {{Jref java.util.Calendar#complete}}：按需自动调用 `computeTime` 与 `computeFields`
- {{Jref java.util.GregorianCalendar#getWeekYear}}：非宽松模式下同样会校验字段
- [`GregorianCalendar`](../index.md)：这个类型的全部成员
