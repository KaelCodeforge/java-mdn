---
title: getID()
compat: java.util.TimeZone#getID
---

# getID()

```java
public String getID()
```

## 描述

`TimeZone` 的 **`getID`** 返回这个时区对象的 ID 字符串，例如 `"Asia/Shanghai"`、`"America/Los_Angeles"`、`"GMT+08:00"` 或 `"UTC"`。

如果时区来自自定义 GMT 偏移的写法，返回的是归一化之后的 ID：`getTimeZone("GMT-8")` 得到 `"GMT-08:00"`；传入无法识别的 ID 时，`getTimeZone` 会退回 GMT 时区，其 ID 为 `"GMT"`。

## 返回值

返回 `String`，就是这个时区的标识符。它是程序内部用来查找时区和映射本地化显示名称的标识，不一定与创建时传入的字符串逐字相同（自定义 ID 会被归一化），但含义相同。

## 示例

<!-- doctest java/util/TimeZone/TimeZoneJob055.java#getID-basic -->
```java
System.out.println("内置时区: " + TimeZone.getTimeZone("Asia/Shanghai").getID());
// => 内置时区: Asia/Shanghai
System.out.println("自定义时区归一化: " + TimeZone.getTimeZone("GMT+10").getID());
// => 自定义时区归一化: GMT+10:00
System.out.println("GMT+0010 归一化: " + TimeZone.getTimeZone("GMT+0010").getID());
// => GMT+0010 归一化: GMT+00:10
System.out.println("无法识别的 ID: " + TimeZone.getTimeZone("No/Such_Zone").getID());
// => 无法识别的 ID: GMT
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TimeZone#getID}}

## 参见

- {{Jref java.util.TimeZone#setID}} —— 修改 ID（不会改动其他数据）
- {{Jref java.util.TimeZone#getTimeZone}} —— 按 ID 获取时区对象
- {{Jref java.util.TimeZone#getDisplayName}} —— 面向用户的本地化名称
- [`TimeZone`](../index.md) —— 这个类型的全部成员
