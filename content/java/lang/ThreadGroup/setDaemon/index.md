---
title: setDaemon()
compat: java.lang.ThreadGroup#setDaemon
generated: true
---

# setDaemon()

`ThreadGroup` 的 `setDaemon` 是实例方法，接收 1 个参数。

```java
public void setDaemon(boolean daemon)
```

> 规范原文：Changes the daemon status of this thread group. First, the checkAccess method of this thread group is called with no arguments; this may result in a security exception. A daemon thread group is automatically destroyed when its last thread is stopped or its last thread group is destroyed

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>daemon</code></dt>
<dd>if true, marks this thread group as a daemon thread group; otherwise, marks this thread gr…</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ThreadGroup#setDaemon}}

## 参见

- {{Jref java.lang.ThreadGroup#activeCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ThreadGroup#activeGroupCount}} —— 同类的方法，放在一起看更清楚
- [`ThreadGroup`](../index.md) —— 这个类型的全部成员