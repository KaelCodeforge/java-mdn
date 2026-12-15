---
title: checkPermission()
compat: java.lang.SecurityManager#checkPermission
generated: true
---

# checkPermission()

`SecurityManager` 的 `checkPermission` 是实例方法，接收 1 个参数，共 2 个重载。

```java
public void checkPermission(java.security.Permission perm)
public void checkPermission(java.security.Permission perm, Object context)
```

> 规范原文：Throws a SecurityException if the requested access, specified by the given permission, is not permitted based on the security policy currently in effect. This method calls AccessController.checkPermission with the given permission

> 其余重载：Throws a SecurityException if the specified security context is denied access to the resource specified by the given permission. The context must be a security context returned by a previous call to getSecurityContext and the access control decision is based upon the configured security policy for t…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>perm</code></dt>
<dd>the requested permission</dd>
<dt><code>context</code></dt>
<dd>a system-dependent security context</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.SecurityManager#checkPermission-Permission, java.lang.SecurityManager#checkPermission-Permission-Object}}

## 参见

- {{Jref java.lang.SecurityManager#checkAccept}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.SecurityManager#checkAccess-Thread}} —— 同类的方法，放在一起看更清楚
- [`SecurityManager`](../index.md) —— 这个类型的全部成员