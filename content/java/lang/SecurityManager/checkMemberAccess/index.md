---
title: checkMemberAccess()
compat: java.lang.SecurityManager#checkMemberAccess
generated: true
---

# checkMemberAccess()

`SecurityManager` 的 `checkMemberAccess` 是实例方法，接收 2 个参数。

```java
public void checkMemberAccess(Class<?> type, int which)
```

> 规范原文：Throws a SecurityException if the calling thread is not allowed to access members. The default policy is to allow access to PUBLIC members, as well as access to classes that have the same class loader as the caller. In all other cases, this method calls checkPermission with the RuntimePermission("accessDeclaredMembers") permission. If this method is overridden, then a call to super.checkMemberAcce…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>type</code></dt>
<dd>the class that reflection is to be performed on</dd>
<dt><code>which</code></dt>
<dd>type of access, PUBLIC or DECLARED</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.SecurityManager#checkMemberAccess}}

## 参见

- {{Jref java.lang.SecurityManager#checkAccept}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.SecurityManager#checkAccess-Thread}} —— 同类的方法，放在一起看更清楚
- [`SecurityManager`](../index.md) —— 这个类型的全部成员