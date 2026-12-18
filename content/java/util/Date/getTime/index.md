---
title: getTime()
compat: java.util.Date#getTime
---

# getTime()

```java
public long getTime()
```

## 描述

`Date` 的 **`getTime()`** 返回本 `Date` 对象所表示的自 1970 年 1 月 1 日 00:00:00 GMT 起的毫秒数。

`Date` 在内部只保存这样一个毫秒时间点，所有字段读取方法（`getYear`、`getHours` 等）都是基于它和默认时区换算出来的，所以 `getTime()` 的结果不受时区影响，也不涉及闰秒。

## 返回值

返回 `long`，即距离 epoch 的毫秒数。epoch 本身是 `0`，早于 epoch 的时间是负数。方法只读，不抛异常。

## 示例

**读取毫秒时间戳**

<!-- doctest java/util/Date/DateJob035.java#getTime-basic -->
```java
System.out.println("new Date(0L).getTime() -> " + new Date(0L).getTime());
// => new Date(0L).getTime() -> 0
System.out.println("new Date(1234567890123L).getTime() -> " + new Date(1234567890123L).getTime());
// => new Date(1234567890123L).getTime() -> 1234567890123
Date mutable = new Date(0L);
mutable.setTime(42L);
System.out.println("setTime(42L) 后 getTime() -> " + mutable.getTime());
// => setTime(42L) 后 getTime() -> 42
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Date#getTime}}

## 参见

- {{Jref java.util.Date#setTime}}：修改时间点
- {{Jref java.util.Date#Date-long}}：用毫秒值构造
- {{Jref java.util.Date#hashCode}}：由这个值推导出的哈希
- [`Date`](../index.md)：这个类型的全部成员
