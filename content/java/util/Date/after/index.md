---
title: after()
compat: java.util.Date#after
generated: true
---

# after()

`Date` 的 `after` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean after(java.util.Date when)
```

> 规范原文：Tests if this date is after the specified date

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>when</code></dt>
<dd>a date</dd>
</dl>

## 返回值

true if and only if the instant represented by this Date object is strictly later than the instant represented by when; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Date#after}}

## 参见

- {{Jref java.util.Date#UTC}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Date#before}} —— 同类的方法，放在一起看更清楚
- [`Date`](../index.md) —— 这个类型的全部成员