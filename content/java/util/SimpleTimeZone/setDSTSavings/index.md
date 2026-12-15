---
title: setDSTSavings()
compat: java.util.SimpleTimeZone#setDSTSavings
generated: true
---

# setDSTSavings()

`SimpleTimeZone` 的 `setDSTSavings` 是实例方法，接收 1 个参数。

```java
public void setDSTSavings(int millisSavedDuringDST)
```

> 规范原文：Sets the amount of time in milliseconds that the clock is advanced during daylight saving time

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>millisSavedDuringDST</code></dt>
<dd>the number of milliseconds the time is advanced with respect to standard time when the day…</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.SimpleTimeZone#setDSTSavings}}

## 参见

- {{Jref java.util.SimpleTimeZone#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.SimpleTimeZone#equals}} —— 同类的方法，放在一起看更清楚
- [`SimpleTimeZone`](../index.md) —— 这个类型的全部成员