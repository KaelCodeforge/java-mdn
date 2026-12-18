---
title: compareTo()
compat: java.util.Date#compareTo
---

# compareTo()

```java
public int compareTo(java.util.Date anotherDate)
```

## 描述

`Date` 的 **`compareTo(Date)`** 比较两个日期的先后顺序，实现 `Comparable<Date>` 的自然排序。比较依据是两边的毫秒时间点，与 `equals` 保持一致。只需要判断返回值的正负号，返回值的大小不代表具体差多少毫秒。`anotherDate` 为 `null` 时抛 `NullPointerException`。

## 参数

<dl class="api-list">
<dt><code>anotherDate</code></dt>
<dd>用来比较的 <code>Date</code>，不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `int`：

- 参数日期与本日期相等时返回 `0`；
- 本日期早于参数日期时返回小于 `0` 的值；
- 本日期晚于参数日期时返回大于 `0` 的值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `anotherDate` 为 `null` | `NullPointerException` |

## 示例

**相等、更早、更晚**

<!-- doctest java/util/Date/DateJob035.java#compareTo-basic -->
```java
Date base = new Date(1000L);
Date same = new Date(1000L);
Date later = new Date(2000L);
System.out.println("相等 -> " + base.compareTo(same));
// => 相等 -> 0
System.out.println("更早 -> " + Integer.signum(base.compareTo(later)));
// => 更早 -> -1
System.out.println("更晚 -> " + Integer.signum(later.compareTo(base)));
// => 更晚 -> 1
try {
    base.compareTo(null);
} catch (NullPointerException ex) {
    System.out.println("compareTo(null) -> " + ex.getClass().getName());
// => compareTo(null) -> java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Date#compareTo}}

## 参见

- {{Jref java.util.Date#after}}：严格晚于判断
- {{Jref java.util.Date#before}}：严格早于判断
- {{Jref java.util.Date#equals}}：相等判断
- [`Date`](../index.md)：这个类型的全部成员
