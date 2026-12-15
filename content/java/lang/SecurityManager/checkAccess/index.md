---
title: checkAccess()
compat: java.lang.SecurityManager#checkAccess
generated: true
---

# checkAccess()

`SecurityManager` 的 `checkAccess` 是实例方法，接收 1 个参数，共 2 个重载。

```java
public void checkAccess(Thread thread)
public void checkAccess(ThreadGroup group)
```

> 规范原文：Throws a SecurityException if the calling thread is not allowed to modify the thread argument. This method is invoked for the current security manager by the stop, suspend, resume, setPriority, setName, and setDaemon methods of class Thread. If the thread argument is a system thread (belongs to the thread group with a null parent) then this method calls checkPermission with the RuntimePermission("…

> 其余重载：Throws a SecurityException if the calling thread is not allowed to modify the thread group argument. This method is invoked for the current security manager when a new child thread or child thread group is created, and by the setDaemon, setMaxPriority, stop, suspend, resume, and destroy methods of c…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>thread</code></dt>
<dd>the thread to be checked</dd>
<dt><code>group</code></dt>
<dd>the thread group to be checked</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.SecurityManager#checkAccess-Thread, java.lang.SecurityManager#checkAccess-ThreadGroup}}

## 参见

- {{Jref java.lang.SecurityManager#checkAccept}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.SecurityManager#checkAwtEventQueueAccess}} —— 同类的方法，放在一起看更清楚
- [`SecurityManager`](../index.md) —— 这个类型的全部成员