---
title: clone()
compat: java.util.Date#clone
---

# clone()

```java
public Object clone()
```

## 描述

`Date` 的 **`clone()`** 返回本对象的一个副本：新对象与原对象表示同一个毫秒时间点，但两者是不同的实例，之后各自修改互不影响。

## 返回值

返回一个新的 `Date` 对象，声明类型是 `Object`，使用时通常写成 `(Date) d.clone()`。新对象的 `getTime()` 与原对象相同，但 `clone != d`；修改副本不会改变原对象。

## 示例

**得到独立的副本**

<!-- doctest java/util/Date/DateJob035.java#clone-basic -->
```java
Date original = new Date(1000L);
Date copy = (Date) original.clone();
System.out.println("copy.getTime() -> " + copy.getTime());
// => copy.getTime() -> 1000
System.out.println("copy 与 original 不是同一对象 -> " + (copy != original));
// => copy 与 original 不是同一对象 -> true
copy.setTime(5000L);
System.out.println("修改 copy 不影响 original -> " + original.getTime());
// => 修改 copy 不影响 original -> 1000
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Date#clone}}

## 参见

- {{Jref java.util.Date#getTime}}：副本保持一致的时间值
- {{Jref java.util.Date#equals}}：副本与原对象相等
- [`Date`](../index.md)：这个类型的全部成员
