---
title: Thread(...)
compat: java.lang.Thread#constructors
generated: true
---

# Thread(...)

`Thread` 的构造器重载组，共 8 个重载，参数形状见下面的签名块。

```java
public Thread()
public Thread(Runnable target)
public Thread(Runnable target, String name)
public Thread(String name)
public Thread(ThreadGroup group, Runnable target)
public Thread(ThreadGroup group, Runnable target, String name)
public Thread(ThreadGroup group, Runnable target, String name, long stackSize)
public Thread(ThreadGroup group, String name)
```

> 规范原文：Allocates a new Thread object. This constructor has the same effect as Thread (null, null, gname), where gname is a newly generated name. Automatically generated names are of the form "Thread-"+n, where n is an integer

> 其余重载：Allocates a new Thread object. This constructor has the same effect as Thread (null, target, gname), where gname is a newly generated name. Automatically generated names are of the form "Thread-"+n, where n is an integer

> 其余重载：Allocates a new Thread object. This constructor has the same effect as Thread (null, target, name)

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>target</code></dt>
<dd>the object whose run method is invoked when this thread is started. If null, this classes…</dd>
<dt><code>name</code></dt>
<dd>the name of the new thread</dd>
<dt><code>group</code></dt>
<dd>the thread group. If null and there is a security manager, the group is determined by Secu…</dd>
<dt><code>stackSize</code></dt>
<dd>the desired stack size for the new thread, or zero to indicate that this parameter is to b…</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the current thread cannot create a thread in the specified thread g… | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Thread#Thread, java.lang.Thread#Thread-Runnable, java.lang.Thread#Thread-Runnable-String, java.lang.Thread#Thread-String, java.lang.Thread#Thread-ThreadGroup-Runnable, java.lang.Thread#Thread-ThreadGroup-Runnable-String, java.lang.Thread#Thread-ThreadGroup-Runnable-String-long, java.lang.Thread#Thread-ThreadGroup-String}}

## 参见

- {{Jref java.lang.Thread#activeCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Thread#checkAccess}} —— 同类的方法，放在一起看更清楚
- [`Thread`](../index.md) —— 这个类型的全部成员