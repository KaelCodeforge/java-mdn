---
title: checkAccept()
compat: java.lang.SecurityManager#checkAccept
generated: true
---

# checkAccept()

`SecurityManager` 的 `checkAccept` 是实例方法，接收 2 个参数。

```java
public void checkAccept(String host, int port)
```

> 规范原文：Throws a SecurityException if the calling thread is not permitted to accept a socket connection from the specified host and port number. This method is invoked for the current security manager by the accept method of class ServerSocket. This method calls checkPermission with the SocketPermission(host+":"+port,"accept") permission. If you override this method, then you should make a call to super.c…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>host</code></dt>
<dd>the host name of the socket connection</dd>
<dt><code>port</code></dt>
<dd>the port number of the socket connection</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.SecurityManager#checkAccept}}

## 参见

- {{Jref java.lang.SecurityManager#checkAccess-Thread}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.SecurityManager#checkAwtEventQueueAccess}} —— 同类的方法，放在一起看更清楚
- [`SecurityManager`](../index.md) —— 这个类型的全部成员