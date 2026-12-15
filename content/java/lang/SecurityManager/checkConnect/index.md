---
title: checkConnect()
compat: java.lang.SecurityManager#checkConnect
generated: true
---

# checkConnect()

`SecurityManager` 的 `checkConnect` 是实例方法，接收 2 个参数，共 2 个重载。

```java
public void checkConnect(String host, int port)
public void checkConnect(String host, int port, Object context)
```

> 规范原文：Throws a SecurityException if the calling thread is not allowed to open a socket connection to the specified host and port number. A port number of -1 indicates that the calling method is attempting to determine the IP address of the specified host name. This method calls checkPermission with the SocketPermission(host+":"+port,"connect") permission if the port is not equal to -1. If the port is eq…

> 其余重载：Throws a SecurityException if the specified security context is not allowed to open a socket connection to the specified host and port number. A port number of -1 indicates that the calling method is attempting to determine the IP address of the specified host name. If context is not an instance of…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>host</code></dt>
<dd>the host name port to connect to</dd>
<dt><code>port</code></dt>
<dd>the protocol port to connect to</dd>
<dt><code>context</code></dt>
<dd>a system-dependent security context</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.SecurityManager#checkConnect-String-int, java.lang.SecurityManager#checkConnect-String-int-Object}}

## 参见

- {{Jref java.lang.SecurityManager#checkAccept}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.SecurityManager#checkAccess-Thread}} —— 同类的方法，放在一起看更清楚
- [`SecurityManager`](../index.md) —— 这个类型的全部成员