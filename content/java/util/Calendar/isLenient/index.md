---
title: isLenient()
compat: java.util.Calendar#isLenient
---

# isLenient()

```java
public boolean isLenient()
```

## 描述

查询本 `Calendar` 对日期和时间的解释是否采用宽松模式。宽松模式下，超出字段范围的值会被归一化，例如把 2024 年 2 月 31 日解释为 3 月 2 日；非宽松模式下，字段值非法时在计算过程中抛出 `IllegalArgumentException`。默认情况下新建的日历是宽松的，可以用 {{Jref java.util.Calendar#setLenient}} 切换模式。

## 返回值

返回 `boolean`：本 `Calendar` 的工作模式为宽松时返回 `true`，非宽松时返回 `false`。默认值为 `true`。

## 示例

<!-- doctest java/util/Calendar/CalendarJob008Methods.java#isLenient-basic -->
```java
Calendar lenientCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
System.out.println("默认 isLenient = " + lenientCal.isLenient());
// => 默认 isLenient = true
lenientCal.setLenient(false);
System.out.println("setLenient(false) 后 = " + lenientCal.isLenient());
// => setLenient(false) 后 = false
lenientCal.clear();
lenientCal.set(2024, Calendar.FEBRUARY, 31);
try {
    lenientCal.get(Calendar.DAY_OF_MONTH);
} catch (IllegalArgumentException e) {
    System.out.println("非宽松模式 2024-02-31 -> " + e.getClass().getSimpleName());
// => 非宽松模式 2024-02-31 -> IllegalArgumentException
}
lenientCal.setLenient(true);
lenientCal.clear();
lenientCal.set(2024, Calendar.FEBRUARY, 31);
System.out.println("宽松模式 2024-02-31 -> " + lenientCal.get(Calendar.YEAR) + "-"
        + (lenientCal.get(Calendar.MONTH) + 1) + "-" + lenientCal.get(Calendar.DAY_OF_MONTH));
// => 宽松模式 2024-02-31 -> 2024-3-2
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#isLenient}}

## 参见

- {{Jref java.util.Calendar#setLenient}}：切换宽松/非宽松模式
- {{Jref java.util.Calendar#get}}：读取字段时触发模式相关的计算
- {{Jref java.util.Calendar#complete}}：补全并规范化字段的方法
- [`Calendar`](../index.md)：这个类型的全部成员
