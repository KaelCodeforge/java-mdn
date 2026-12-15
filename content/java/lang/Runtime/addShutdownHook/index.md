---
title: addShutdownHook()
compat: java.lang.Runtime#addShutdownHook
generated: true
---

# addShutdownHook()

`Runtime` 的 `addShutdownHook` 是实例方法，接收 1 个参数。

```java
public void addShutdownHook(Thread hook)
```

> 规范原文：Registers a new virtual-machine shutdown hook. The Java virtual machine shuts down in response to two kinds of events: &lt;ul&gt; &lt;li&gt; The program exits normally, when the last non-daemon thread exits or when the exit (equivalently, System.exit) method is invoked, or &lt;li&gt; The virtual machine is terminated in response to a user interrupt, such as typing ^C, or a system-wide event, such…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>hook</code></dt>
<dd>An initialized but unstarted Thread object</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If the specified hook has already been registered, or if it can be det… | `IllegalArgumentException` |
| If the virtual machine is already in the process of shutting down | `IllegalStateException` |
| If a security manager is present and it denies RuntimePermission("shut… | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Runtime#addShutdownHook}}

## 参见

- {{Jref java.lang.Runtime#availableProcessors}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Runtime#exec-String}} —— 同类的方法，放在一起看更清楚
- [`Runtime`](../index.md) —— 这个类型的全部成员