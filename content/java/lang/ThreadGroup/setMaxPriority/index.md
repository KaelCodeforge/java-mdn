---
title: setMaxPriority()
compat: java.lang.ThreadGroup#setMaxPriority
generated: true
---

# setMaxPriority()

`ThreadGroup` 的 `setMaxPriority` 是实例方法，接收 1 个参数。

```java
public void setMaxPriority(int pri)
```

> 规范原文：Sets the maximum priority of the group. Threads in the thread group that already have a higher priority are not affected. First, the checkAccess method of this thread group is called with no arguments; this may result in a security exception. If the pri argument is less than Thread#MIN_PRIORITY or greater than Thread#MAX_PRIORITY, the maximum priority of the group remains unchanged. Otherwise, the…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>pri</code></dt>
<dd>the new priority of the thread group</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ThreadGroup#setMaxPriority}}

## 参见

- {{Jref java.lang.ThreadGroup#activeCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ThreadGroup#activeGroupCount}} —— 同类的方法，放在一起看更清楚
- [`ThreadGroup`](../index.md) —— 这个类型的全部成员