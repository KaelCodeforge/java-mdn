---
title: SHORT
compat: java.util.TimeZone#SHORT
---

# SHORT

```java
public static final int SHORT
```

## 描述

`TimeZone` 的 **`SHORT`** 是传给 {{Jref java.util.TimeZone#getDisplayName}} 的样式常量，表示"短名称"（缩写），例如 `PST`；与之相对的是表示完整名称的 {{Jref java.util.TimeZone#LONG}}。

## 字段值

类型 `int`，值为 `0`，是 `static final` 常量。`getDisplayName` 的 `style` 参数只接受 `LONG` 和 `SHORT`，传其他值会抛 `IllegalArgumentException`。

## 示例

<!-- doctest java/util/TimeZone/TimeZoneJob055.java#SHORT-basic -->
```java
System.out.println("SHORT 的值: " + TimeZone.SHORT);
// => SHORT 的值: 0
TimeZone laShort = TimeZone.getTimeZone("America/Los_Angeles");
System.out.println("用 SHORT 取缩写: " + laShort.getDisplayName(false, TimeZone.SHORT, Locale.US));
// => 用 SHORT 取缩写: PST
System.out.println("夏令时缩写: " + laShort.getDisplayName(true, TimeZone.SHORT, Locale.US));
// => 夏令时缩写: PDT
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TimeZone#SHORT}}

## 参见

- {{Jref java.util.TimeZone#LONG}} —— 另一个样式常量，得到完整名称
- {{Jref java.util.TimeZone#getDisplayName}} —— 使用这两个常量选择名称样式
- [`TimeZone`](../index.md) —— 这个类型的全部成员
