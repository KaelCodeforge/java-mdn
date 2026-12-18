---
title: inDaylightTime()
compat: java.util.TimeZone#inDaylightTime
---

# inDaylightTime()

```java
public abstract boolean inDaylightTime(java.util.Date date)
```

## 描述

`TimeZone` 的 **`inDaylightTime`** 判断给定的时刻在当前时区是否处于夏令时中。

它是抽象方法，由子类按自己的规则实现。对 `America/Los_Angeles` 来说，夏季的某个时刻返回 `true`，冬季返回 `false`；不实行夏令时的时区（如 `Asia/Shanghai`、`UTC`）任何时刻都返回 `false`。

## 参数

<dl class="api-list">
<dt><code>date</code></dt>
<dd>要判断的日期时刻，用 <code>Date</code> 表示。</dd>
</dl>

## 返回值

返回 `boolean`：`date` 对应的时刻在该时区处于夏令时返回 `true`，否则返回 `false`。

## 示例

<!-- doctest java/util/TimeZone/TimeZoneJob055.java#inDaylightTime-basic -->
```java
TimeZone laDst = TimeZone.getTimeZone("America/Los_Angeles");
System.out.println("2020-01-01T00:00:00Z 在夏令时: " + laDst.inDaylightTime(new Date(jan)));
// => 2020-01-01T00:00:00Z 在夏令时: false
System.out.println("2020-07-01T00:00:00Z 在夏令时: " + laDst.inDaylightTime(new Date(jul)));
// => 2020-07-01T00:00:00Z 在夏令时: true
System.out.println("Asia/Shanghai 2020-07-01T00:00:00Z 在夏令时: "
        + TimeZone.getTimeZone("Asia/Shanghai").inDaylightTime(new Date(jul)));
// => Asia/Shanghai 2020-07-01T00:00:00Z 在夏令时: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TimeZone#inDaylightTime}}

## 参见

- {{Jref java.util.TimeZone#useDaylightTime}} —— 该时区是否使用夏令时（规则层面）
- {{Jref java.util.TimeZone#observesDaylightTime}} —— 当前或未来是否处于/将进入夏令时
- {{Jref java.util.TimeZone#getOffset-long}} —— 该方法内部用它判断是否加夏令时增量
- [`TimeZone`](../index.md) —— 这个类型的全部成员
