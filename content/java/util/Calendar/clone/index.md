---
title: clone()
compat: java.util.Calendar#clone
---

# clone()

```java
public Object clone()
```

## 描述

创建并返回本对象的一个副本。`Calendar` 覆写了 `Object.clone()`，会复制内部的字段数组、设置标记数组和时区对象，使副本与原对象各自独立；修改副本的字段或时间不会影响原对象。

## 返回值

返回 `Object`，实际是当前 `Calendar` 对象的一个副本，运行时类型与本对象相同；副本与原对象是不同实例，但初始包含相同的字段值、时间值和时区。

## 示例

<!-- doctest java/util/Calendar/CalendarJob007Methods.java#clone-basic -->
```java
Calendar cloneOrig = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
cloneOrig.clear();
cloneOrig.set(2024, Calendar.JUNE, 15);
Calendar cloneCopy = (Calendar) cloneOrig.clone();
System.out.println("副本与原对象 equals -> " + cloneCopy.equals(cloneOrig));
// => 副本与原对象 equals -> true
System.out.println("是不同的实例 -> " + (cloneCopy != cloneOrig));
// => 是不同的实例 -> true
System.out.println("时间值相同 -> " + (cloneCopy.getTimeInMillis() == cloneOrig.getTimeInMillis()));
// => 时间值相同 -> true
cloneCopy.add(Calendar.DAY_OF_MONTH, 1);
System.out.println("改副本后原对象仍是 " + cloneOrig.get(Calendar.DAY_OF_MONTH) + " 日，副本是 "
        + cloneCopy.get(Calendar.DAY_OF_MONTH) + " 日");
// => 改副本后原对象仍是 15 日，副本是 16 日
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#clone}}

## 参见

- {{Jref java.lang.Object#clone}}：`Object` 上被覆写的原始方法
- {{Jref java.util.Calendar#equals}}：比较两个日历是否相等
- {{Jref java.util.Calendar#compareTo}}：比较两个日历的时间值
- {{Jref java.util.Calendar#getTimeInMillis}}：读取毫秒时间值
- [`Calendar`](../index.md)：这个类型的全部成员
