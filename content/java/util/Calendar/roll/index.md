---
title: roll()
compat: java.util.Calendar#roll
generated: true
---

# roll()

`Calendar` 的 `roll` 是实例方法，接收 2 个参数，共 2 个重载。

```java
public abstract void roll(int field, boolean amount)
public void roll(int field, int amount)
```

> 规范原文：Adds the specified (signed) amount to the specified calendar field without changing larger fields. A negative amount means to roll down. NOTE: This default implementation on Calendar just repeatedly calls the version of roll() that rolls by one unit. This may not always do the right thing. For example, if the DAY_OF_MONTH field is 31, rolling through February will leave it set to 28. The Gregorian…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>field</code></dt>
<dd>the calendar field</dd>
<dt><code>amount</code></dt>
<dd>the signed amount to add to the calendar field</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Calendar#roll-int-boolean, java.util.Calendar#roll-int-int}}

## 参见

- {{Jref java.util.Calendar#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Calendar#after}} —— 同类的方法，放在一起看更清楚
- [`Calendar`](../index.md) —— 这个类型的全部成员