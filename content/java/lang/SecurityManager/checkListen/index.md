---
title: checkListen()
compat: java.lang.SecurityManager#checkListen
generated: true
---

# checkListen()

`SecurityManager` 的 `checkListen` 是实例方法，接收 1 个参数。

```java
public void checkListen(int port)
```

> 规范原文：Throws a SecurityException if the calling thread is not allowed to wait for a connection request on the specified local port number. This method calls checkPermission with the SocketPermission("localhost:"+port,"listen"). If you override this method, then you should make a call to super.checkListen at the point the overridden method would normally throw an exception

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>port</code></dt>
<dd>the local port</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.SecurityManager#checkListen}}

## 参见

- {{Jref java.lang.SecurityManager#checkAccept}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.SecurityManager#checkAccess-Thread}} —— 同类的方法，放在一起看更清楚
- [`SecurityManager`](../index.md) —— 这个类型的全部成员