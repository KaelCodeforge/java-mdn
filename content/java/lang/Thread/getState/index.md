---
title: getState()
compat: java.lang.Thread#getState
generated: true
---

# getState()

`Thread` 的 `getState` 是实例方法，不接收参数，返回 `Thread.State`。

```java
public Thread.State getState()
```

> 规范原文：Thread state for a waiting thread with a specified waiting time. A thread is in the timed waiting state due to calling one of the following methods with a specified positive waiting time: &lt;ul&gt; &lt;li&gt;Thread.sleep&lt;/li&gt; &lt;li&gt;Object.wait with timeout&lt;/li&gt; &lt;li&gt;Thread.join with timeout&lt;/li&gt; &lt;li&gt;LockSupport.parkNanos&lt;/li&gt; &lt;li&gt;LockSupport.parkUntil&…

## 返回值

返回 `Thread.State`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Thread#getState}}

## 参见

- {{Jref java.lang.Thread#activeCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Thread#checkAccess}} —— 同类的方法，放在一起看更清楚
- [`Thread`](../index.md) —— 这个类型的全部成员