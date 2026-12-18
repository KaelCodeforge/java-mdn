---
title: complete()
compat: java.util.Calendar#complete
generated: true
---

# complete()

`Calendar` 的 `complete` 是实例方法，不接收参数。

```java
protected void complete()
```

> 规范原文：Fills in any unset fields in the calendar fields. First, the #computeTime() method is called if the time value (millisecond offset from the &lt;a href="#Epoch"&gt;Epoch&lt;/a&gt;) has not been calculated from calendar field values. Then, the #computeFields() method is called to calculate all calendar field values

## 返回值

没有返回值。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Calendar#complete}}

## 参见

- {{Jref java.util.Calendar#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Calendar#after}} —— 同类的方法，放在一起看更清楚
- [`Calendar`](../index.md) —— 这个类型的全部成员