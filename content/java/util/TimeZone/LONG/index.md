---
title: LONG
compat: java.util.TimeZone#LONG
---

# LONG

```java
public static final int LONG
```

## 描述

`TimeZone` 的 **`LONG`** 是传给 {{Jref java.util.TimeZone#getDisplayName}} 的样式常量，表示"长名称"，例如 `Pacific Standard Time`；与之相对的是表示缩写（如 `PST`）的 {{Jref java.util.TimeZone#SHORT}}。

## 字段值

类型 `int`，值为 `1`，是 `static final` 常量。`getDisplayName` 的 `style` 参数只接受 `LONG` 和 `SHORT`，传其他值会抛 `IllegalArgumentException`。

## 示例

<!-- doctest java/util/TimeZone/TimeZoneJob055.java#LONG-basic -->
```java
TimeZone la = TimeZone.getTimeZone("America/Los_Angeles");
System.out.println("LONG 的值: " + TimeZone.LONG);
// => LONG 的值: 1
System.out.println("用 LONG 取长名称: " + la.getDisplayName(false, TimeZone.LONG, Locale.US));
// => 用 LONG 取长名称: Pacific Standard Time
System.out.println("与 SHORT 不同: " + !la.getDisplayName(false, TimeZone.LONG, Locale.US)
        .equals(la.getDisplayName(false, TimeZone.SHORT, Locale.US)));
// => 与 SHORT 不同: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TimeZone#LONG}}

## 参见

- {{Jref java.util.TimeZone#SHORT}} —— 另一个样式常量，得到缩写名称
- {{Jref java.util.TimeZone#getDisplayName}} —— 使用这两个常量选择名称样式
- [`TimeZone`](../index.md) —— 这个类型的全部成员
