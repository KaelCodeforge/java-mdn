---
title: getDefault()
compat: java.util.TimeZone#getDefault
---

# getDefault()

```java
public static TimeZone getDefault()
```

## 描述

`TimeZone` 的 **`getDefault`** 是静态方法，返回 JVM 的默认时区。它每次返回的是缓存默认时区的**克隆**，因此调用方修改返回值不会影响其他代码看到的默认时区。

默认时区的确定顺序是：

1. 若系统属性 `user.timezone` 有值，用它作为时区 ID；
2. 否则检测平台时区 ID；
3. 若以上 ID 无法识别，最后退回 `GMT`。

确定后该时区会被缓存，同时把 ID 写回 `user.timezone` 属性。要改变 JVM 的默认时区，应使用 {{Jref java.util.TimeZone#setDefault}}。

## 返回值

返回默认 `TimeZone` 的副本（克隆），不会返回 `null`。两次连续调用得到的是两个不同的对象，但 ID 与规则相同。

## 示例

<!-- doctest java/util/TimeZone/TimeZoneJob055.java#getDefault-basic -->
```java
TimeZone d1 = TimeZone.getDefault();
TimeZone d2 = TimeZone.getDefault();
System.out.println("默认时区不为 null: " + (d1 != null));
// => 默认时区不为 null: true
System.out.println("两次调用返回不同对象（各自是克隆）: " + (d1 != d2));
// => 两次调用返回不同对象（各自是克隆）: true
System.out.println("两次调用 ID 相同: " + d1.getID().equals(d2.getID()));
// => 两次调用 ID 相同: true
d1.setRawOffset(12345);
System.out.println("改第一个返回值不影响第二个: " + (d2.getRawOffset() != 12345));
// => 改第一个返回值不影响第二个: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TimeZone#getDefault}}

## 参见

- {{Jref java.util.TimeZone#setDefault}} —— 设置或清除缓存的默认时区
- {{Jref java.util.TimeZone#getTimeZone}} —— 按 ID 获取指定时区
- {{Jref java.util.TimeZone#clone}} —— `getDefault` 内部返回的正是克隆
- [`TimeZone`](../index.md) —— 这个类型的全部成员
