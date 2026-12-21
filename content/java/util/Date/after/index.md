---
title: after()
compat: java.util.Date#after
---

# after()

```java
public boolean after(java.util.Date when)
```

## 描述

`Date` 的 **`after(Date)`** 判断本日期是否在指定日期之后：当且仅当本 `Date` 对象所表示的瞬间**严格晚于** `when` 所表示的瞬间时返回 `true`，其余情况返回 `false`。

比较的是毫秒时间点，与两个对象各自的时区字段无关；两者相等时返回 `false`。

## 参数

<dl class="api-list">
<dt><code>when</code></dt>
<dd>要比较的日期，不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `boolean`：本对象的时间点严格晚于 `when` 时为 `true`；相等、更早时为 `false`。`when` 为 `null` 时不返回，抛 `NullPointerException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `when` 为 `null` | `NullPointerException` |

## 示例

**严格晚于判断与 null 参数**

<!-- doctest java/util/Date/DateJob035.java#after-basic -->
```java
Date early = new Date(1000L);
Date late = new Date(2000L);
System.out.println("late.after(early) -> " + late.after(early));
// => late.after(early) -> true
System.out.println("early.after(late) -> " + early.after(late));
// => early.after(late) -> false
System.out.println("early.after(new Date(1000L)) -> " + early.after(new Date(1000L)));
// => early.after(new Date(1000L)) -> false
try {
    early.after(null);
} catch (NullPointerException ex) {
    System.out.println("early.after(null) -> " + ex.getClass().getName());
// => early.after(null) -> java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Date#after}}

## 参见

- {{Jref java.util.Date#before}}：严格早于判断
- {{Jref java.util.Date#compareTo}}：三向比较
- {{Jref java.util.Date#getTime}}：比较依据的毫秒值
- [`Date`](../index.md)：这个类型的全部成员
