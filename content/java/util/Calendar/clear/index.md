---
title: clear()
compat: java.util.Calendar#clear
generated: true
---

# clear()

`Calendar` 的 `clear` 是实例方法，不接收参数，共 2 个重载。

```java
public void clear()
public void clear(int field)
```

> 规范原文：Sets all the calendar field values and the time value (millisecond offset from the &lt;a href="#Epoch"&gt;Epoch&lt;/a&gt;) of this Calendar undefined. This means that isSet() will return false for all the calendar fields, and the date and time calculations will treat the fields as if they had never been set. A Calendar implementation class may use its specific default field values for date/time ca…

> 其余重载：Sets the given calendar field value and the time value (millisecond offset from the &lt;a href="#Epoch"&gt;Epoch&lt;/a&gt;) of this Calendar undefined. This means that isSet(field) will return false, and the date and time calculations will treat the field as if it had never been set. A Calendar impl…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>field</code></dt>
<dd>the calendar field to be cleared</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Calendar#clear, java.util.Calendar#clear-int}}

## 参见

- {{Jref java.util.Calendar#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Calendar#after}} —— 同类的方法，放在一起看更清楚
- [`Calendar`](../index.md) —— 这个类型的全部成员