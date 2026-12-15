---
title: uncaughtException()
compat: java.lang.ThreadGroup#uncaughtException
generated: true
---

# uncaughtException()

`ThreadGroup` 的 `uncaughtException` 是实例方法，接收 2 个参数。

```java
public void uncaughtException(Thread thread, Throwable cause)
```

> 规范原文：Called by the Java Virtual Machine when a thread in this thread group stops because of an uncaught exception, and the thread does not have a specific Thread.UncaughtExceptionHandler installed. The uncaughtException method of ThreadGroup does the following: &lt;ul&gt; &lt;li&gt;If this thread group has a parent thread group, the uncaughtException method of that parent is called with the same two ar…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>thread</code></dt>
<dd>the thread that is about to exit</dd>
<dt><code>cause</code></dt>
<dd>the uncaught exception</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ThreadGroup#uncaughtException}}

## 参见

- {{Jref java.lang.ThreadGroup#activeCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ThreadGroup#activeGroupCount}} —— 同类的方法，放在一起看更清楚
- [`ThreadGroup`](../index.md) —— 这个类型的全部成员