---
title: checkSecurityAccess()
compat: java.lang.SecurityManager#checkSecurityAccess
generated: true
---

# checkSecurityAccess()

`SecurityManager` 的 `checkSecurityAccess` 是实例方法，接收 1 个参数。

```java
public void checkSecurityAccess(String target)
```

> 规范原文：Determines whether the permission with the specified permission target name should be granted or denied. If the requested permission is allowed, this method returns quietly. If denied, a SecurityException is raised. This method creates a SecurityPermission object for the given permission target name and calls checkPermission with it. See the documentation for java.security.SecurityPermission for a…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>target</code></dt>
<dd>the target name of the SecurityPermission</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.SecurityManager#checkSecurityAccess}}

## 参见

- {{Jref java.lang.SecurityManager#checkAccept}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.SecurityManager#checkAccess-Thread}} —— 同类的方法，放在一起看更清楚
- [`SecurityManager`](../index.md) —— 这个类型的全部成员