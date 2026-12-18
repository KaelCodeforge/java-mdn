---
title: join()
compat: java.lang.Thread#join
generated: true
---

# join()

`Thread` 的 `join` 是实例方法，共 3 个重载。

```java
public final void join()
public final void join(long milliseconds)
public final void join(long milliseconds, int nanoseconds)
```

> 规范原文：Waits for this thread to die. An invocation of this method behaves in exactly the same way as the invocation &lt;blockquote&gt; join(0) &lt;/blockquote&gt;

> 其余重载：Waits at most millis milliseconds for this thread to die. A timeout of 0 means to wait forever. This implementation uses a loop of this.wait calls conditioned on this.isAlive. As a thread terminates the this.notifyAll method is invoked. It is recommended that applications not use wait, notify, or no…

> 其余重载：Waits at most millis milliseconds plus nanos nanoseconds for this thread to die. This implementation uses a loop of this.wait calls conditioned on this.isAlive. As a thread terminates the this.notifyAll method is invoked. It is recommended that applications not use wait, notify, or notifyAll on Thre…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>milliseconds</code></dt>
<dd>the time to wait in milliseconds</dd>
<dt><code>nanoseconds</code></dt>
<dd>0-999999 additional nanoseconds to wait</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if any thread has interrupted the current thread. The interrupted stat… | `InterruptedException` |
| if the value of millis is negative | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Thread#join, java.lang.Thread#join-long, java.lang.Thread#join-long-int}}

## 参见

- {{Jref java.lang.Thread#activeCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Thread#checkAccess}} —— 同类的方法，放在一起看更清楚
- [`Thread`](../index.md) —— 这个类型的全部成员