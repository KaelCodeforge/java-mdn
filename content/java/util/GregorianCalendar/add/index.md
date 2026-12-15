---
title: add()
compat: java.util.GregorianCalendar#add
generated: true
---

# add()

`GregorianCalendar` 的 `add` 是实例方法，接收 2 个参数。

```java
public void add(int field, int amount)
```

> 规范原文：Adds the specified (signed) amount of time to the given calendar field, based on the calendar's rules. Add rule 1. The value of field after the call minus the value of field before the call is amount, modulo any overflow that has occurred in field. Overflow occurs when a field value exceeds its range and, as a result, the next larger field is incremented or decremented and the field value is adjus…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>field</code></dt>
<dd>the calendar field</dd>
<dt><code>amount</code></dt>
<dd>the amount of date or time to be added to the field</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.GregorianCalendar#add}}

## 参见

- {{Jref java.util.GregorianCalendar#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.GregorianCalendar#equals}} —— 同类的方法，放在一起看更清楚
- [`GregorianCalendar`](../index.md) —— 这个类型的全部成员