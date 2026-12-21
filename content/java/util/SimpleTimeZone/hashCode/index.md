---
title: hashCode()
compat: java.util.SimpleTimeZone#hashCode
---

# hashCode()

```java
public int hashCode()
```

## 描述

`SimpleTimeZone` 的 **`hashCode`** 返回当前时区对象的哈希码，与 {{Jref java.util.SimpleTimeZone#equals}} 的相等性保持一致。

哈希值由原始偏移和夏令时起止规则的各个字段组合得到：两个 `equals` 返回 `true` 的对象一定得到相同的哈希码，因此可以安全地把 `SimpleTimeZone` 放进 `HashMap` 或 `HashSet`。方法带有 `synchronized` 修饰，读取规则字段时是线程安全的。

## 返回值

返回 `int` 类型的哈希码。相同的规则与偏移必然得到相同的值；不同规则通常得到不同的值，但哈希码相等不代表对象一定相等，相等性仍以 `equals` 为准。

## 示例

<!-- doctest java/util/SimpleTimeZone/SimpleTimeZoneJob053.java#hashCode-equal -->
```java
SimpleTimeZone h1 = new SimpleTimeZone(HOUR, "Test/Hash",
    Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR,
    Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
SimpleTimeZone h2 = new SimpleTimeZone(HOUR, "Test/Hash",
    Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR,
    Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
System.out.println("equals=" + h1.equals(h2) + ", hashCode 相等=" + (h1.hashCode() == h2.hashCode()));
// => equals=true, hashCode 相等=true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SimpleTimeZone#hashCode}}

## 参见

- {{Jref java.util.SimpleTimeZone#equals}} —— 判断两个时区对象是否相等
- {{Jref java.util.SimpleTimeZone#hasSameRules}} —— 只比较规则与偏移
- [`SimpleTimeZone`](../index.md) —— 这个类型的全部成员
