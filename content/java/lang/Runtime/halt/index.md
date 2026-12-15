---
title: halt()
compat: java.lang.Runtime#halt
generated: true
---

# halt()

`Runtime` 的 `halt` 是实例方法，接收 1 个参数。

```java
public void halt(int status)
```

> 规范原文：Forcibly terminates the currently running Java virtual machine. This method never returns normally. This method should be used with extreme caution. Unlike the exit method, this method does not cause shutdown hooks to be started and does not run uninvoked finalizers if finalization-on-exit has been enabled. If the shutdown sequence has already been initiated then this method does not wait for any…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>status</code></dt>
<dd>Termination status. By convention, a nonzero status code indicates abnormal termination. I…</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If a security manager is present and its checkExit method does not per… | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Runtime#halt}}

## 参见

- {{Jref java.lang.Runtime#addShutdownHook}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Runtime#availableProcessors}} —— 同类的方法，放在一起看更清楚
- [`Runtime`](../index.md) —— 这个类型的全部成员