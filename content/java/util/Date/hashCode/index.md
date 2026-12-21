---
title: hashCode()
compat: java.util.Date#hashCode
---

# hashCode()

```java
public int hashCode()
```

## 描述

`Date` 的 **`hashCode()`** 返回本对象的哈希码。结果是 `getTime()` 返回的 `long` 值两半的按位异或：`(int)(this.getTime() ^ (this.getTime() >>> 32))`。

## 返回值

返回 `int` 哈希码，由毫秒时间戳的高 32 位与低 32 位异或得到。`equals` 相等的两个 `Date` 必然返回相同的哈希码；方法不抛异常。

## 示例

**与公式一致，且等值对象哈希相同**

<!-- doctest java/util/Date/DateJob035.java#hashCode-basic -->
```java
long millis = 1234567890123L;
Date hashed = new Date(millis);
int expected = (int) (millis ^ (millis >>> 32));
System.out.println("hashCode() -> " + hashed.hashCode());
// => hashCode() -> 1912276436
System.out.println("按公式计算 -> " + expected);
// => 按公式计算 -> 1912276436
System.out.println("与等值 Date 的哈希相同 -> " + (hashed.hashCode() == new Date(millis).hashCode()));
// => 与等值 Date 的哈希相同 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Date#hashCode}}

## 参见

- {{Jref java.util.Date#equals}}：与哈希一致的相等判断
- {{Jref java.util.Date#getTime}}：哈希的输入
- [`Date`](../index.md)：这个类型的全部成员
