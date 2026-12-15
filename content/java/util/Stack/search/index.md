---
title: search()
compat: java.util.Stack#search
generated: true
---

# search()

`Stack` 的 `search` 是实例方法，接收 1 个参数，返回 `int`。

```java
public int search(Object object)
```

> 规范原文：Returns the 1-based position where an object is on this stack. If the object o occurs as an item in this stack, this method returns the distance from the top of the stack of the occurrence nearest the top of the stack; the topmost item on the stack is considered to be at distance 1. The equals method is used to compare o to the items in this stack

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>object</code></dt>
<dd>the desired object</dd>
</dl>

## 返回值

the 1-based position from the top of the stack where the object is located; the return value -1 indicates that the object is not on the stack

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Stack#search}}

## 参见

- {{Jref java.util.Stack#empty}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Stack#peek}} —— 同类的方法，放在一起看更清楚
- [`Stack`](../index.md) —— 这个类型的全部成员