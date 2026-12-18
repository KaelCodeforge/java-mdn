---
title: TimeZone(...)
compat: java.util.TimeZone#TimeZone
---

# TimeZone(...)

```java
public TimeZone()
```

## 描述

`TimeZone` 的唯一构造器，没有参数，仅供子类构造对象时显式或隐式调用 `super()`。`TimeZone` 本身是抽象类，不能直接 `new TimeZone()`。

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/TimeZone/TimeZoneJob055.java#TimeZone-constructor -->
```java
TimeZone simple = new SimpleTimeZone(8 * 3600000, "MyZone-8");
System.out.println("子类 SimpleTimeZone 构造后 ID: " + simple.getID());
// => 子类 SimpleTimeZone 构造后 ID: MyZone-8
System.out.println("原始偏移: " + simple.getRawOffset());
// => 原始偏移: 28800000
System.out.println("是 TimeZone 实例: " + (simple instanceof TimeZone));
// => 是 TimeZone 实例: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TimeZone#TimeZone}}

## 参见

- [`TimeZone`](../index.md) —— 这个类型的全部成员
- {{Jref java.util.TimeZone#getTimeZone}} —— 创建 `TimeZone` 的常用静态工厂方法
- {{Jref java.util.TimeZone#clone}} —— 复制一个已有的时区对象
