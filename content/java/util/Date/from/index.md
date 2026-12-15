---
title: from()
compat: java.util.Date#from
generated: true
---

# from()

`Date` 的 `from` 是静态方法，接收 1 个参数，返回 `Date`。

```java
public static Date from(java.time.Instant instant)
```

> 规范原文：Obtains an instance of Date from an Instant object. Instant uses a precision of nanoseconds, whereas Date uses a precision of milliseconds. The conversion will trancate any excess precision information as though the amount in nanoseconds was subject to integer division by one million. Instant can store points on the time-line further in the future and further in the past than Date. In this scenari…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>instant</code></dt>
<dd>the instant to convert</dd>
</dl>

## 返回值

a Date representing the same point on the time-line as the provided instant

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Date#from}}

## 参见

- {{Jref java.util.Date#UTC}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Date#after}} —— 同类的方法，放在一起看更清楚
- [`Date`](../index.md) —— 这个类型的全部成员