---
title: getSeconds()
compat: java.util.Date#getSeconds
generated: true
---

# getSeconds()

`Date` 的 `getSeconds` 是实例方法，不接收参数，返回 `int`。

```java
public int getSeconds()
```

> 规范原文：Returns the number of seconds past the minute represented by this date. The value returned is between 0 and 61. The values 60 and 61 can only occur on those Java Virtual Machines that take leap seconds into account

## 返回值

the number of seconds past the minute represented by this date

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Date#getSeconds}}

## 参见

- {{Jref java.util.Date#UTC}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Date#after}} —— 同类的方法，放在一起看更清楚
- [`Date`](../index.md) —— 这个类型的全部成员