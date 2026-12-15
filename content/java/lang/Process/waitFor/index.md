---
title: waitFor()
compat: java.lang.Process#waitFor
generated: true
---

# waitFor()

`Process` 的 `waitFor` 是实例方法，不接收参数，返回 `int`，共 2 个重载。

```java
public abstract int waitFor()
public boolean waitFor(long timeout, java.util.concurrent.TimeUnit unit)
```

> 规范原文：Causes the current thread to wait, if necessary, until the subprocess represented by this Process object has terminated, or the specified waiting time elapses. If the subprocess has already terminated then this method returns immediately with the value true. If the process has not terminated and the timeout value is less than, or equal to, zero, then this method returns immediately with the value…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>timeout</code></dt>
<dd>the maximum time to wait</dd>
<dt><code>unit</code></dt>
<dd>the time unit of the timeout argument</dd>
</dl>

## 返回值

true if the subprocess has exited and false if the waiting time elapsed before the subprocess has exited

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the current thread is interrupted while waiting | `InterruptedException` |
| if unit is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Process#waitFor, java.lang.Process#waitFor-long-TimeUnit}}

## 参见

- {{Jref java.lang.Process#destroy}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Process#destroyForcibly}} —— 同类的方法，放在一起看更清楚
- [`Process`](../index.md) —— 这个类型的全部成员