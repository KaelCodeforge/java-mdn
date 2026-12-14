---
title: toLocaleString()
compat: java.util.Date#toLocaleString
generated: true
---

# toLocaleString()

`Date` 的 `toLocaleString` 是实例方法，不接收参数，返回 `String`。

```java
public String toLocaleString()
```

> 规范原文：Creates a string representation of this Date object in an implementation-dependent form. The intent is that the form should be familiar to the user of the Java application, wherever it may happen to be running. The intent is comparable to that of the "%c" format supported by the strftime() function of ISO C

## 返回值

a string representation of this date, using the locale conventions

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Date#toLocaleString}}

## 参见

- {{Jref java.util.Date#UTC}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Date#after}} —— 同类的方法，放在一起看更清楚
- [`Date`](../index.md) —— 这个类型的全部成员