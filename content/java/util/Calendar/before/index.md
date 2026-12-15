---
title: before()
compat: java.util.Calendar#before
generated: true
---

# before()

`Calendar` 的 `before` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean before(Object when)
```

> 规范原文：Returns whether this Calendar represents a time before the time represented by the specified Object. This method is equivalent to: &lt;pre&gt;compareTo(when) &lt; 0 &lt;/pre&gt; if and only if when is a Calendar instance. Otherwise, the method returns false

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>when</code></dt>
<dd>the Object to be compared</dd>
</dl>

## 返回值

true if the time of this Calendar is before the time represented by when; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Calendar#before}}

## 参见

- {{Jref java.util.Calendar#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Calendar#after}} —— 同类的方法，放在一起看更清楚
- [`Calendar`](../index.md) —— 这个类型的全部成员