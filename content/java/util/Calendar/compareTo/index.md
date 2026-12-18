---
title: compareTo()
compat: java.util.Calendar#compareTo
---

# compareTo()

```java
public int compareTo(java.util.Calendar anotherCalendar)
```

## 描述

比较两个 `Calendar` 对象表示的时间值（距纪元的毫秒偏移）。该方法只比较时间先后，不比较时区、宽松模式或一周起始日等日历参数；若需要连同这些参数一起比较，请使用 `equals`。

## 参数

<dl class="api-list">
<dt><code>anotherCalendar</code></dt>
<dd>要比较的 <code>Calendar</code> 对象。</dd>
</dl>

## 返回值

参数表示的时间等于本对象时返回 `0`；本对象时间早于参数时返回小于 `0` 的值；本对象时间晚于参数时返回大于 `0` 的值。

## 异常

| 情况 | 异常类型 |
|---|---|
| `anotherCalendar` 为 `null` | `NullPointerException` |
| 无法取得参数 `Calendar` 的时间值（例如包含非法的日历字段值） | `IllegalArgumentException` |

## 示例

<!-- doctest java/util/Calendar/CalendarJob007Methods.java#compareTo-basic -->
```java
Calendar cmpA = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
cmpA.clear();
cmpA.set(2024, Calendar.JUNE, 15);
Calendar cmpB = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
cmpB.clear();
cmpB.set(2023, Calendar.JUNE, 15);
Calendar cmpSame = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
cmpSame.clear();
cmpSame.set(2024, Calendar.JUNE, 15);
System.out.println("cmpA.compareTo(cmpSame) = " + cmpA.compareTo(cmpSame));
// => cmpA.compareTo(cmpSame) = 0
System.out.println("cmpA.compareTo(cmpB) = " + cmpA.compareTo(cmpB));
// => cmpA.compareTo(cmpB) = 1
System.out.println("cmpB.compareTo(cmpA) = " + cmpB.compareTo(cmpA));
// => cmpB.compareTo(cmpA) = -1
try {
    cmpA.compareTo(null);
} catch (NullPointerException e) {
    System.out.println("compareTo(null) 抛出 " + e.getClass().getSimpleName());
// => compareTo(null) 抛出 NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#compareTo}}

## 参见

- {{Jref java.util.Calendar#equals}}：同时比较时间值与日历参数
- {{Jref java.util.Calendar#before}}：判断是否早于另一个对象
- {{Jref java.util.Calendar#after}}：判断是否晚于另一个对象
- {{Jref java.lang.Comparable#compareTo}}：所实现的比较接口方法
- [`Calendar`](../index.md)：这个类型的全部成员
