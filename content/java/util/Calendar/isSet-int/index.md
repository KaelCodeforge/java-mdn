---
title: isSet()
compat: java.util.Calendar#isSet-int
---

# isSet()

```java
public final boolean isSet(int field)
```

## 描述

`Calendar` 的 **`isSet(int)`** 方法判断指定的日历字段当前是否已经设值。它不仅包含通过 `set` 显式设置的值，也包含 `get` 等方法触发内部字段计算后填入的值。

新建的 `Calendar` 所有字段都处于未设置状态；`clear()` 会把全部字段重新标成未设置，`clear(int)` 只清指定字段。一旦某个读取方法（如 `get`、`getTimeInMillis`）触发了字段计算，被计算出来的字段也会被视为已经设置，这正是文档强调“包括由 `get` 调用触发的内部字段计算设置的值”的原因。

`field` 超出合法范围（小于 0 或不小于 `Calendar.FIELD_COUNT`）时，读取内部标志数组会抛出 `ArrayIndexOutOfBoundsException`。

## 参数

<dl class="api-list">
<dt><code>field</code></dt>
<dd>要检测的日历字段常量，例如 <code>Calendar.YEAR</code>、<code>Calendar.MONTH</code>。</dd>
</dl>

## 返回值

返回 `boolean`：该字段已有值返回 `true`，没有值返回 `false`。

## 示例

**显式设置与 get 触发计算**

<!-- doctest java/util/Calendar/CalendarJob009Queries.java#isSet-basic -->
```java
Calendar cal = utc();
cal.clear();
System.out.println("clear() 后 isSet(YEAR) -> " + cal.isSet(Calendar.YEAR));
// => clear() 后 isSet(YEAR) -> false
cal.set(Calendar.YEAR, 2024);
System.out.println("set(YEAR, 2024) 后 isSet(YEAR) -> " + cal.isSet(Calendar.YEAR));
// => set(YEAR, 2024) 后 isSet(YEAR) -> true
System.out.println("此时 isSet(MONTH) -> " + cal.isSet(Calendar.MONTH));
// => 此时 isSet(MONTH) -> false
cal.set(2024, Calendar.MARCH, 15);
cal.get(Calendar.DAY_OF_WEEK);
System.out.println("get(DAY_OF_WEEK) 触发计算后 isSet(DAY_OF_WEEK) -> " + cal.isSet(Calendar.DAY_OF_WEEK));
// => get(DAY_OF_WEEK) 触发计算后 isSet(DAY_OF_WEEK) -> true
```
<!-- /doctest -->

**越界字段**

<!-- doctest java/util/Calendar/CalendarJob009Queries.java#isSet-invalid -->
```java
try {
    cal.isSet(-1);
} catch (ArrayIndexOutOfBoundsException ex) {
    System.out.println("isSet(-1) -> " + ex.getClass().getName());
// => isSet(-1) -> java.lang.ArrayIndexOutOfBoundsException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#isSet-int}}

## 参见

- {{Jref java.util.Calendar#clear}} —— 把字段重新标记为未设置
- {{Jref java.util.Calendar#get}} —— 读取字段时会触发内部计算
- {{Jref java.util.Calendar#set-int-int}} —— 显式设置单个字段
- [`Calendar`](../index.md) —— 这个类型的全部成员
