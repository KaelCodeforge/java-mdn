---
title: set()
compat: java.util.Calendar#set
generated: true
---

# set()

`Calendar` 的 `set` 是实例方法，接收 2 个参数，共 4 个重载。

```java
public void set(int field, int value)
public void set(int year, int month, int date)
public void set(int year, int month, int date, int hourOfDay, int minute)
public void set(int year, int month, int date, int hourOfDay, int minute, int second)
```

> 规范原文：Sets the field parameter to the given value. field is an index to the Calendar#fields, such as DAY_OF_MONTH. Field value validation is not performed in this method. Any out of range values are either normalized in lenient mode or detected as an invalid value in non-lenient mode when building a Calendar

> 其余重载：Sets the values for the calendar fields YEAR, MONTH, and DAY_OF_MONTH. Previous values of other calendar fields are retained. If this is not desired, call #clear() first

> 其余重载：Sets the values for the calendar fields YEAR, MONTH, DAY_OF_MONTH, HOUR_OF_DAY, and MINUTE. Previous values of other fields are retained. If this is not desired, call #clear() first

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>field</code></dt>
<dd>an index to the Calendar fields</dd>
<dt><code>value</code></dt>
<dd>the field value</dd>
<dt><code>year</code></dt>
<dd>the value used to set the YEAR calendar field</dd>
<dt><code>month</code></dt>
<dd>the value used to set the MONTH calendar field. Month value is 0-based. e.g., 0 for Januar…</dd>
<dt><code>date</code></dt>
<dd>the value used to set the DAY_OF_MONTH calendar field</dd>
<dt><code>hourOfDay</code></dt>
<dd>the value used to set the HOUR_OF_DAY calendar field</dd>
<dt><code>minute</code></dt>
<dd>the value used to set the MINUTE calendar field</dd>
<dt><code>second</code></dt>
<dd>the value used to set the SECOND calendar field</dd>
</dl>

## 返回值

this Calendar.Builder

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if field is invalid | `IllegalArgumentException` |
| if the instant value has already been set, or if fields have been set… | `IllegalStateException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Calendar#set-int-int, java.util.Calendar#set-int-int-int, java.util.Calendar#set-int-int-int-int-int, java.util.Calendar#set-int-int-int-int-int-int}}

## 参见

- {{Jref java.util.Calendar#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Calendar#after}} —— 同类的方法，放在一起看更清楚
- [`Calendar`](../index.md) —— 这个类型的全部成员