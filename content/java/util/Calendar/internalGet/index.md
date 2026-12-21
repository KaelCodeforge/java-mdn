---
title: internalGet()
compat: java.util.Calendar#internalGet
---

# internalGet()

```java
protected final int internalGet(int field)
```

## 描述

返回给定日历字段的内部原始值。本方法**不做规范化或校验**，也不会触发 {{Jref java.util.Calendar#complete}} 的计算，只是读取内部 `fields` 数组中的当前值；它主要供子类在实现 `computeFields`、`computeTime` 时使用。与 {{Jref java.util.Calendar#get}} 的区别是：`get` 会先补全并规范化字段（例如把宽松模式下非法的 2 月 31 日归一化为 3 月 2 日），而 `internalGet` 读到的仍是原始设置值。

## 参数

<dl class="api-list">
<dt><code>field</code></dt>
<dd>要读取的日历字段编号，例如 <code>Calendar.MONTH</code>、<code>Calendar.DAY_OF_MONTH</code>。</dd>
</dl>

## 返回值

返回给定日历字段的内部原始值，类型为 `int`；该字段未设置时得到数组中的默认值 0。字段编号越界时抛出 `ArrayIndexOutOfBoundsException`。

## 示例

<!-- doctest java/util/Calendar/CalendarJob008Methods.java#internalGet-basic -->
```java
class RawCalendar extends GregorianCalendar {
    RawCalendar() {
        super(TimeZone.getTimeZone("UTC"), Locale.US);
    }
    int raw(int field) {
        return internalGet(field);
    }
}
RawCalendar rawCal = new RawCalendar();
rawCal.clear();
rawCal.set(2024, Calendar.FEBRUARY, 31);
System.out.println("set 后 internalGet(DAY_OF_MONTH) = " + rawCal.raw(Calendar.DAY_OF_MONTH));
// => set 后 internalGet(DAY_OF_MONTH) = 31
System.out.println("此时 get(DAY_OF_MONTH) 归一化后 = " + rawCal.get(Calendar.DAY_OF_MONTH));
// => 此时 get(DAY_OF_MONTH) 归一化后 = 2
System.out.println("get 之后 internalGet(MONTH) = " + rawCal.raw(Calendar.MONTH));
// => get 之后 internalGet(MONTH) = 2
try {
    rawCal.raw(-1);
} catch (RuntimeException e) {
    System.out.println("非法字段 -> " + e.getClass().getSimpleName());
// => 非法字段 -> ArrayIndexOutOfBoundsException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#internalGet}}

## 参见

- {{Jref java.util.Calendar#get}}：读取字段值并触发补全与规范化
- {{Jref java.util.Calendar#fields}}：保存日历字段内部值的数组
- {{Jref java.util.Calendar#complete}}：补全时间值与字段值的方法
- [`Calendar`](../index.md)：这个类型的全部成员
