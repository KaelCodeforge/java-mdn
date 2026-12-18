---
title: hasSameRules()
compat: java.util.SimpleTimeZone#hasSameRules
---

# hasSameRules()

```java
public boolean hasSameRules(java.util.TimeZone other)
```

## 描述

`SimpleTimeZone` 的 **`hasSameRules`** 判断另一个时区是否与本时区具有相同的原始偏移和夏令时规则，比较时不看时区 ID。

判断逻辑：如果是同一个对象（`this == other`）直接返回 `true`；如果 `other` 不是 `SimpleTimeZone` 实例返回 `false`；否则比较原始偏移、是否使用夏令时，以及在使用夏令时的情况下比较夏令时偏移量、起止规则各项参数和起始年份。与 {{Jref java.util.SimpleTimeZone#equals}} 的区别在于，`hasSameRules` 不比较时区 ID。

## 参数

<dl class="api-list">
<dt><code>other</code></dt>
<dd>要比较的 <code>TimeZone</code> 对象。</dd>
</dl>

## 返回值

若 `other` 是 `SimpleTimeZone` 且与本时区的规则和偏移相同，返回 `true`；否则返回 `false`。两个都不使用夏令时的时区，只要原始偏移相同就返回 `true`，即使 ID 不同。

## 示例

<!-- doctest java/util/SimpleTimeZone/SimpleTimeZoneJob053.java#hasSameRules-compare -->
```java
SimpleTimeZone first = new SimpleTimeZone(HOUR, "Test/A",
    Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR,
    Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
SimpleTimeZone second = new SimpleTimeZone(HOUR, "Test/B",
    Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR,
    Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
SimpleTimeZone diffOffset = new SimpleTimeZone(2 * HOUR, "Test/A",
    Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR,
    Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
SimpleTimeZone diffRule = new SimpleTimeZone(HOUR, "Test/A",
    Calendar.APRIL, 1, -Calendar.SUNDAY, 2 * HOUR,
    Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
System.out.println("自身 = " + first.hasSameRules(first));
// => 自身 = true
System.out.println("ID 不同规则相同 = " + first.hasSameRules(second));
// => ID 不同规则相同 = true
System.out.println("rawOffset 不同 = " + first.hasSameRules(diffOffset));
// => rawOffset 不同 = false
System.out.println("起始月不同 = " + first.hasSameRules(diffRule));
// => 起始月不同 = false
System.out.println("非 SimpleTimeZone = " + first.hasSameRules(new OtherZone()));
// => 非 SimpleTimeZone = false
SimpleTimeZone plainA = new SimpleTimeZone(0, "Plain/A");
SimpleTimeZone plainB = new SimpleTimeZone(0, "Plain/B");
System.out.println("都不使用夏令时 = " + plainA.hasSameRules(plainB));
// => 都不使用夏令时 = true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SimpleTimeZone#hasSameRules}}

## 参见

- {{Jref java.util.SimpleTimeZone#equals}} —— 同时比较 ID 与规则
- {{Jref java.util.SimpleTimeZone#getRawOffset}} —— 原始偏移
- [`SimpleTimeZone`](../index.md) —— 这个类型的全部成员
