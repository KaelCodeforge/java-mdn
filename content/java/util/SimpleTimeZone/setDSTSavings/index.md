---
title: setDSTSavings()
compat: java.util.SimpleTimeZone#setDSTSavings
---

# setDSTSavings()

```java
public void setDSTSavings(int daylightSavings)
```

## 描述

`SimpleTimeZone` 的 **`setDSTSavings`** 设置夏令时期间时钟提前的毫秒数。

通常夏令时提前一小时，即 `3600000` 毫秒；少数时区使用 30 分钟（`1800000`）等其他值。传入值必须为正数。若时区当前不使用夏令时，设置的值会保留，但 {{Jref java.util.SimpleTimeZone#getDSTSavings}} 仍返回 `0`，直到起止规则都设置完整。

## 参数

<dl class="api-list">
<dt><code>daylightSavings</code></dt>
<dd>夏令时规则生效时，时钟相对标准时间提前的毫秒数，必须为正数，通常为一小时（<code>3600000</code>）。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `daylightSavings` 小于等于 0 | `IllegalArgumentException` |

## 示例

<!-- doctest java/util/SimpleTimeZone/SimpleTimeZoneJob053.java#setDSTSavings-change -->
```java
SimpleTimeZone setDst = new SimpleTimeZone(0, "Test/SetDST",
    Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR,
    Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
setDst.setDSTSavings(1800000);
System.out.println("getDSTSavings = " + setDst.getDSTSavings());
// => getDSTSavings = 1800000
System.out.println("六月偏移 = " + setDst.getOffset(utc(2023, Calendar.JUNE, 15, 12).getTime()));
// => 六月偏移 = 1800000
try {
    setDst.setDSTSavings(0);
} catch (IllegalArgumentException e) {
    System.out.println("0: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 0: IllegalArgumentException: Illegal daylight saving value: 0
}
try {
    setDst.setDSTSavings(-1000);
} catch (IllegalArgumentException e) {
    System.out.println("-1000: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => -1000: IllegalArgumentException: Illegal daylight saving value: -1000
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SimpleTimeZone#setDSTSavings}}

## 参见

- {{Jref java.util.SimpleTimeZone#getDSTSavings}} —— 读取当前夏令时偏移量
- {{Jref java.util.SimpleTimeZone#getOffset}} —— 夏令时偏移量会影响计算结果
- [`SimpleTimeZone`](../index.md) —— 这个类型的全部成员
