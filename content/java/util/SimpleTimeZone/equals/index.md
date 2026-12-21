---
title: equals()
compat: java.util.SimpleTimeZone#equals
---

# equals()

```java
public boolean equals(Object object)
```

## 描述

`SimpleTimeZone` 的 **`equals`** 比较两个时区对象是否相等：时区 ID 相同，且原始偏移与夏令时规则也相同。

判断分两步：先要求参数是 `SimpleTimeZone` 实例，再要求 `getID()` 相同并且 `hasSameRules` 为 `true`。与同一个对象比较（`this == object`）直接返回 `true`；传入其他 `TimeZone` 子类（例如 `ZoneInfo`）或 `null` 返回 `false`。只差 ID 但规则相同的两个对象，`equals` 为 `false`，而 {{Jref java.util.SimpleTimeZone#hasSameRules}} 为 `true`。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要与此对象比较的对象，通常应是一个 <code>SimpleTimeZone</code>。</dd>
</dl>

## 返回值

若 `object` 就是当前对象，或它是 `SimpleTimeZone` 且与本对象的 ID、原始偏移和夏令时规则完全相同，返回 `true`；否则返回 `false`。

## 示例

<!-- doctest java/util/SimpleTimeZone/SimpleTimeZoneJob053.java#equals-compare -->
```java
SimpleTimeZone base = new SimpleTimeZone(HOUR, "Test/Equals",
    Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR,
    Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
SimpleTimeZone same = new SimpleTimeZone(HOUR, "Test/Equals",
    Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR,
    Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
SimpleTimeZone otherId = new SimpleTimeZone(HOUR, "Test/Other",
    Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR,
    Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
SimpleTimeZone otherRules = new SimpleTimeZone(HOUR, "Test/Equals",
    Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR,
    Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, 1800000);
System.out.println("ID 与规则都相同 = " + base.equals(same));
// => ID 与规则都相同 = true
System.out.println("ID 不同 = " + base.equals(otherId) + ", hasSameRules = " + base.hasSameRules(otherId));
// => ID 不同 = false, hasSameRules = true
System.out.println("DST 时长不同 = " + base.equals(otherRules));
// => DST 时长不同 = false
System.out.println("非 SimpleTimeZone = " + base.equals(new OtherZone()));
// => 非 SimpleTimeZone = false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SimpleTimeZone#equals}}

## 参见

- {{Jref java.util.SimpleTimeZone#hasSameRules}} —— 不比较 ID，只比较偏移与规则
- {{Jref java.util.SimpleTimeZone#hashCode}} —— 与 `equals` 一致的哈希值
- [`SimpleTimeZone`](../index.md) —— 这个类型的全部成员
