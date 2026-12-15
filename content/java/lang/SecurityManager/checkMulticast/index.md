---
title: checkMulticast()
compat: java.lang.SecurityManager#checkMulticast
generated: true
---

# checkMulticast()

`SecurityManager` 的 `checkMulticast` 是实例方法，共 2 个重载。

```java
public void checkMulticast(java.net.InetAddress multicastAddress)
public void checkMulticast(java.net.InetAddress multicastAddress, byte timeToLive)
```

> 规范原文：Throws a SecurityException if the calling thread is not allowed to use (join/leave/send/receive) IP multicast. This method calls checkPermission with the java.net.SocketPermission(maddr.getHostAddress(), "accept,connect") permission. If you override this method, then you should make a call to super.checkMulticast at the point the overridden method would normally throw an exception

> 其余重载：Throws a SecurityException if the calling thread is not allowed to use (join/leave/send/receive) IP multicast. This method calls checkPermission with the java.net.SocketPermission(maddr.getHostAddress(), "accept,connect") permission. If you override this method, then you should make a call to super.…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>multicastAddress</code></dt>
<dd>Internet group address to be used</dd>
<dt><code>timeToLive</code></dt>
<dd>value in use, if it is multicast send. Note: this particular implementation does not use t…</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.SecurityManager#checkMulticast-InetAddress, java.lang.SecurityManager#checkMulticast-InetAddress-byte}}

## 参见

- {{Jref java.lang.SecurityManager#checkAccept}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.SecurityManager#checkAccess-Thread}} —— 同类的方法，放在一起看更清楚
- [`SecurityManager`](../index.md) —— 这个类型的全部成员