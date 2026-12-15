---
title: setDaemon()
compat: java.lang.Thread#setDaemon
generated: true
---

# setDaemon()

`Thread` 的 `setDaemon` 是实例方法，接收 1 个参数。

```java
public void setDaemon(boolean on)
```

> 规范原文：Marks this thread as either a daemon thread or a user thread. The Java Virtual Machine exits when the only threads running are all daemon threads. This method must be invoked before the thread is started

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>on</code></dt>
<dd>if true, marks this thread as a daemon thread</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if this thread is alive | `IllegalThreadStateException` |
| if #checkAccess determines that the current thread cannot modify this… | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Thread#setDaemon}}

## 参见

- {{Jref java.lang.Thread#activeCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Thread#checkAccess}} —— 同类的方法，放在一起看更清楚
- [`Thread`](../index.md) —— 这个类型的全部成员