---
title: clone()
compat: java.util.GregorianCalendar#clone
---

# clone()

```java
public Object clone()
```

## 描述

`GregorianCalendar` 的 **`clone`** 创建并返回当前日历对象的一份副本。副本与原对象内容相同，但彼此独立：修改副本不会影响原对象。

它覆写 `Calendar.clone` 并额外复制内部的日期计算状态，复制后的两个对象可以各自独立地调用 `add`、`set` 等方法。返回值类型声明为 `Object`，使用时需要转型为 `GregorianCalendar`。

## 返回值

返回当前 `GregorianCalendar` 的副本，类型声明为 `Object`，实际运行时对象是 `GregorianCalendar`。副本与原对象的 `==` 为 `false`；内容相同时 `equals` 为 `true`，且 `hashCode` 相同。副本的日历字段、时区、语言区域相关参数和改历日期都是独立复制的，修改一边不会影响另一边。

## 示例

<!-- doctest java/util/GregorianCalendar/GregorianCalendarJob039.java#clone-basic -->
```java
GregorianCalendar original = utc();
original.set(2024, Calendar.JUNE, 15, 10, 30, 0);
GregorianCalendar copy = (GregorianCalendar) original.clone();
System.out.println("clone 后 == 原对象 -> " + (copy == original) + "，equals -> " + copy.equals(original));
// => clone 后 == 原对象 -> false，equals -> true
copy.add(Calendar.DAY_OF_MONTH, 1);
System.out.println("修改副本后 原对象 -> " + ymd(original) + "，副本 -> " + ymd(copy));
// => 修改副本后 原对象 -> 2024-6-15，副本 -> 2024-6-16
```
<!-- /doctest -->

`clone` 得到的是新对象（`==` 为 `false`），但初始内容相等（`equals` 为 `true`）；给副本加一天后原对象保持原日期。

## 版本兼容性

{{Compat java.util.GregorianCalendar#clone}}

## 参见

- {{Jref java.util.GregorianCalendar#equals}}：比较两个日历的内容
- {{Jref java.util.GregorianCalendar#hashCode}}：与 `equals` 一致的哈希值
- {{Jref java.util.GregorianCalendar#add}}：修改日历字段
- [`GregorianCalendar`](../index.md)：这个类型的全部成员
