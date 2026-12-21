---
title: hashCode()
compat: java.util.GregorianCalendar#hashCode
---

# hashCode()

```java
public int hashCode()
```

## 描述

`GregorianCalendar` 的 **`hashCode`** 生成当前日历对象的哈希码，供 `HashMap` 等哈希容器使用。

它的计算同时考虑了父类 `Calendar` 的状态和改历日期，并与 `equals` 的约定保持一致：两个 `equals` 为 `true` 的 `GregorianCalendar` 对象，`hashCode` 一定相同。

## 返回值

返回当前日历对象的哈希码，类型为 `int`。内容相等的日历（同一时刻、相同的日历参数与改历日期）得到相同的哈希码；克隆副本的哈希码与原对象相同。

## 示例

<!-- doctest java/util/GregorianCalendar/GregorianCalendarJob039.java#hashCode-basic -->
```java
GregorianCalendar hashA = utc();
hashA.set(2024, Calendar.MAY, 1, 10, 0, 0);
GregorianCalendar hashB = utc();
hashB.set(2024, Calendar.MAY, 1, 10, 0, 0);
System.out.println("equals -> " + hashA.equals(hashB));
// => equals -> true
System.out.println("hashCode 相同 -> " + (hashA.hashCode() == hashB.hashCode()));
// => hashCode 相同 -> true
GregorianCalendar hashCopy = (GregorianCalendar) hashA.clone();
System.out.println("clone 的 hashCode 相同 -> " + (hashCopy.hashCode() == hashA.hashCode()));
// => clone 的 hashCode 相同 -> true
```
<!-- /doctest -->

两个设置完全相同的日历 `equals` 为 `true`，哈希码也相同；用 `clone` 复制的副本哈希码同样一致。

## 版本兼容性

{{Compat java.util.GregorianCalendar#hashCode}}

## 参见

- {{Jref java.util.GregorianCalendar#equals}}：与哈希码保持一致的相等性判断
- {{Jref java.util.GregorianCalendar#getGregorianChange}}：参与哈希计算的改历日期
- {{Jref java.util.GregorianCalendar#clone}}：复制出哈希码相同的副本
- [`GregorianCalendar`](../index.md)：这个类型的全部成员
