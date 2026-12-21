---
title: before()
compat: java.util.Date#before
---

# before()

```java
public boolean before(java.util.Date when)
```

## 描述

`Date` 的 **`before(Date)`** 判断本日期是否在指定日期之前：当且仅当本 `Date` 对象所表示的瞬间**严格早于** `when` 所表示的瞬间时返回 `true`，其余情况返回 `false`。

比较的是毫秒时间点，与两个对象各自的时区字段无关；两者相等时返回 `false`。

## 参数

<dl class="api-list">
<dt><code>when</code></dt>
<dd>要比较的日期，不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `boolean`：本对象的时间点严格早于 `when` 时为 `true`；相等、更晚时为 `false`。`when` 为 `null` 时不返回，抛 `NullPointerException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `when` 为 `null` | `NullPointerException` |

## 示例

**严格早于判断与 null 参数**

<!-- doctest java/util/Date/DateJob035.java#before-basic -->
```java
Date first = new Date(1000L);
Date second = new Date(2000L);
System.out.println("first.before(second) -> " + first.before(second));
// => first.before(second) -> true
System.out.println("second.before(first) -> " + second.before(first));
// => second.before(first) -> false
System.out.println("first.before(new Date(1000L)) -> " + first.before(new Date(1000L)));
// => first.before(new Date(1000L)) -> false
try {
    first.before(null);
} catch (NullPointerException ex) {
    System.out.println("first.before(null) -> " + ex.getClass().getName());
// => first.before(null) -> java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Date#before}}

## 参见

- {{Jref java.util.Date#after}}：严格晚于判断
- {{Jref java.util.Date#compareTo}}：三向比较
- {{Jref java.util.Date#getTime}}：比较依据的毫秒值
- [`Date`](../index.md)：这个类型的全部成员
