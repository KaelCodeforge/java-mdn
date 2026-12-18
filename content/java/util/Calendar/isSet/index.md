---
title: isSet
compat: java.util.Calendar#isSet
---

# isSet

```java
protected boolean[] isSet
```

## 描述

受保护的 `boolean[]` 字段，用来标记每个日历字段是否已经被设置。新建的日历对象没有任何字段被设置；一旦调用过会生成字段值的方法（例如 {{Jref java.util.Calendar#get}}），之后所有字段都保持已设置状态。数组长度为 {{Jref java.util.Calendar#FIELD_COUNT}}，下标与字段编号对应，范围从 `ERA` 到 `DST_OFFSET`。

## 字段值

类型为 `boolean[]`，长度等于 `Calendar.FIELD_COUNT`（17）；`isSet[field]` 为 `true` 表示对应字段已有值，包括由 `get` 等内部计算填充的值。调用 `clear()` 会把全部元素置为 `false`，调用 `clear(int)` 会把单个字段对应的元素置为 `false`。子类可直接读写该数组；类外读取单个字段的状态可用 {{Jref java.util.Calendar#isSet-int}}。

## 示例

<!-- doctest java/util/Calendar/CalendarJob008Methods.java#isSet-basic -->
```java
class FlagCalendar extends GregorianCalendar {
    FlagCalendar() {
        super(TimeZone.getTimeZone("UTC"), Locale.US);
    }
    boolean[] flags() {
        return isSet;
    }
}
FlagCalendar flagCal = new FlagCalendar();
boolean[] flags = flagCal.flags();
System.out.println("数组长度 = " + flags.length + ", FIELD_COUNT = " + Calendar.FIELD_COUNT);
// => 数组长度 = 17, FIELD_COUNT = 17
flagCal.clear();
System.out.println("clear() 后 isSet[YEAR] = " + flags[Calendar.YEAR]);
// => clear() 后 isSet[YEAR] = false
flagCal.set(Calendar.YEAR, 2024);
System.out.println("set(YEAR) 后 isSet[YEAR] = " + flags[Calendar.YEAR]
        + ", isSet[MONTH] = " + flags[Calendar.MONTH]);
// => set(YEAR) 后 isSet[YEAR] = true, isSet[MONTH] = false
flagCal.get(Calendar.YEAR);
System.out.println("get(YEAR) 计算后 isSet[MONTH] = " + flags[Calendar.MONTH]);
// => get(YEAR) 计算后 isSet[MONTH] = true
System.out.println("与 isSet(int) 一致 = " + (flags[Calendar.MONTH] == flagCal.isSet(Calendar.MONTH)));
// => 与 isSet(int) 一致 = true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#isSet}}

## 参见

- {{Jref java.util.Calendar#isSet-int}}：判断单个字段是否已设置的方法
- {{Jref java.util.Calendar#clear}}：清除已设置的字段
- {{Jref java.util.Calendar#fields}}：保存字段值的数组
- [`Calendar`](../index.md)：这个类型的全部成员
