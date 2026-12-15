---
title: roll()
compat: java.util.GregorianCalendar#roll
generated: true
---

# roll()

`GregorianCalendar` 的 `roll` 是实例方法，接收 2 个参数，共 2 个重载。

```java
public void roll(int field, boolean up)
public void roll(int field, int amount)
```

> 规范原文：Adds or subtracts (up/down) a single unit of time on the given time field without changing larger fields. Example: Consider a GregorianCalendar originally set to December 31, 1999. Calling true) sets the calendar to January 31, 1999. The YEAR field is unchanged because it is a larger field than MONTH

> 其余重载：Adds a signed amount to the specified calendar field without changing larger fields. A negative roll amount means to subtract from field without changing larger fields. If the specified amount is 0, this method performs nothing. This method calls #complete() before adding the amount so that all the…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>field</code></dt>
<dd>indicates if the value of the specified calendar field is to be rolled up or rolled down.…</dd>
<dt><code>up</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>amount</code></dt>
<dd>the signed amount to add to field</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.GregorianCalendar#roll-int-boolean, java.util.GregorianCalendar#roll-int-int}}

## 参见

- {{Jref java.util.GregorianCalendar#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.GregorianCalendar#clone}} —— 同类的方法，放在一起看更清楚
- [`GregorianCalendar`](../index.md) —— 这个类型的全部成员