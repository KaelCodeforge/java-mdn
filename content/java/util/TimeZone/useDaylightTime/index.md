---
title: useDaylightTime()
compat: java.util.TimeZone#useDaylightTime
---

# useDaylightTime()

```java
public abstract boolean useDaylightTime()
```

## 描述

`TimeZone` 的 **`useDaylightTime`** 判断该时区是否使用夏令时（规则层面）。它是抽象方法，由子类实现。

如果底层实现支持历史与未来的夏令时规则变化，它参照的是最后已知的夏令时规则（可能是对未来的预测），不一定与当前规则相同；需要把当前规则也考虑进去时用 {{Jref java.util.TimeZone#observesDaylightTime}}。它也是 {{Jref java.util.TimeZone#getDSTSavings}} 默认实现的判断依据。

## 返回值

返回 `boolean`：该时区使用夏令时返回 `true`，否则返回 `false`。例如 `America/Los_Angeles` 返回 `true`，`Asia/Shanghai`、`America/Phoenix`、`UTC` 返回 `false`。

## 示例

<!-- doctest java/util/TimeZone/TimeZoneJob055.java#useDaylightTime-basic -->
```java
System.out.println("America/Los_Angeles: " + TimeZone.getTimeZone("America/Los_Angeles").useDaylightTime());
// => America/Los_Angeles: true
System.out.println("Asia/Shanghai: " + TimeZone.getTimeZone("Asia/Shanghai").useDaylightTime());
// => Asia/Shanghai: false
System.out.println("America/Phoenix: " + TimeZone.getTimeZone("America/Phoenix").useDaylightTime());
// => America/Phoenix: false
System.out.println("UTC: " + TimeZone.getTimeZone("UTC").useDaylightTime());
// => UTC: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TimeZone#useDaylightTime}}

## 参见

- {{Jref java.util.TimeZone#inDaylightTime}} —— 某个时刻是否处于夏令时
- {{Jref java.util.TimeZone#observesDaylightTime}} —— 当前或未来是否处于夏令时
- {{Jref java.util.TimeZone#getDSTSavings}} —— 夏令时增量，默认取决于本方法
- [`TimeZone`](../index.md) —— 这个类型的全部成员
